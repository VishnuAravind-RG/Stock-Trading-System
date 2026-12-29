package com.tanmay.spring.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.tanmay.spring.dao.OrderRepository;
import com.tanmay.spring.model.Order;
import com.tanmay.spring.model.Share;
import com.tanmay.spring.service.CommisionService;
import com.tanmay.spring.service.TradeQuote;
import com.tanmay.spring.service.OrderLedger;

@Controller
@SessionAttributes("found")
public class OrderController {
	

	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private CommisionService commisionService;

	@RequestMapping(value="/orders",method=RequestMethod.GET)
	public String orderDisplay(ModelMap model) {
        Iterable<Order> orders = orderRepository.findAll();
        OrderLedger ledger = new OrderLedger();
        for (Order order : orders) {
            ledger.record(order.getCategory(), order.getQuantity(), order.getOrderprice());
        }
        model.put("ledger", ledger);
        model.put("showorder", orders);
        return "orderlist";
	}
	

	@RequestMapping(value="/calculateCost",method = RequestMethod.POST)
    public String calculateShareCost(@ModelAttribute("order") Order input, BindingResult result,
                                     ModelMap model, @RequestParam("id") int shareId) {
        Share share = (Share) model.getAttribute("found");
        if (share == null || share.getId() != shareId || result.hasErrors()) {
            model.addAttribute("cost", "Check the selected stock and enter a whole quantity. Nothing saved.");
            return "result";
        }
        TradeQuote quote;
        try {
            quote = new TradeQuote(input.getCategory(), input.getQuantity(), share.getPrice());
        } catch (IllegalArgumentException invalid) {
            model.addAttribute("cost", invalid.getMessage() + " Nothing saved.");
            return "result";
        }
        // Never bind an incoming record ID or client price to the saved order.
        Order order = new Order();
        order.setOrdername(share.getName());
        order.setOrderprice(share.getPrice());
        order.setQuantity(input.getQuantity());
        order.setCategory(quote.side);
        orderRepository.save(order);
        model.addAttribute("cost", quote.side + " recorded for " + input.getQuantity() + " shares");
        model.addAttribute("price", quote.gross.toPlainString());
        model.addAttribute("commision", "Brokerage (" + quote.percent + "%) INR " + quote.fee.toPlainString());
        model.addAttribute("settlement", (quote.side.equals("Buy") ? "Total debit" : "Net proceeds")
                + " INR " + quote.net.toPlainString());
        return "result";
    }

    @RequestMapping(value="/commision", method=RequestMethod.GET)
    public String calculateCommision(@RequestParam double price, ModelMap model) {
        try {
            double fee = commisionService.calculateCommision(price);
            model.addAttribute("cost", "Brokerage preview");
            model.addAttribute("price", price);
            model.addAttribute("commision", String.format("Brokerage INR %.2f", fee));
        } catch (IllegalArgumentException invalid) {
            model.addAttribute("cost", invalid.getMessage());
        }
        return "result";
    }
}

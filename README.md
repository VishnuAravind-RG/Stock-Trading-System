# 📈 StockTrad-Z  
### Stock Trading Management System

StockTrad-Z is a web-based stock trading management system developed to simulate essential stock market operations such as viewing available stocks, placing buy/sell orders, and calculating transaction values along with broker commissions.  
The project follows a clean **MVC architecture** and integrates frontend, backend, and database components to demonstrate full-stack development skills.

---

## 🚀 Features

- 📊 Display a list of stocks with their current share prices  
- 💱 Buy and sell stocks by specifying quantity  
- 🧮 Automatic calculation of order value and brokerage commission  
- 📜 View previously executed trade orders  
- 🎨 Responsive and user-friendly UI built with Bootstrap & Thymeleaf  

---

## 🖥️ Application Screens

### Landing Page
The landing page is built using **HTML**, **CSS**, **Bootstrap**, and **Thymeleaf**, providing a clean entry point to the application.

![Landing Page](Share-Data/snippets/landingPage.png)

---

### Welcome Page
A static welcome page designed for future integration with live stock market news APIs.

![Welcome Page](Share-Data/snippets/welcomePage.png)

---

### Stocks Page
Displays stock data retrieved from the database.  
(Current implementation uses static data; can be extended to use live stock APIs.)

![Stocks Page](Share-Data/snippets/stocksPage.png)

---

### Orders Page
Shows all executed buy/sell orders.  
Order data is persisted using **Spring Data JPA** with **MySQL**.

![Orders Page](Share-Data/snippets/ordersPage.png)

---

## 🛠️ Tech Stack

### Backend
- Java  
- Spring Boot  
- Spring MVC  
- Spring Data JPA  

### Frontend
- HTML  
- CSS  
- Bootstrap  
- Thymeleaf  
- JavaScript  

### Database
- MySQL (MySQL Workbench)

---

## ⚙️ Setup Requirements

- JDK 10 or higher  
- JRE (latest version)  
- Eclipse / IntelliJ IDEA  
- Apache Tomcat  
- Web Browser (Chrome / Firefox / Edge)

---

## ▶️ Running the Project

1. Clone the repository as a **Maven project**
2. Import all required dependencies
3. Configure the database in `application.properties`
4. Run `Application.java`
5. Open a browser and navigate to:


## Verify the simulated trade receipt

With a JDK installed, run from the repository root. No server, database or market feed is needed.

```sh
cd Share-Data
javac -d out src/main/java/com/tanmay/spring/service/TradeQuote.java src/main/java/com/tanmay/spring/service/OrderLedger.java QuoteCheck.java
java -cp out QuoteCheck
```

Expected for three shares at INR 100.50 each

```text
Gross 301.50 | fee 9.05 | debit 310.55 | proceeds 292.45
Flow -18.10 | excluded 3
```

In the web app, select a stock under `/product`, enter a positive whole quantity and choose Buy or Sell. The receipt shows gross value, brokerage and either total debit or net proceeds. Both sides appear under `/orders`. The server uses the selected share price and creates a fresh order. Reselect the stock if a second tab has changed your selection.

The simulator uses a single fee rate on the entire rounded gross. Starting at INR 0, 100, 500, 1500, 3000 and 10000 the rates are respectively 0%, 3%, 6%, 12%, 24% and 30%. This resolves gaps at the original boundaries and keeps the executable top rate despite a conflicting old comment. Gross and brokerage each round half up to paise. These are illustrative rules. The history records simulated orders only, with no cash balance, position enforcement or real payments.

### Reconcile Orders

Open `/orders` after the two example trades in an otherwise empty simulator. Both receipts include brokerage, so the round trip reduces cash by INR 18.10. The offline check additionally injects three invalid rows to verify the partial-total warning. The page keeps invalid records visible and calculates cash flow only from valid trades. Historical amounts are recomputed with today's simulator policy across the entire order table. This figure does not measure profit or the value of remaining shares.

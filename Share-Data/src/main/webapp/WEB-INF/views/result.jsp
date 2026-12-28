<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="en">
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Trade receipt | StockTrad-Z</title>
<style>
body { background:#edf4f2; font:1rem/1.55 system-ui; color:#153634; margin:1rem }
main { max-width:32rem; margin:8vh auto; background:white; padding:clamp(1rem,5vw,3rem);
       border-radius:1rem; overflow-wrap:anywhere; border-top:6px solid #087567 }
h1 { font-size:1.5rem } strong { font-size:1.3rem } a { color:#075b52; padding:.6rem 1rem .6rem 0; display:inline-block }
</style>
</head>
<body><main>
<small>StockTrad-Z / Simulation only</small>
<h1 role="status">${cost}</h1>
<p>${empty price ? '' : 'Gross INR '}${price}</p>
<p>${commision}</p>
<strong>${settlement}</strong>
<p>No payment or transfer takes place.</p>
<nav><a href="/product">Select a stock</a><a href="/orders">Order history</a></nav>
</main></body></html>

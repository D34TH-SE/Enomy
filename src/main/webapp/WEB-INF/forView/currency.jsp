<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Currency Converter</title>
    <meta charset="UTF-8">
    <script src="js/main.js" defer></script>
    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: url('https://images.unsplash.com/photo-1569025690938-a00729c9e1f9?ixlib=rb-4.0.3&auto=format&fit=crop&w=1950&q=80') no-repeat center center fixed;
            background-size: cover;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .converter-box {
            width: 400px;
            padding: 30px 40px;
            border-radius: 20px;
            background: rgba(0, 0, 0, 0.4);
            backdrop-filter: blur(10px);
            box-shadow: 0 0 25px rgba(0, 255, 255, 0.2);
            color: #00ffff;
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #00ffff;
        }

        input, select, button {
            width: 100%;
            background: transparent;
            border: none;
            border-bottom: 1px solid #00ffff;
            color: #00ffff;
            padding: 12px;
            margin: 12px 0;
            font-size: 16px;
            outline: none;
        }

        input::placeholder {
            color: #00ffff88;
        }

        button {
            border: 1px solid #00ffff;
            background: transparent;
            cursor: pointer;
            transition: background 0.3s, color 0.3s;
        }

        button:hover {
            background: #00ffff;
            color: #000;
        }

        #result {
            margin-top: 20px;
            text-align: center;
            font-weight: bold;
            color: #00ffff;
        }
        
        .back-arrow {
    display: inline-block;
    font-size: 35px; 
    color: #00ffff;
    text-decoration: none;
    transition: color 0.3s ease;
}

.back-arrow:hover {
    color: #ffffff;
}
        
    </style>
</head>
<body>
<div class="converter-box">
<a href="http://localhost:8112/EnomyFinance/home" class="back-arrow">&#8592;</a>
    <h2>Currency Converter</h2>

    <form action="convert" method="POST">
        <input type="number" name="amount" placeholder="Amount" min="300" max="5000" required />

        <select name="fromCurrency" required>
            <option value="">From</option>
            <option value="USD">USD</option>
            <option value="GBP">GBP</option>
            <option value="EUR">EUR</option>
            <option value="BRL">BRL</option>
            <option value="JPY">JPY</option>
            <option value="TRY">TRY</option>
        </select>

        <select name="toCurrency" required>
            <option value="">To</option>
            <option value="USD">USD</option>
            <option value="GBP">GBP</option>
            <option value="EUR">EUR</option>
            <option value="BRL">BRL</option>
            <option value="JPY">JPY</option>
            <option value="TRY">TRY</option>
        </select>

        <button type="submit">Convert</button>
    </form>

    <c:if test="${not empty result}">
        <p>Converted: ${result} ${toCurrency}</p>
    </c:if>

    <c:if test="${not empty error}">
        <p style="color:red;">${error}</p>
    </c:if>
</div>
</body>
</html>

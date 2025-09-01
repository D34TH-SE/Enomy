<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Investment Calculator</title>
    <meta charset="UTF-8">
    <script src="js/main.js" defer></script>
    <style>
      
        body {
            margin: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: url('https://images.unsplash.com/photo-1567427017947-545c5f8d16ad?auto=format&fit=crop&w=1950&q=80') no-repeat center center fixed;
            background-size: cover;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .investment-box {
            width: 600px;
            padding: 30px 40px;
            border-radius: 20px;
            background: rgba(0, 0, 0, 0.5);
            backdrop-filter: blur(10px);
            box-shadow: 0 0 25px rgba(0, 255, 255, 0.2);
            color: #ffffff;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #00ffff;
        }

        .form-field {
            width: 100%;
            background-color: rgba(0, 0, 0, 0.3);
            border: none;
            border-bottom: 1px solid #00ffff;
            color: #ffffff;
            padding: 12px;
            margin: 12px 0;
            font-size: 16px;
            outline: none;
            box-sizing: border-box;
        }

        option {
            background-color: #000000;
            color: #ffffff;
        }

        button {
            border: 1px solid #00ffff;
            background: transparent;
            color: #00ffff;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s, color 0.3s, transform 0.2s;
            padding: 12px;
            border-radius: 8px;
            width: 100%;
        }

        button:hover {
            background: #00ffff;
            color: #000;
            transform: scale(1.05);
            box-shadow: 0 0 10px #00ffff, 0 0 20px #00ffff;
        }

        .plan-detail {
            display: none;
            background: rgba(0, 255, 255, 0.1);
            padding: 15px;
            border: 1px solid #00ffff;
            border-radius: 10px;
            margin-top: 10px;
        }

        .result, .error {
            margin-top: 20px;
            padding: 10px;
            border-radius: 10px;
        }

        .result {
    position: relative;
    padding: 20px;
    background-color: rgba(0, 255, 255, 0.2);
    border-radius: 10px;
    color: #00ffff;
	}
	
	.close-btn {
	    position: absolute;
	    top: 8px;
	    right: 12px;
	    font-size: 18px;
	    font-weight: bold;
	    color: #ff4c4c;
	    cursor: pointer;
	    background: none;
	    border: none;
	}

	.close-btn:hover {
	    color: #ffffff;
	}
	

     .error {
            background-color: rgba(255, 0, 0, 0.2);
            color: #ff4c4c;
        }
        
        .back-arrow {
    display: inline-block;
    font-size: 32px; 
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
<div class="investment-box">
<a href="http://localhost:8112/EnomyFinance/home" class="back-arrow">&#8592;</a>
    <h2>Investment & Savings Calculator</h2>

    <form action="calculateInvestment" method="POST">
        <input type="number" class="form-field" name="lumpSum" placeholder="Lump Sum (£)" min="0" step="0.01">
        <input type="number" class="form-field" name="monthly" placeholder="Monthly Amount (£)" min="0" step="0.01" required>

        <select class="form-field" name="planType" id="planType" onchange="showPlanDetails()" required>
            <option value="">Select Investment Type</option>
            <option value="basic">Basic Savings Plan</option>
            <option value="plus">Savings Plan Plus</option>
            <option value="stock">Managed Stock Investments</option>
        </select>

        <!-- Plan Descriptions -->
        <div class="plan-detail" id="basic">
            <strong>Basic Savings Plan</strong><br><br>
            Maximum investment per year: £20,000<br>
            Minimum monthly investment: £50<br>
            Minimum initial investment lump sum: N/A<br>
            Predicted returns per year: 1.2% to 2.4%<br>
            Estimated tax: 0%<br>
            RBSX group fees per month: 0.25%
        </div>

        <div class="plan-detail" id="plus">
            <strong>Savings Plan Plus</strong><br><br>
            Maximum investment per year: £50,000<br>
            Minimum monthly investment: £50<br>
            Minimum initial investment lump sum: £300<br>
            Predicted returns per year: 3% to 5.5%<br>
            Estimated tax: 10% on profits over £12,000<br>
            RBSX group fees per month: 0.3%
        </div>

        <div class="plan-detail" id="stock">
            <strong>Managed Stock Investments</strong><br><br>
            Maximum investment per year: Unlimited<br>
            Minimum monthly investment: £150<br>
            Minimum initial investment lump sum: £1,000<br>
            Predicted returns per year: 4% to 23%<br>
            Estimated tax: 10% >£12k, 20% >£40k<br>
            RBSX group fees per month: 1.3%
        </div>

     
   <button type="submit">Calculate</button>
    </form>

    <c:if test="${not empty result}">
        <div class="result" id="quoteBox">
            <span class="close-btn" onclick="closeQuote()">×</span>
            <h3>Personalised Investment Quote</h3>

            <h4>After 1 Year</h4>
            • Min Return: £${result.minYear1}, Max Return: £${result.maxYear1}<br>
            • Profit: £${result.profitYear1}, Fees: £${result.feesYear1}, Taxes: £${result.taxesYear1}<br><br>

            <h4>After 5 Years</h4>
            • Min Return: £${result.minYear5}, Max Return: £${result.maxYear5}<br>
            • Profit: £${result.profitYear5}, Fees: £${result.feesYear5}, Taxes: £${result.taxesYear5}<br><br>

            <h4>After 10 Years</h4>
            • Min Return: £${result.minYear10}, Max Return: £${result.maxYear10}<br>
            • Profit: £${result.profitYear10}, Fees: £${result.feesYear10}, Taxes: £${result.taxesYear10}

            <form action="saveInvestment" method="POST">
                <input type="hidden" name="lumpSum" value="${result.lumpSum}">
                <input type="hidden" name="monthly" value="${result.monthly}">
                <input type="hidden" name="planType" value="${result.planType}">
                <button type="submit" class="invest-btn">Invest</button>
            </form>
        </div>
    </c:if>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <c:if test="${not empty success}">
        <div class="success">${success}</div>
    </c:if>
</div>
</body>
</html>
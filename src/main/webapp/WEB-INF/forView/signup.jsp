<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Sign Up - Enomy Finance</title>
  <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&display=swap">
  <style>
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    body {
  background: url('img/financialphoto.webp') no-repeat center center fixed;
  background-size: cover;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
}


    .signup-container {
      width: 500px;
      padding: 30px 40px;
      border-radius: 20px;
      background: rgba(0, 0, 0, 0.5);
      backdrop-filter: blur(10px);
      box-shadow: 0 0 25px rgba(0, 255, 255, 0.2);
      color: #ffffff;
    }

    .signup-container h2 {
      text-align: center;
      margin-bottom: 24px;
      color: #00ffff;
    }

    .form-group {
      margin-bottom: 20px;
    }

    .form-group label {
      display: block;
      margin-bottom: 8px;
      color: #ffffff;
      font-weight: 500;
    }

    .form-group input {
      width: 100%;
      background-color: rgba(0, 0, 0, 0.3);
      border: none;
      border-bottom: 1px solid #00ffff;
      color: #ffffff;
      padding: 12px;
      font-size: 16px;
      outline: none;
      border-radius: 8px;
      transition: border-color 0.3s ease;
    }

    .form-group input:focus {
      border-color: #00ffff;
      box-shadow: 0 0 10px #00ffff;
    }

    .submit-btn {
      width: 100%;
      border: 1px solid #00ffff;
      background: transparent;
      color: #00ffff;
      font-weight: bold;
      cursor: pointer;
      transition: background 0.3s, color 0.3s, transform 0.2s;
      padding: 12px;
      border-radius: 8px;
      font-size: 16px;
    }

    .submit-btn:hover {
      background: #00ffff;
      color: #000;
      transform: scale(1.05);
      box-shadow: 0 0 10px #00ffff, 0 0 20px #00ffff;
    }

    .login-link {
      text-align: center;
      margin-top: 16px;
      font-size: 14px;
      color: #ffffff;
    }

    .login-link a {
      color: #00ffff;
      text-decoration: none;
    }

    .login-link a:hover {
      text-decoration: underline;
    }
    
    .back-arrow {
    display: inline-block;
    font-size: 32px; /* Large arrow */
    color: #00ffff;
    text-decoration: none;
    margin-bottom: 10px;
    transition: color 0.3s ease;
}

.back-arrow:hover {
    color: #ffffff;
}
    
  </style>
</head>
<body>
  <div class="signup-container">
   <a href="http://localhost:8112/EnomyFinance/home" class="back-arrow">&#8592;</a>
    <h2>Create Your Account</h2>
    <form action="signup" method="POST">
      <div class="form-group">
        <label for="fullname">Full Name</label>
        <input type="text" class="form-control" id="fullname" name="fullname" required />
      </div>
            <div class="form-group">
        <label for="number">Number</label>
        <input type="tel" class="form-control" id="number" name="number" pattern="[0-9]{10}" required />
      </div>
      <div class="form-group">
        <label for="email">Email</label>
        <input type="email" class="form-control" id="email" name="email" required />
      </div>
      <div class="form-group">
        <label for="password">Password</label>
        <input type="password" class="form-control" id="password" name="password" required />
      </div>
      <div class="form-group">
        <label for="confirm-password">Confirm Password</label>
        <input type="password" class="form-control" id="confirmpassword" name="confirmpassword" required />
      </div>
      <button type="submit" class="submit-btn" type="submit">Sign Up</button>
    </form>
    <div class="login-link">
      Already have an account? <a href="#">Log In</a>
    </div>
  </div>
</body>
</html>
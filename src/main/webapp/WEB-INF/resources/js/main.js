(function ($) {
    "use strict";

    // Spinner
    var spinner = function () {
        setTimeout(function () {
            if ($('#spinner').length > 0) {
                $('#spinner').removeClass('show');
            }
        }, 1);
    };
    spinner(0);
    
    
    // Initiate the wowjs
    new WOW().init();


    // Sticky Navbar
    $(window).scroll(function () {
        if ($(window).width() > 992) {
            if ($(this).scrollTop() > 45) {
                $('.sticky-top .container').addClass('shadow-sm').css('max-width', '100%');
            } else {
                $('.sticky-top .container').removeClass('shadow-sm').css('max-width', $('.topbar .container').width());
            }
        } else {
            $('.sticky-top .container').addClass('shadow-sm').css('max-width', '100%');
        }
    });


    // Hero Header carousel
    $(".header-carousel").owlCarousel({
        items: 1,
        autoplay: true,
        smartSpeed: 2000,
        center: false,
        dots: false,
        loop: true,
        margin: 0,
        nav : true,
        navText : [
            '<i class="bi bi-arrow-left"></i>',
            '<i class="bi bi-arrow-right"></i>'
        ]
    });



    // Project carousel
    $(".project-carousel").owlCarousel({
        autoplay: true,
        smartSpeed: 1000,
        center: false,
        dots: true,
        loop: true,
        margin: 25,
        nav : false,
        navText : [
            '<i class="bi bi-arrow-left"></i>',
            '<i class="bi bi-arrow-right"></i>'
        ],
        responsiveClass: true,
        responsive: {
            0:{
                items:1
            },
            576:{
                items:1
            },
            768:{
                items:2
            },
            992:{
                items:2
            },
            1200:{
                items:2
            }
        }
    });

    // testimonial carousel
    $(".testimonial-carousel").owlCarousel({
        autoplay: true,
        smartSpeed: 1500,
        center: false,
        dots: true,
        loop: true,
        margin: 25,
        nav : false,
        navText : [
            '<i class="bi bi-arrow-left"></i>',
            '<i class="bi bi-arrow-right"></i>'
        ],
        responsiveClass: true,
        responsive: {
            0:{
                items:1
            },
            576:{
                items:1
            },
            768:{
                items:2
            },
            992:{
                items:2
            },
            1200:{
                items:2
            }
        }
    });


    // Facts counter
    $('[data-toggle="counter-up"]').counterUp({
        delay: 5,
        time: 2000
    });


    
   // Back to top button
   $(window).scroll(function () {
    if ($(this).scrollTop() > 300) {
        $('.back-to-top').fadeIn('slow');
    } else {
        $('.back-to-top').fadeOut('slow');
    }
    });
    $('.back-to-top').click(function () {
        $('html, body').animate({scrollTop: 0}, 1500, 'easeInOutExpo');
        return false;
    });

})(jQuery);

//for currency converter

/*function convertCurrency() {
  var amount = parseFloat(document.getElementById("amount").value);
  var fromCurrency = document.getElementById("fromCurrency").value;
  var toCurrency = document.getElementById("toCurrency").value;
  var resultElement = document.getElementById("result");

  if (isNaN(amount) || amount < 300 || amount > 5000) {
    resultElement.innerHTML = "Amount must be between 300 and 5000.";
    return;
  }

  if (!fromCurrency || !toCurrency) {
    resultElement.innerHTML = "Please select both currencies.";
    return;
  }

  resultElement.innerHTML = "Converting... Please wait.";

  var url = "https://open.er-api.com/v6/latest/" + fromCurrency;

  fetch(url)
    .then((response) => response.json())
    .then((data) => {
      var rate = data.rates[toCurrency];
      var convertedAmount = (amount * rate).toFixed(2);

      resultElement.innerHTML = `Converted: ${convertedAmount} ${toCurrency}`;

      saveConversion(amount, fromCurrency, toCurrency, convertedAmount);
    })
    .catch((error) => {
      console.error("Error:", error);
      resultElement.innerHTML = "Error fetching conversion rate.";
    });
}

function saveConversion(amount, fromCurrency, toCurrency, convertedAmount) {
  fetch("/saveConversion", {
    method: "POST",
    headers: {
      "Content-Type": "application/x-www-form-urlencoded",
    },
    body: new URLSearchParams({
      amount: amount,
      fromCurrency: fromCurrency,
      toCurrency: toCurrency,
      convertedAmount: convertedAmount,
    }),
  })
    .then((response) => response.text())
    .then((message) => {
      document.getElementById("status").innerHTML = message;
    })
    .catch((error) => {
      console.error("Save error:", error);
      document.getElementById("status").innerHTML = "Failed to save conversion.";
    });
}*/

function showPlanDetails() {
    const selected = document.getElementById("planType").value;
    const plans = ["basic", "plus", "stock"];
    plans.forEach(id => {
        const box = document.getElementById(id);
        if (box) {
            box.style.display = (id === selected) ? "block" : "none";
        }
    });
}
function closeQuote() {
    const box = document.getElementById("quoteBox");
    if (box) box.style.display = "none";
}



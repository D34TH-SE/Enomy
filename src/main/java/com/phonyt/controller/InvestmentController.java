package com.phonyt.controller;

import com.phonyt.dao.InvestmentDAO;
import com.phonyt.model.InvestmentQuote;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class InvestmentController {

    @Autowired
    private InvestmentDAO investmentDAO;

    @PostMapping("/calculateInvestment")
    public ModelAndView calculate(@RequestParam("lumpSum") double lumpSum,
                                  @RequestParam("monthly") double monthly,
                                  @RequestParam("planType") String planType)
 {

        ModelAndView mv = new ModelAndView("investment");
        InvestmentQuote quote = new InvestmentQuote(lumpSum, monthly, planType);

        double minRate = 0, maxRate = 0, fee = 0;

        if (planType.equals("basic")) {
            if (monthly < 50) {
                mv.addObject("error", "Basic Plan requires minimum £50/month.");
                return mv;
            }
            minRate = 0.012; maxRate = 0.024; fee = 0.0025;
        } else if (planType.equals("plus")) {
            if (lumpSum < 300 || monthly < 50) {
                mv.addObject("error", "Plus Plan requires £300 lump and £50/month.");
                return mv;
            }
            minRate = 0.03; maxRate = 0.055; fee = 0.003;
        } else if (planType.equals("stock")) {
            if (lumpSum < 1000 || monthly < 150) {
                mv.addObject("error", "Stock Plan requires £1000 lump and £150/month.");
                return mv;
            }
            minRate = 0.04; maxRate = 0.23; fee = 0.013;
        }

        int[] years = {1, 5, 10};
        for (int y : years) {
            double contrib = lumpSum + (monthly * 12 * y);
            double minRet = lumpSum * Math.pow(1 + minRate, y) + (monthly * 12 * y);
            double maxRet = lumpSum * Math.pow(1 + maxRate, y) + (monthly * 12 * y);
            double avgRet = (minRet + maxRet) / 2;
            double fees = avgRet * fee * 12 * y;
            double profit = avgRet - contrib;
            double tax = 0;

            if (planType.equals("plus") || planType.equals("stock")) {
                if (profit > 12000) tax += (profit - 12000) * 0.10;
            }
            if (planType.equals("stock") && profit > 40000) {
                tax += (profit - 40000) * 0.10;
            }

            minRet = round(minRet);
            maxRet = round(maxRet);
            profit = round(profit);
            fees = round(fees);
            tax = round(tax);

            if (y == 1) {
                quote.setMinYear1(minRet); quote.setMaxYear1(maxRet);
                quote.setProfitYear1(profit); quote.setFeesYear1(fees); quote.setTaxesYear1(tax);
            } else if (y == 5) {
                quote.setMinYear5(minRet); quote.setMaxYear5(maxRet);
                quote.setProfitYear5(profit); quote.setFeesYear5(fees); quote.setTaxesYear5(tax);
            } else {
                quote.setMinYear10(minRet); quote.setMaxYear10(maxRet);
                quote.setProfitYear10(profit); quote.setFeesYear10(fees); quote.setTaxesYear10(tax);
            }
        }

        mv.addObject("result", quote);
        return mv;
    }

    @PostMapping("/saveInvestment")
    public ModelAndView saveInvestment(@RequestParam("lumpSum") double lumpSum,
                                       @RequestParam("monthly") double monthly,
                                       @RequestParam("planType") String planType) {

        InvestmentQuote investment = new InvestmentQuote(lumpSum, monthly, planType);
        boolean saved = investmentDAO.save(investment);

        ModelAndView mv = new ModelAndView("investment");
        if (saved) {
            mv.addObject("success", "Investment saved successfully!");
        } else {
            mv.addObject("error", "Failed to save investment.");
        }

        return mv;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}

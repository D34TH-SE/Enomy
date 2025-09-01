package com.phonyt.controller;

import com.phonyt.dao.CurrencyDAO;
import com.phonyt.model.Conversion;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

@Controller
public class CurrencyController {

    @PostMapping("/convert")
    public ModelAndView convertCurrency(@RequestParam double amount,
                                        @RequestParam String fromCurrency,
                                        @RequestParam String toCurrency) {
        ModelAndView mv = new ModelAndView("currency");
        try {
            String apiUrl = "https://open.er-api.com/v6/latest/" + fromCurrency;
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            Scanner sc = new Scanner(conn.getInputStream());
            StringBuilder json = new StringBuilder();
            while (sc.hasNext()) {
                json.append(sc.nextLine());
            }
            sc.close();

            JSONObject obj = new JSONObject(json.toString());
            double rate = obj.getJSONObject("rates").getDouble(toCurrency);
            double converted = amount * rate;

            Conversion conversion = new Conversion(amount, fromCurrency, toCurrency, converted);
            CurrencyDAO dao = new CurrencyDAO();
            dao.save(conversion);

            mv.addObject("result", converted);
            mv.addObject("toCurrency", toCurrency);
        } catch (Exception e) {
            e.printStackTrace();
            mv.addObject("error", "Conversion failed.");
        }
        return mv;
    }
}

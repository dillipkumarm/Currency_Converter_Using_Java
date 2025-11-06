package service;

import model.CurrencyResponse;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import util.HttpClientUtil;

public class CurrencyService {

    private static final String API_URL =
            "https://api.exchangerate-api.com/v4/latest/";

    // Fetches live exchange rate and returns model object
    public CurrencyResponse fetchRates(String baseCurrency) throws Exception {
        String response = HttpClientUtil.sendGET(API_URL + baseCurrency);

        JSONObject json = new JSONObject(response);
        String base = json.getString("base");
        JSONObject ratesObj = json.getJSONObject("rates");

        // Convert JSON object to Map
        Map<String, Double> rates = new HashMap<>();

        for (String key : ratesObj.keySet()) {
            rates.put(key, ratesObj.getDouble(key));
        }


        return new CurrencyResponse(base, rates);
    }

    // Convert currency
    public double convert(double amount, String base, String target) throws Exception {
        CurrencyResponse currencyResponse = fetchRates(base);

        if (!currencyResponse.getRates().containsKey(target)) {
            throw new IllegalArgumentException("Invalid target currency: " + target);
        }

        double rate = currencyResponse.getRates().get(target);
        return amount * rate;
    }
}

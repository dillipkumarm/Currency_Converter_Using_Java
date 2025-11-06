package model;

import java.util.Map;

public class CurrencyResponse {
    private String base;
    private Map<String, Double> rates;

    public CurrencyResponse(String base, Map<String, Double> rates) {
        this.base = base;
        this.rates = rates;
    }

    public String getBase() {
        return base;
    }

    public Map<String, Double> getRates() {
        return rates;
    }
}

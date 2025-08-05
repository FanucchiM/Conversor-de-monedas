package org.example.Utils;

import org.example.Models.ExchangeRateResponse;
import com.google.gson.Gson;

public class JsonParserUtil {
    public static ExchangeRateResponse parseRate (String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, ExchangeRateResponse.class);
    }
}

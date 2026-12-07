package com.alphafeed.io.util;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class HttpUtils {
    
    private HttpUtils() {
        // Utility class, no instantiation
    }
    
    public static OkHttpClient createHttpClient() {
        return new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();
    }
    
    public static OkHttpClient createWebSocketHttpClient() {
        return new OkHttpClient.Builder()
                .readTimeout(0, TimeUnit.MILLISECONDS) // Disable timeouts for WebSockets
                .build();
    }
    
    public static Request.Builder createAuthenticatedRequestBuilder(String url, String apiKey) {
        return new Request.Builder()
                .url(url)
                .header("X-API-KEY", apiKey);
    }
    
    public static void addInstrumentParameters(HttpUrl.Builder urlBuilder, 
                                               List<String> instrumentNames, 
                                               List<Integer> instrumentIds) {
        if (instrumentNames != null && !instrumentNames.isEmpty()) {
            urlBuilder.addQueryParameter("instrument_names", String.join(",", instrumentNames));
        }

        if (instrumentIds != null && !instrumentIds.isEmpty()) {
            urlBuilder.addQueryParameter("instrument_ids", instrumentIds.stream()
                    .map(String::valueOf)
                    .reduce((a, b) -> a + "," + b)
                    .orElse(""));
        }
    }
    
    public static void addFilterParameters(HttpUrl.Builder urlBuilder,
                                          Integer minScore,
                                          Float minStrength,
                                          List<String> reasonCodes) {
        if (minScore != null) {
            urlBuilder.addQueryParameter("min_score", String.valueOf(minScore));
        }

        if (minStrength != null) {
            urlBuilder.addQueryParameter("min_strength", String.valueOf(minStrength));
        }

        if (reasonCodes != null && !reasonCodes.isEmpty()) {
            urlBuilder.addQueryParameter("reason_codes", String.join(",", reasonCodes));
        }
    }

    public static void addEventFilterParameters(HttpUrl.Builder urlBuilder,
                                                List<String> eventSignalTypes,
                                                List<String> impact,
                                                List<String> currencyCodes,
                                                List<String> eventTypes) {
        if (eventSignalTypes != null && !eventSignalTypes.isEmpty()) {
            urlBuilder.addQueryParameter("event_signal_type",
                    eventSignalTypes.stream().map(String::toUpperCase).collect(Collectors.joining(",")));
        }

        if (impact != null && !impact.isEmpty()) {
            urlBuilder.addQueryParameter("impact", String.join(",", impact));
        }

        if (currencyCodes != null && !currencyCodes.isEmpty()) {
            urlBuilder.addQueryParameter("currency_code", String.join(",", currencyCodes));
        }

        if (eventTypes != null && !eventTypes.isEmpty()) {
            urlBuilder.addQueryParameter("event_types",
                    eventTypes.stream().map(String::toUpperCase).collect(Collectors.joining(",")));
        }
    }
    
    public static void addPaginationParameters(HttpUrl.Builder urlBuilder, Integer limit, Integer offset) {
        if (limit != null) {
            urlBuilder.addQueryParameter("limit", String.valueOf(limit));
        }

        if (offset != null) {
            urlBuilder.addQueryParameter("offset", String.valueOf(offset));
        }
    }
}

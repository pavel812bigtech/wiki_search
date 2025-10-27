package com.example;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public class ResponseParser {
    public List<SearchResult> parse(String json) {
        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(json, JsonObject.class);
        JsonArray searchResults = jsonObject.getAsJsonObject("query").getAsJsonArray("search");

        List<SearchResult> results = new ArrayList<>();
        for (int i = 0; i < searchResults.size(); i++) {
            JsonObject item = searchResults.get(i).getAsJsonObject();
            SearchResult result = new SearchResult();
            result.setPageId(item.get("pageid").getAsInt());
            result.setTitle(item.get("title").getAsString());
            result.setSnippet(item.get("snippet").getAsString());
            results.add(result);
        }
        return results;
    }
}
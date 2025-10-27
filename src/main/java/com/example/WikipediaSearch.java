package com.example;


import java.awt.Desktop;
import java.net.URI;
import java.util.List;

public class WikipediaSearch {
    private final WikipediaHttpClient httpClient;
    private final ResponseParser responseParser;

    public WikipediaSearch() {
        this.httpClient = new WikipediaHttpClient();
        this.responseParser = new ResponseParser();
    }

    public List<SearchResult> search(String query) throws Exception {
        String jsonResponse = httpClient.fetchData(query);
        return responseParser.parse(jsonResponse);
    }

    public void openArticleInBrowser(int pageId) throws Exception {
        String url = "https://ru.wikipedia.org/w/index.php?curid=" + pageId;
        Desktop.getDesktop().browse(new URI(url));
    }
}
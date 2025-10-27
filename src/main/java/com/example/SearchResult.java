package com.example;

public class SearchResult {
    private int pageId;
    private String title;
    private String snippet;

    // Геттеры и сеттеры

    @Override
    public String toString() {
        return "Title: " + title + "\nSnippet: " + snippet + "\n";
    }

    public int getPageId() {
        return pageId;
    }

    public void setPageId(int pageId) {
        this.pageId = pageId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }
}
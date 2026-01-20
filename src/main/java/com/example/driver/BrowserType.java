package com.example.driver;

public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    public static BrowserType fromString(String browser) {
        if (browser == null) {
            return CHROME;
        }
        switch (browser.trim().toLowerCase()) {
            case "firefox":
                return FIREFOX;
            case "edge":
                return EDGE;
            default:
                return CHROME;
        }
    }
}

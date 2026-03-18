package com.Services;

import java.io.BufferedReader; //Reads characters and allows the reading of line by line
import java.io.InputStreamReader; //Converts bytes into readable characters
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
public class WikiRandomApi {
    public String getRandomWiki() {// uses the public wikipedia api to get a random json formatted page then
        // parses it
        boolean checkingPageExists = true;
        while (checkingPageExists) {
            try {
                String api = "https://en.wikipedia.org/w/api.php?action=query&list=random&rnnamespace=0&rnlimit=1&format=json";

                URI uri = new URI(api);
                URL url = uri.toURL();

                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestProperty("User-Agent", "MyApp/1.0");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                String line = reader.readLine();
                reader.close();

                int start = line.indexOf("\"title\":\"") + 9; // Parses the link out of the JSON till if statement
                int end = line.indexOf("\"", start);

                String title = line.substring(start, end);

                String link = "https://en.wikipedia.org/wiki/" + title.replace(" ", "_");
                // makes sure the user recieves a page with proper info
                if (pageExistChecker(link) && pageNotIsolated(link) && pageNotStub(link)) {
                    return link;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return " "; // returns nothing just to satisfy method
    }

    public boolean pageExistChecker(String url) {
        try {
            Document doc = Jsoup.connect(url).get();

            // Check if the page contains the text that means this page does not exist
            if (doc.text().contains("The article that you're looking for doesn't exist.")) {
                return false;// if page does not exist return false
            } else {
                return true;// else if page exists return true
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;// returns false if cannot find the url
    }

    public boolean pageNotIsolated(String url) {// if the page has >2 links returns true and page is not isolated
        try {

            Document doc = Jsoup.connect(url).get();
            int internalLinks = doc.select("#mw-content-text a[href^='/wiki/']").size();
            boolean isNotIsolated = internalLinks > 2;
            return isNotIsolated;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean pageNotStub(String url) {// if the page is not a stub page(short article) it returns true
        try {

            Document doc = Jsoup.connect(url).get();
            boolean isNotStub = doc.select("div.stub").isEmpty();
            return isNotStub;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
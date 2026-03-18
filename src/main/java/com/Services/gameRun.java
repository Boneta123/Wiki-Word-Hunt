package com.Services;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;

import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class gameRun {
    private int userScore;
    private String current;
    private String first;
    private String target;
    private String previous;
    private String winMessage;
    private final WikiRandomApi randomWiki;

    public gameRun(WikiRandomApi randomWiki) {// default values of just spaces upon creation of obj
        this.randomWiki = randomWiki;
        userScore = 0;
        current = null;
        first = null;
        target = null;
        previous = null;
        winMessage = null;
    }

    public void gameInitialize() {// starts the game with a current page and a target page and 0 score
        userScore = 0;
        current = randomWiki.getRandomWiki();
        first = current;
        previous = current;
        target = randomWiki.getRandomWiki();
        winMessage = null;
    }

    public void gameInitializeSetPoints(String start, String end) {// Starts the game with a user input start/end
        if ((start.contains("en.wikipedia.org")) && end.contains("en.wikipedia.org")) {// makes both links are wikipedia
                                                                                       // links
            userScore = 0;
            current = start;
            first = start;
            previous = start;
            target = end;
            winMessage = null;
        }
    }

    public void gameStartOver() {// Restarts the game with 0 score and same start/end
        userScore = 0;
        current = first;
        previous = first;
        winMessage = null;
        winMessage = null;
    }

    public void checkForExistingLink(String link, String nextDestination) {// Confirms the users link exists on
        // the page
        Map<String, String> linkMap = new HashMap<>();// creates the empty hasmap
        // getting the doc with Jsoup and parsing it for all href texts
        try {
            Document doc = Jsoup.connect(link).get();
            Elements links = doc.select("#mw-content-text a[href^=/wiki/]");
            for (Element l : links) {
                String visibleText = l.text(); // the hyperlink text the user sees
                String href = l.attr("href");// the actual link
                linkMap.put(visibleText, href); // gives a key of visible text and a value of its link
            }
        } catch (IOException e) {
            ;
        }
        // updates score and the current link if the link exists
        if (linkMap.containsKey(nextDestination)) {
            userScore += 1;
            previous = current;
            current = "https://en.wikipedia.org" + linkMap.get(nextDestination);
        }
    }

    public boolean checkWin() { // checks if the game is won using just the ending text of the link
        if ((current.substring(current.lastIndexOf('/'))).equals(target.substring(target.lastIndexOf('/')))) {
            winMessage = "Congrats You Won and Found the Target!";
            return true;
        } else {
            return false;
        }
    }

    public int getUserScore() {// returns the users score
        return userScore;
    }

    public String getCurrentLink() {// returns the current link
        return current;
    }

    public String getFirstLink() {// returns the first link
        return first;
    }

    public String getTargetLink() {// returns the target link
        return target;
    }

    public String getWinMessage() {// returns the win message
        return winMessage;
    }

    public void returnPreviousLink() {// changes current to previous
        if (previous != current) {
            current = previous;
            userScore += 1;
        }
    }
}
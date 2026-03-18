package com.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import com.Services.gameRun;

import org.springframework.ui.Model;

@Controller
public class handleInputURL {
    private final gameRun game;// initialize the gameRun service

    public handleInputURL(gameRun game) {// Injects the bean for gameRun
        this.game = game;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("firstLink", game.getFirstLink());
        model.addAttribute("currentLink", game.getCurrentLink());
        model.addAttribute("score", game.getUserScore()); //
        model.addAttribute("targetLink", game.getTargetLink());
        model.addAttribute("winMessage", game.getWinMessage());
        return "index"; // Returns index.html with a redirect route so the / is always the same
    }

    @PostMapping("/gameRun")
    public String gameRunning(@RequestParam("nextDestination") String nextDestination,
            Model model) {
        if (game.checkWin()) {// If the game has been won nothing changes
                              // upon input
            return "redirect:/";
        } else if (game.getCurrentLink() != null) {// checks if there is a current link
            // if there is a current link runs the hash is made and nextDestination is
            // processed
            game.checkForExistingLink(game.getCurrentLink(), nextDestination);
            game.checkWin();
        }
        return "redirect:/";
    }

    @PostMapping("/previousLink") // Changes current to previous link
    public String previousLink(Model model) {
        if (!game.checkWin()) {
            game.returnPreviousLink();
        }
        return "redirect:/";
    }

    @PostMapping("/gameStartOver") // resets the game with the same starting and ending pages as previous
    public String gameRestart(Model model) {
        game.gameStartOver();
        return "redirect:/";
    }

    @PostMapping("/gameStartSelect") // Starts the game with a target and goal of choice
    public String gameStartSelect(Model model, String start, String end) {
        game.gameInitializeSetPoints(start, end);
        return "redirect:/";
    }

    @PostMapping("/gameStartRandom") // Starts the game with random wiki pages;
    public String gameStartRandom(Model model) {
        game.gameInitialize();
        return "redirect:/";
    }

}

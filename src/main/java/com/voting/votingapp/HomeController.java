package com.voting.votingapp;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
@Controller
public class HomeController {
    private Results results=new Results();
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("results", results);
        return "index";
    }

    @PostMapping("/vote")
    public String vote(@RequestParam String option, Model model) {
       
        results.vote(option);
        model.addAttribute("results", results);
        return "index";
    }
}
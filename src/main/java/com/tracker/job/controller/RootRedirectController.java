package com.tracker.job.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * RootRedirectController: Browser me root URL '/' open karne par automatically Swagger UI ('/swagger-ui.html') par redirect kar deta hai.
 */
@Controller
public class RootRedirectController {

    @GetMapping("/")
    public String redirectToSwagger() {
        return "redirect:/swagger-ui.html";
    }
}

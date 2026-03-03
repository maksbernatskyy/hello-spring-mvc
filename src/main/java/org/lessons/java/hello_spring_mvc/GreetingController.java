package org.lessons.java.hello_spring_mvc;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class GreetingController {

    @GetMapping("/greeting")
    public String greeting(Model model,
            @RequestParam(name = "name") String name) {
        model.addAttribute("name", name);
        model.addAttribute("time", LocalTime.now());
        return "greeting";
    }

}

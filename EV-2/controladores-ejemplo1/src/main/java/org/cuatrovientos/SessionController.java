package org.cuatrovientos;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/session")
public class SessionController {

    @GetMapping("/login") // login?username=Ane
    @ResponseBody
    public String login(@RequestParam String username, HttpSession session) {
        session.setAttribute("username", username);
        return "Logged in";
    }

    @GetMapping("/home")
    @ResponseBody
    public String home(HttpSession session) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "You are no logged in";
        }
        return "Hello, " + username;
    }

    @GetMapping("/logout")
    @ResponseBody
    public String logout(HttpSession session){
        session.invalidate();
        return "Log out";
    }
    
}

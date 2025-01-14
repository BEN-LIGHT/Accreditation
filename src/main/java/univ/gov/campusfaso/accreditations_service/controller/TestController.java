package univ.gov.campusfaso.accreditations_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/helloWorld")
    public String hello() {

        String message = "Hello, world!";
        return message;
    }
}
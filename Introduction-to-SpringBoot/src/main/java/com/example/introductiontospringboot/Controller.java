package com.example.introductiontospringboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller {
    @GetMapping("Get/name")
    public String name() {
        return "My name is Maysun Alharbi";
    }
        @GetMapping("Get/age")
                public String age(){
            return "My age is 24";
        }

        @GetMapping("Get/check")
    public String check(){
        return "Everything OK";
        }
        @GetMapping("Get/health")
    public String health(){
        return "Server health is up running";
        }
        @GetMapping("Get/names")
    public String [] names(){
            String []  names= {"Maysun", "Muath", "Anas", "Faisel"};
            return names;
        }
    }



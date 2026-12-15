package com.example.task1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {

    // return my name
    @GetMapping("/name")
    public String name (){
        return "My name is Rakan Almutairi";
    }

    // return my age
    @GetMapping("/age")
    public String age (){
        return "My age is 23";
    }

    // check the server
    @GetMapping("/check/status")
    public String checkStatus (){
        return "Everything OK";
    }

    // check health of server
    @GetMapping("/health")
    public String health (){
        return "Server health is up and running";
    }

    // Students name
    @GetMapping("/names")
    public String [] names  (){
        String names [] = {"Rakan", "Khalid", "Fahad", "Nasser"};
        return names;
    }

    // return my major
    @GetMapping("/major")
    public String major(){
        return "My major is Software Engineering";
    }

    // hello message
    @GetMapping("/hello")
    public String hello (){
        return "Hello World!";
    }


    // return my University
    @GetMapping("/university")
    public String university (){
        return "I'm graduated from PMU university";
    }

    // My bootcamp
    @GetMapping("/bootcamp")
    public String bootcamp (){
        return "I'm in a Java Web Development & AI Integration bootcamp in  Tuwaiq Academy";
    }

    // return my skills
    @GetMapping("/skills")
    public String [] skills (){
        String skills [] = {"Java", "OOP", "Git", "Spring boot"};
        return skills;
    }

    // return ID
    @GetMapping("/id")
    public String id (){
        return "202101518";
    }

    // random method
    @GetMapping("/random")
    public int random(){
        return (int)(Math.random()* 100);
    }

}

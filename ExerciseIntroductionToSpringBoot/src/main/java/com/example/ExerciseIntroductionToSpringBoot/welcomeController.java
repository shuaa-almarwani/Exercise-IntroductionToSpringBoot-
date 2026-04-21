package com.example.ExerciseIntroductionToSpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class welcomeController {
    @GetMapping("/name")
    public String getName()
    {
        String name = "Shuaa";
        return "My name is " + name;
    }
    @GetMapping("/age")
    public String getAge()
    {

        return "My age is 26 ";
    }
    @GetMapping("/check/status")
    public String getStatus()
    {

        return "Everything OK ";
    }
    @GetMapping("/health")
    public String getHealth()
    {

        return "Server health is up and running  ";
    }
    @GetMapping("/names")
    public List<String>  getNames(){
        List<String> names = new ArrayList<>();
        names.add("Shuaa");
        names.add("Amal");
        names.add("Sara");
        names.add("Norah");
        return names;
    }

}

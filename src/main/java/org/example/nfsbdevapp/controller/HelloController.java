package org.example.nfsbdevapp.controller;

import org.example.nfsbdevapp.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    //http://localhost:8080/api/hello
    @GetMapping
    public String sayHello() {
        return  "Hello World";
    }

    //http://localhost:8080/api/hello/second
    @GetMapping("/second")
    public String sayHello2() {
        return  "Hello World 2";
    }

    //http://localhost:8080/api/hello => in Body params übergeben
    @PostMapping
    public String printValue(@RequestBody Student value) {
        return "Hello " + value.firstName() + " " + value.lastName() + " "  + value.age();
    }

    //http://localhost:8080/api/hello/123
    @GetMapping("/{id}")
    public String printValue(@PathVariable int id) {
        return "Hello your id is: " + id;
    }

    //http://localhost:8080/api/hello/search?query=hello
    @GetMapping("/search")
    public String printQuery(@RequestParam String query) {
        return "Hello your query is: " + query;
    }
}

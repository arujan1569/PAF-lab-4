package demo1.example.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController 
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }

   
    @GetMapping("/greet") 
    public String simpleGreet() {
        return "Welcome to Spring Boot!"; 
    }

   
    @GetMapping("/greet/{name}") 
    public String personalizedGreet(
            @PathVariable("name") String name, 
            @RequestParam(value = "message", required = false) String message 
    ) {
       
        if (message != null && !message.isEmpty()) {
            return "Hello " + name + "! " + message; 
        }
        
       
        return "Hello " + name + "! Welcome to Spring Boot!"; 
    }
}
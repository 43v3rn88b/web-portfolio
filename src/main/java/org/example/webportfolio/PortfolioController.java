package org.example.webportfolio;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.List;

@Controller // This annotation tells Spring this class handles web requests (MVC)
public class PortfolioController {

    @GetMapping("/") // Maps the root URL (localhost:8080/) to this method
    public String home(Model model) {
        // 1. Prepare the Data (Model)
        model.addAttribute("name", "Alex Developer");
        model.addAttribute("bio", "I build Java applications.");

        // 2. Return the View name
        // "home" means Spring looks for home.html in resources/templates
        return "home";
    }

    @GetMapping("/projects")
    public String projects(Model model) {
        // Mocking data (in a real app, this would come from a Database)
        List<Project> projectList = Arrays.asList(
                new Project("E-Commerce App", "Built with Spring Boot", "https://via.placeholder.com/150"),
                new Project("Weather API", "Fetches live weather data", "https://via.placeholder.com/150")
        );

        // Add the list to the model so the HTML can use it
        model.addAttribute("projects", projectList);

        return "projects";
    }

    // 1. SHOW the form (GET Request)
    @GetMapping("/contact")
    public String showContactForm(Model model) {
        // We must send an empty object to the view so the form knows what structure to use
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }

    // 2. PROCESS the form (POST Request)
    @PostMapping("/contact")
    public String submitContactForm(@ModelAttribute ContactForm contactForm, Model model) {
        // Spring automatically puts the HTML form data into this 'contactForm' Java object!

        // In a real app, you would save this to a database or send an email.
        // For now, we will just print it to the system console to prove it worked.
        System.out.println("Received message from: " + contactForm.getName());
        System.out.println("Message: " + contactForm.getMessage());

        // Send a success message back to the user
        model.addAttribute("successMessage", "Thanks " + contactForm.getName() + "! I received your message.");

        // Return the same view to show the success message
        return "contact";
    }
}

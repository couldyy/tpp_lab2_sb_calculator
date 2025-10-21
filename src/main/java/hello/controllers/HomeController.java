package hello.controllers;

import net.objecthunter.exp4j.ValidationResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import java.nio.charset.StandardCharsets;

//@RestController
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/sendExpression")
    public String sendExpression(@RequestParam("expression") String expression, Model model) {
        String result;
        try {
            Expression e = new ExpressionBuilder(expression).build();
            result = String.valueOf(e.evaluate());
        } catch (Exception ex) {
            result = "error";
            model.addAttribute("errorMessage", "Invalid expression: " + ex.getMessage());
        }
        model.addAttribute("expression", expression);
        model.addAttribute("result", result);
        return "index";
    }
}

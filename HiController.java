package harini.example.harini;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class HiController {

    @GetMapping("/hai")
    public String sayHai() {
        return "Myself HARINI PRITHIKA";
    }

    @PostMapping("/feedback")
    public String getFeedback(@RequestBody String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return "Please provide a valid answer!";
        }

        String lowerAnswer = answer.toLowerCase();

        if (lowerAnswer.contains("team") || lowerAnswer.contains("collaborate")) {
            return "Great! Emphasizing teamwork is excellent.";
        } else if (lowerAnswer.contains("lead") || lowerAnswer.contains("manage")) {
            return "Leadership skills are impressive!";
        } else if (lowerAnswer.contains("learning") || lowerAnswer.contains("growth")) {
            return "Highlighting growth mindset!";
        } else {
            return "Good answer! Try adding examples of teamwork or achievements.";
        }
    }
}

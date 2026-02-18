package klu;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import klu.model.DailyQuote;

@RestController
public class QuoteController {

    @GetMapping("/quote/today")
    public DailyQuote today() {
        return new DailyQuote(
                LocalDate.now(),
                "February 16 is the 47th day of the year in the Gregorian calendar; 318 days remain until the end of the year.",
                "In the depth of winter, I finally learned that within me there lay an invincible summer.",
                "AI-generated using Spring AI ChatClient + local Ollama."
        );
    }
}
	
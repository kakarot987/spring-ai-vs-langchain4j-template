package dev.example.aicompare.web;

import dev.example.aicompare.service.AiAnswerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AskController {

    private final AiAnswerService springAi;
    private final AiAnswerService langChain4j;

    public AskController(
            @Qualifier("spring-ai") AiAnswerService springAi,
            @Qualifier("langchain4j") AiAnswerService langChain4j) {
        this.springAi = springAi;
        this.langChain4j = langChain4j;
    }

    @GetMapping("/frameworks")
    public Map<String, Object> frameworks() {
        return Map.of("frameworks", new String[] { "spring-ai", "langchain4j" });
    }

    @PostMapping("/{framework}/ask")
    public AskResponse ask(@PathVariable String framework,
                           @Valid @RequestBody AskRequest request) {
        AiAnswerService service = switch (framework) {
            case "spring-ai" -> springAi;
            case "langchain4j" -> langChain4j;
            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Use spring-ai or langchain4j");
        };
        return new AskResponse(framework, service.answer(request.question()));
    }
}

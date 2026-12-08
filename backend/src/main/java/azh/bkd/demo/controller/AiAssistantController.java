package azh.bkd.demo.controller;

import azh.bkd.demo.dto.AiChatRequest;
import azh.bkd.demo.dto.AiChatResponse;
import azh.bkd.demo.service.AiAssistantService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiAssistantController {

    private final AiAssistantService aiService;

    public AiAssistantController(AiAssistantService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ResponseEntity<AiChatResponse> chat(
            @Valid @RequestBody AiChatRequest request,
            Authentication authentication) {

        String role = authentication.getAuthorities()
                .stream()
                .findFirst()
                .map(authority ->
                    authority.getAuthority().replace("ROLE_", ""))
                .orElse("UNKNOWN");

        try {
            String reply = aiService.chat(request.message(), role);

            return ResponseEntity.ok(
                new AiChatResponse("AZHly Assistant", role, reply)
            );

        } catch (IllegalStateException ex) {

            if ("AI_NOT_CONFIGURED".equals(ex.getMessage())) {
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new AiChatResponse(
                        "AZHly Assistant", role,
                        "AI is not configured yet. Please try again later."
                    ));
            }

            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(new AiChatResponse(
                    "AZHly Assistant", role,
                    "The AI service could not complete your request."
                ));
        }
    }
}

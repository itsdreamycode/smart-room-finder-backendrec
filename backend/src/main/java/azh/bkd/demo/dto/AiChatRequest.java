package azh.bkd.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AiChatRequest(
    @NotBlank(message = "Message cannot be empty.")
    @Size(max = 2000, message = "Message is too long.")
    String message
) {}

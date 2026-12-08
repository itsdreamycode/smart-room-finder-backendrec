package azh.bkd.demo.dto;

public record AiChatResponse(
    String assistant,
    String role,
    String reply
) {}

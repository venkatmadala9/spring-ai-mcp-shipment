
package com.example.shipment.controller;

import com.example.shipment.model.ShipmentRequest;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/shipment")
public class ShipmentController {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${mcp.server.url}")
    private String mcpServerUrl;

    @GetMapping("/extract/{shipmentId}")
    public String extractShipmentInfo(@PathVariable String shipmentId) {
        String shipmentApiUrl = mcpServerUrl + "/api/shipment/" + shipmentId;
        String shipmentJson = restTemplate.getForObject(shipmentApiUrl, String.class);

        String toolCall = String.format("Use tool shipmentInfoExtractor with arguments:
{
  "shipmentInfo": %s
}", shipmentJson);

        UserMessage userMessage = new UserMessage(toolCall);
        AssistantMessage response = chatClient.call(userMessage);
        return response.getContent();
    }
}

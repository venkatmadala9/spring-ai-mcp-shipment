
package com.example.shipment.tools;

import org.springframework.ai.tool.Tool;
import org.springframework.ai.tool.ToolExecutionRequest;
import org.springframework.ai.tool.ToolExecutionResult;
import org.springframework.stereotype.Component;

@Component
public class ShipmentInfoTool implements Tool {

    @Override
    public String getName() {
        return "shipmentInfoExtractor";
    }

    @Override
    public String getDescription() {
        return "Extracts shipment details like status, dates, and locations from JSON.";
    }

    @Override
    public ToolExecutionResult execute(ToolExecutionRequest request) {
        String shipmentJson = request.getArguments().get("shipmentInfo").toString();

        String prompt = String.format("You are a shipment assistant. Given the following shipment JSON, extract the following details:
" +
            "- Shipment Status
" +
            "- Pickup Date
" +
            "- Delivery Date
" +
            "- Pickup Location
" +
            "- Delivery Location

" +
            "JSON:
%s

" +
            "Respond in JSON format:
" +
            "{
" +
            "  "status": "...",
" +
            "  "pickup_date": "...",
" +
            "  "delivery_date": "...",
" +
            "  "pickup_location": "...",
" +
            "  "delivery_location": "..."
" +
            "}
", shipmentJson);

        return ToolExecutionResult.from(prompt);
    }
}

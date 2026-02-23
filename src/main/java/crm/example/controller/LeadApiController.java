package crm.example.controller;

import crm.example.dto.LeadRequestDTO;
import crm.example.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/leads")
@RequiredArgsConstructor
public class LeadApiController {

    private final LeadService leadService;

    @PostMapping
    public ResponseEntity<?> createLead(
            @RequestHeader("X-API-KEY") String apiKey,
            @Valid @RequestBody LeadRequestDTO dto) {

        Long id = leadService.createOrUpdateLead(apiKey, dto);

        return ResponseEntity.ok(Map.of("leadId", id));
    }
}

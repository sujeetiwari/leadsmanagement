package crm.example.controller;

import crm.example.entity.Lead;
import crm.example.entity.LeadStatus;
import crm.example.repo.LeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/api/leads")
@RequiredArgsConstructor
public class AdminLeadController {

    private final LeadRepository leadRepository;

    @GetMapping
    public Page<Lead> list(Pageable pageable) {
        return leadRepository.findAll(pageable);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
            @RequestParam LeadStatus status) {

        Lead lead = leadRepository.findById(id)
                .orElseThrow();

        lead.setStatus(status);
        leadRepository.save(lead);

        return ResponseEntity.ok("Status updated");
    }
}

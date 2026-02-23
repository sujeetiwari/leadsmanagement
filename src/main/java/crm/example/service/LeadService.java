package crm.example.service;

import crm.example.dto.LeadRequestDTO;
import crm.example.entity.Lead;
import crm.example.entity.LeadStatus;
import crm.example.entity.Website;
import crm.example.exception.UnauthorizedWebsiteException;
import crm.example.repo.LeadRepository;
import crm.example.repo.WebsiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LeadService {

    private final LeadRepository leadRepository;
    private final WebsiteRepository websiteRepository;

    public Long createOrUpdateLead(String apiKey, LeadRequestDTO dto) {

        Website website = websiteRepository
                .findByApiKeyAndActiveTrue(apiKey)
                .orElseThrow(UnauthorizedWebsiteException::new);

        String uid = dto.getLeadUid() != null
                ? dto.getLeadUid()
                : UUID.randomUUID().toString();

        Lead lead = leadRepository.findByLeadUid(uid)
                .orElse(new Lead());

        lead.setLeadUid(uid);
        lead.setPatientName(dto.getPatientName());
        lead.setMobile(dto.getMobile());
        lead.setCountry(dto.getCountry());
        lead.setEmail(dto.getEmail());
        lead.setHistory(dto.getHistory());
        lead.setCurrentUrl(dto.getCurrentUrl());
        lead.setWebsite(website);

        if (lead.getId() == null) {
            lead.setStatus(LeadStatus.NEW);
        }

        return leadRepository.save(lead).getId();
    }
}

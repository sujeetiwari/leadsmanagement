package crm.example.service;

import crm.example.entity.Website;
import crm.example.repo.WebsiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WebsiteService {

    private final WebsiteRepository websiteRepository;

    public Website createWebsite(String name, String domain) {

        if (websiteRepository.existsByDomain(domain)) {
            throw new RuntimeException("Domain already exists");
        }

        Website website = new Website();
        website.setName(name);
        website.setDomain(domain);
        website.setApiKey(UUID.randomUUID().toString());

        return websiteRepository.save(website);
    }
}


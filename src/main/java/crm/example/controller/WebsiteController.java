package crm.example.controller;

import crm.example.dto.WebsiteRequestDTO;
import crm.example.entity.Website;
import crm.example.service.WebsiteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin/api/websites")
@RequiredArgsConstructor
public class WebsiteController {

    private final WebsiteService websiteService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody WebsiteRequestDTO dto) {

        Website website = websiteService.createWebsite(
                dto.getName(),
                dto.getDomain()
        );

        return ResponseEntity.ok(Map.of(
                "id", website.getId(),
                "apiKey", website.getApiKey()
        ));
    }
}

package crm.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeadRequestDTO {

    private String leadUid;

    @NotBlank
    private String patientName;

    @NotBlank
    private String mobile;

    @NotBlank
    private String country;

    @Email
    private String email;

    private String history;
    private String currentUrl;
}

package crm.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "leads")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String leadUid;
    private String patientName;
    private String mobile;
    private String country;
    private String email;
    private String history;
    private String currentUrl;

    @Enumerated(EnumType.STRING)
    private LeadStatus status;

    @ManyToOne
    private Website website;
}

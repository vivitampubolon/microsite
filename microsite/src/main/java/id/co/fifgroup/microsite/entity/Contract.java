package id.co.fifgroup.microsite.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contracts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String contractNo;

    private String name;
    private String nik;
    private String address;
    private String birthDate;
    private String contractDate;

    private String phoneNumber;
}

package kh.edu.istad.stockMS.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, length = 100, nullable = false)
    private String name;

    @Column(unique = true, length = 12, nullable = false)
    private String phoneNumber;

    @Column(unique = true, length = 40, nullable = false)
    private String email;

    @Column(length = 100, nullable = false)
    private String address;

    @Column(nullable = false)
    private Instant createAt;

    private Instant updateAt;

}

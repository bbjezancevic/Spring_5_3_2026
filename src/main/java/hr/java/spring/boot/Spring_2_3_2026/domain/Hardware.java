package hr.java.spring.boot.Spring_2_3_2026.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Hardware {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String code;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "typeId")
    private Type type;
    private Integer stock;
}

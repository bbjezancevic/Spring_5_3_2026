package hr.java.spring.boot.Spring_2_3_2026.repository;

import hr.java.spring.boot.Spring_2_3_2026.domain.Type;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataTypeRepository extends JpaRepository<Type, Integer> {
    Type findByName(String name);
}

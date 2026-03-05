package hr.java.spring.boot.Spring_2_3_2026.repository;

import hr.java.spring.boot.Spring_2_3_2026.domain.Hardware;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Integer> {
    List<Hardware> findByCode(String code);
}

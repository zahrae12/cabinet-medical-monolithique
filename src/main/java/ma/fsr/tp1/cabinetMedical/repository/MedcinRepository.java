package ma.fsr.tp1.cabinetMedical.repository;

import ma.fsr.tp1.cabinetMedical.model.MedcinEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedcinRepository extends JpaRepository <MedcinEntity, Long> {
}

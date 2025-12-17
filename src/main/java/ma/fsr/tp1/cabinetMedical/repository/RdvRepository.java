package ma.fsr.tp1.cabinetMedical.repository;
import ma.fsr.tp1.cabinetMedical.model.RdvEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RdvRepository extends JpaRepository<RdvEntity, Long> {
}
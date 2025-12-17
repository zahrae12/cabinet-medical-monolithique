package ma.fsr.tp1.cabinetMedical.web;

import ma.fsr.tp1.cabinetMedical.model.consultationEntity;
import ma.fsr.tp1.cabinetMedical.service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    @PostMapping
    public consultationEntity createConsultation(@RequestParam Long rdvId,
                                                 @RequestParam String rapport) {
        return consultationService.createConsultation(rdvId, rapport);
    }

    @GetMapping
    public List<consultationEntity> getAllConsultations() {
        return consultationService.getAllConsultations();
    }
}

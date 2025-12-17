package ma.fsr.tp1.cabinetMedical.web;

import ma.fsr.tp1.cabinetMedical.model.RdvEntity;
import ma.fsr.tp1.cabinetMedical.service.RdvService;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/rendezvous")
public class RdvController {

    private final RdvService rdvService;

    public RdvController(RdvService rdvService) {
        this.rdvService = rdvService;
    }

    @PostMapping
    public RdvEntity createRendezVous(@RequestParam Long patientId,
                                      @RequestParam Long medcinId,
                                      @RequestParam String statut) {
        return rdvService.createRendezVous(
                patientId,
                medcinId,
                new Date(),
                statut
        );
    }

    @GetMapping
    public List<RdvEntity> getAllRendezVous() {
        return rdvService.getAllRendezVous();
    }
}

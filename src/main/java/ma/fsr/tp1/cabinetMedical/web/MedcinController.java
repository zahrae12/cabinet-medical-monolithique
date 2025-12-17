package ma.fsr.tp1.cabinetMedical.web;

import ma.fsr.tp1.cabinetMedical.model.MedcinEntity;
import ma.fsr.tp1.cabinetMedical.service.MedcinService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medecins")
public class MedcinController {

    private final MedcinService medcinService;

    public MedcinController(MedcinService medcinService) {
        this.medcinService = medcinService;
    }

    @PostMapping
    public MedcinEntity createMedcin(@RequestBody MedcinEntity medcin) {
        return medcinService.createMedcin(medcin);
    }

    @GetMapping
    public List<MedcinEntity> getAllMedcins() {
        return medcinService.listMedcins();
    }
}

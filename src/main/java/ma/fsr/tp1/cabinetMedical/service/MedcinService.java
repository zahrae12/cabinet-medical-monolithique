package ma.fsr.tp1.cabinetMedical.service;

import ma.fsr.tp1.cabinetMedical.model.MedcinEntity;
import ma.fsr.tp1.cabinetMedical.repository.MedcinRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedcinService {

    private final MedcinRepository medcinRepository;

    public MedcinService(MedcinRepository medcinRepository) {
        this.medcinRepository = medcinRepository;
    }

    public MedcinEntity createMedcin(MedcinEntity medcin) {
        return medcinRepository.save(medcin);
    }

    public List<MedcinEntity> listMedcins() {
        return medcinRepository.findAll();
    }
}
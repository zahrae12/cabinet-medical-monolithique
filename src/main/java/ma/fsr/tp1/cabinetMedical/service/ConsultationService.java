package ma.fsr.tp1.cabinetMedical.service;


import ma.fsr.tp1.cabinetMedical.model.RdvEntity;
import ma.fsr.tp1.cabinetMedical.model.consultationEntity;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.repository.RdvRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final RdvRepository rendezVousRepository;

    public ConsultationService(ConsultationRepository consultationRepository,
                               RdvRepository rendezVousRepository) {
        this.consultationRepository = consultationRepository;
        this.rendezVousRepository = rendezVousRepository;
    }

    public consultationEntity createConsultation(Long rdvId, String rapport) {
        RdvEntity rdv = rendezVousRepository.findById(rdvId).orElse(null);

        consultationEntity consultation = new consultationEntity();
        consultation.setRendezVous(rdv);
        consultation.setDateConsultation(new Date());
        consultation.setRapport(rapport);

        return consultationRepository.save(consultation);
    }
    public List<consultationEntity> getAllConsultations() {
        return consultationRepository.findAll();
    }

}

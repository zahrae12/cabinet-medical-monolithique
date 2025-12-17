package ma.fsr.tp1.cabinetMedical.service;
import ma.fsr.tp1.cabinetMedical.model.MedcinEntity;
import ma.fsr.tp1.cabinetMedical.model.RdvEntity;
import ma.fsr.tp1.cabinetMedical.model.PatientEntity;
import ma.fsr.tp1.cabinetMedical.repository.MedcinRepository;
import ma.fsr.tp1.cabinetMedical.repository.RdvRepository;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;

import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RdvService {

    private final RdvRepository rendezVousRepository;
    private final PatientRepository patientRepository;
    private final MedcinRepository medcinRepository;

    public RdvService(RdvRepository rendezVousRepository,
                             PatientRepository patientRepository,
                             MedcinRepository medcinRepository) {
        this.rendezVousRepository = rendezVousRepository;
        this.patientRepository = patientRepository;
        this.medcinRepository = medcinRepository;
    }

    public RdvEntity createRendezVous(Long patientId, Long medecinId, Date dateRdv, String statut) {
        PatientEntity patient = patientRepository.findById(patientId).orElse(null);
        MedcinEntity medecin = medcinRepository.findById(medecinId).orElse(null);

        RdvEntity rdv = new RdvEntity();
        rdv.setPatient(patient);
        rdv.setMedecin(medecin);
        rdv.setDateRdv(dateRdv);
        rdv.setStatut(statut);

        return rendezVousRepository.save(rdv);
    }
    public List<RdvEntity> getAllRendezVous() {
        return rendezVousRepository.findAll();
    }
}

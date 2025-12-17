package ma.fsr.tp1.cabinetMedical.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class RdvEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateRdv;

    private String statut;

    @ManyToOne
    private PatientEntity patient;

    @ManyToOne
    private MedcinEntity medecin;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateRdv() {
        return dateRdv;
    }

    public void setDateRdv(Date dateRdv) {
        this.dateRdv = dateRdv;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public PatientEntity getPatient() {
        return patient;
    }

    public void setPatient(PatientEntity patient) {
        this.patient = patient;
    }

    public MedcinEntity getMedecin() {
        return medecin;
    }

    public void setMedecin(MedcinEntity medecin) {
        this.medecin = medecin;
    }
}


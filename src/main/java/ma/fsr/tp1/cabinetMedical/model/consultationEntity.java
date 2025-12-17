package ma.fsr.tp1.cabinetMedical.model;


import jakarta.persistence.*;

import java.util.Date;

@Entity
public class consultationEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateConsultation;

    private String rapport;

    @OneToOne
    private RdvEntity rendezVous;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDateConsultation() {
        return dateConsultation;
    }

    public void setDateConsultation(Date dateConsultation) {
        this.dateConsultation = dateConsultation;
    }

    public String getRapport() {
        return rapport;
    }

    public void setRapport(String rapport) {
        this.rapport = rapport;
    }

    public RdvEntity getRendezVous() {
        return rendezVous;
    }

    public void setRendezVous(RdvEntity rendezVous) {
        this.rendezVous = rendezVous;
    }
}
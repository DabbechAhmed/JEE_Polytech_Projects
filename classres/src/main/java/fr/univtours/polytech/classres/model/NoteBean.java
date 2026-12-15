package fr.univtours.polytech.classres.model;
import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "NOTE_JPA")
public class NoteBean implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_NOTE")
    private Integer idNote;
    private Integer idStudent;
    private Float note;
    public NoteBean(Integer idNote, Integer idStudent, Float note) {
        this.idNote = idNote;
        this.idStudent = idStudent;
        this.note = note;
    }
    public NoteBean() {
    }
    public Integer getIdNote() {
        return idNote;
    }
    public void setIdNote(Integer idNote) {
        this.idNote = idNote;
    }
    public Integer getIdStudent() {
        return idStudent;
    }
    public void setIdStudent(Integer idStudent) {
        this.idStudent = idStudent;
    }
    public Float getNote() {
        return note;
    }
    public void setNote(Float note) {
        this.note = note;
    }

    

}

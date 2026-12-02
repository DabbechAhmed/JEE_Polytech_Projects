package fr.univtours.polytech.classres.model;
import java.io.Serializable;

public class NoteBean implements Serializable {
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

package fr.univtours.polytech.classres.model;

import java.io.Serializable;

public class ResultBean implements Serializable {
    private StudentBean studentBean;
    private NoteBean noteBean;

    public ResultBean(StudentBean studentBean, NoteBean noteBean) {
        this.studentBean = studentBean;
        this.noteBean = noteBean;
    }

    public ResultBean() {
    }

    public StudentBean getStudentBean() {
        return studentBean;
    }

    public void setStudentBean(StudentBean studentBean) {
        this.studentBean = studentBean;
    }

    public NoteBean getNoteBean() {
        return noteBean;
    }

    public void setNoteBean(NoteBean noteBean) {
        this.noteBean = noteBean;
    }
}

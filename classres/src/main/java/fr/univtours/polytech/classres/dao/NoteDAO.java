package fr.univtours.polytech.classres.dao;

import java.util.List;

import fr.univtours.polytech.classres.model.NoteBean;

public interface NoteDAO {

    public List<NoteBean> getNotesList();

    public void insertNote(NoteBean note);

    public void updateNote(NoteBean note);

}

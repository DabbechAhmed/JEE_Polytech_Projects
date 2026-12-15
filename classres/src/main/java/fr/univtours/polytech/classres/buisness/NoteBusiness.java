package fr.univtours.polytech.classres.buisness;

import java.util.List;

import fr.univtours.polytech.classres.model.NoteBean;
import fr.univtours.polytech.classres.model.ResultBean;
import fr.univtours.polytech.classres.model.StudentBean;

public interface NoteBusiness {
    public List<ResultBean> getResultsList();

    public void insertNote(NoteBean note);

    public void insertStudent(StudentBean studentBean);

    public void updateResult(ResultBean result);

    public Float computeMean(List<ResultBean> notesList);

}

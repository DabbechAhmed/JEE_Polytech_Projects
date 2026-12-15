package fr.univtours.polytech.classres.buisness;

import java.util.ArrayList;
import java.util.List;

import fr.univtours.polytech.classres.dao.NoteDAO;
import fr.univtours.polytech.classres.dao.NoteDAOImpl;
import fr.univtours.polytech.classres.dao.StudentDAO;
import fr.univtours.polytech.classres.dao.StudentDAOImpl;
import fr.univtours.polytech.classres.model.NoteBean;
import fr.univtours.polytech.classres.model.ResultBean;
import fr.univtours.polytech.classres.model.StudentBean;

public class NoteBusinessImpl implements NoteBusiness {
    // Dépendances vers les différents DAO utiles pour ce service métier.
    private NoteDAO noteDao;
    private StudentDAO studentDAO;

    public NoteBusinessImpl() {
        // Instanciation des différentes dépendances.
        this.noteDao = new NoteDAOImpl();
        this.studentDAO = new StudentDAOImpl();
    }

    @Override
    public List<ResultBean> getResultsList() {
        List<ResultBean> results = new ArrayList<ResultBean>();
        List<NoteBean> notes = noteDao.getNotesList();
        System.out.println("Nb results : " + notes.size());
        for (NoteBean noteBean : notes) {
            ResultBean resultBean = new ResultBean();
            resultBean.setNoteBean(noteBean);
            System.out.println(noteBean.getIdStudent() + " - " + noteBean.getNote());
            resultBean.setStudentBean(this.studentDAO.getStudent(noteBean.getIdStudent()));
            System.out.println(resultBean.getStudentBean().getFirstName() + " - " + resultBean.getNoteBean().getNote());
            results.add(resultBean);
        }
        return results;
    }

    @Override
    public void insertNote(NoteBean noteBean) {
        this.noteDao.insertNote(noteBean);
    }

    @Override
    public void insertStudent(StudentBean studentBean) {
        this.studentDAO.insertStudent(studentBean);
    }

    @Override
    public void updateResult(ResultBean resultBean) {
        this.noteDao.updateNote(resultBean.getNoteBean());
        this.studentDAO.updateStudent(resultBean.getStudentBean());
    }

    @Override
    public Float computeMean(List<ResultBean> resultsList) {


        Float res=0F;
        if ( resultsList==null ||resultsList.isEmpty()) {
            return null;
        }
        for (ResultBean resultBean : resultsList) {
            res+=resultBean.getNoteBean().getNote();
        }

        return res/resultsList.size();
    }

}

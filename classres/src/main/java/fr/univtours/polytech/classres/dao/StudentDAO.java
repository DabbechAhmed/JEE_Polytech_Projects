package fr.univtours.polytech.classres.dao;

import fr.univtours.polytech.classres.model.StudentBean;

public interface StudentDAO {
    public StudentBean getStudent(Integer id);

    public void insertStudent(StudentBean student);

    public void updateStudent(StudentBean student);

}

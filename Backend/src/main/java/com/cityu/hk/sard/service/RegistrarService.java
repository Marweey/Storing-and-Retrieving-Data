package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.AccountPO;
import com.cityu.hk.sard.model.po.StudentPO;
import com.cityu.hk.sard.model.po.TeacherPO;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public interface RegistrarService {
    List<AccountPO> getUnenteredStudents();
    List<AccountPO> getUnenteredTeachers();
    void submitStudentPO(StudentPO studentPO);

    void submitTeacherPO(TeacherPO teacherPO);

    void submitPlagiarismCheck(String studentId, String thesisId, String repetition, String conclusion);

    List<TeacherPO> getInternalTeachers();

    List<TeacherPO> getExternalTeachers();

    List<TeacherPO> getAllTeacher();

    List<StudentPO> getAllStudent();

    void submitAssignment(String studentId, String teacherId);

    void deleteAssignment(String studentId, String teacherId);

    String generateEvaluation(String thesisId, String studentId);

    void assignDefense(String thesis, String secretaryId, String teacherId1, String teacherId2, String teacherId3, String place, Date deadline);
}

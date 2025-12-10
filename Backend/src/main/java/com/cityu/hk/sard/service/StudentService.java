package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.StudentPO;
import org.springframework.stereotype.Service;

@Service
public interface StudentService {

    StudentPO getStudentById(String studentId);
    String getStudentNameById(String studentId);
    void finishDraft(String thesisId);
    void addNewThesis(String studentId, String title);

}

package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.TeacherPO;
import org.springframework.stereotype.Service;

@Service
public interface TeacherService {

    TeacherPO getOneById(String teacherId);

    void reviewProposal(String thesisId,  String result);

    void updatePhoneByTeacherId(String phone,String teacherId);

    void updateEmailByTeacherId(String email,String teacherId);

    void approveDraft(String thesisId);

    void approveDefence(String thesisId);

    void approveDeffer(String thesisId);

    void defenseResolution(String thesisId);
    String getTeacherNameById(String teacherId);

    void finishDelete(String thesisId);

    void finishBeforeDefense(String thesisId);

    void finishAfterDefense(String thesisId);
}

package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.ThesisDefensePO;
import com.cityu.hk.sard.model.vo.DefensedThesisVO;
import com.cityu.hk.sard.model.vo.ThesisDefenseVO;

import java.util.List;

public interface ThesisDefenseService {
    List<ThesisDefensePO> getDefenseThesisByTeacherId(String teacherId);

    List<ThesisDefensePO> getDefenseThesisByTeacher1Id(String teacherId);

    List<ThesisDefensePO> getAllDefenseThesisByTeachersId(String teacherId);

    ThesisDefensePO getDefenseByDefenseId(String defenseId);

    DefensedThesisVO getDefensedThesis(String defenseId);
    void saveInformation(ThesisDefenseVO thesisDefenseVO);

    void saveDeferredInformation(ThesisDefenseVO thesisDefenseVO);

    ThesisDefensePO findDefenseByThesisId(String thesisId);

    void formalSubmission(String defenseId);
}

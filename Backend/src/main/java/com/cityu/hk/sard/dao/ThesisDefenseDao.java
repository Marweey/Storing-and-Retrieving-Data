package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.ThesisDefensePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
@Mapper
public interface ThesisDefenseDao {
    void fileUpload(@Param("defense_id") String defense_id, @Param("type") String type, @Param("url") String url);

    String fileDownload(@Param("id") String id, @Param("type") String type);

    ThesisDefensePO findDefenseByThesisId(String thesisId);

    void saveInformation(ThesisDefensePO thesisDefensePO);

    List<ThesisDefensePO> findDefenseThesisByTeacherId(String teacherId);
    List<ThesisDefensePO> findDefenseThesisByTeacher1Id(String teacherId);
    List<ThesisDefensePO> findDefenseThesisByTeacher2Id(String teacherId);
    List<ThesisDefensePO> findDefenseThesisByTeacher3Id(String teacherId);
    ThesisDefensePO findDefenseByDefenseId(String defenseId);

    Date findLatestDefenseTimeByThesisId(String thesisId);

    String findReviewByThesisId(String thesisId);

    void assignDefense(@Param("thesis") String thesis, @Param("secretaryId") String secretaryId, @Param("teacherId1") String teacherId1, @Param("teacherId2") String teacherId2, @Param("teacherId3") String teacherId3, @Param("place") String place, @Param("deadline") Date deadline);
    void deleteDefense(String defenseId);

    void changeStatueToFinishDefense(int thesisId);
    void changeStatueToFinishDraft(int thesisId);
}

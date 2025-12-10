package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.PlagiarismCheckPO;
import com.cityu.hk.sard.model.po.ThesisPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface ThesisDao {
    List<ThesisPO> findThesisByTeacherId(String teacherId);

    List<ThesisPO> findThesisByStudentId(String studentId);

    List<ThesisPO> findAllThesis();

    List<ThesisPO> getThesisByStatus(String status);

    ThesisPO findOneByThesisId(String ThesisId);

    List<ThesisPO> findThesisByTeacherIdAndStatus(@Param("teacherId") String teacherId, @Param("status") String status);

    void setThesisStatue(@Param("status") String status, @Param("thesisId") String thesisId);

    void deleteOneByThesisId(String thesisId);

    void fileUpload(@Param("thesis_id") String thesis_id, @Param("type") String type, @Param("url") String url);

    String fileDownload(@Param("id") String id, @Param("type") String type);

    void addPlagiarismCheck(PlagiarismCheckPO po);

    void addNewThesis(ThesisPO thesisPO);

    void addDefense(@Param("time") int time, @Param("thesisId") String thesisId);
}

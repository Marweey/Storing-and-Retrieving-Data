package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.StudentPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface StudentDao {
    StudentPO findOneById(String studentId);
    void insertStudentPO(StudentPO studentPO);
    String getStudentNameById(String studentId);

    List<StudentPO> getAllStudent();

    void updateDistribution(@Param("studentId") String studentId, @Param("distribute") String distribute);
    void finishDraft(String thesisId);
}

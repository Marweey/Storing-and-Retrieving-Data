package com.cityu.hk.sard.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
@Mapper
public interface DistributionDao {
    String[] getStudentIdByTeacherId(String teacherId);
    String[] getTeacherIdByStudentId(String studentId);
    void submitAssignment(@Param("studentId") String studentId, @Param("teacherId") String teacherId);
    void deleteAssignment(@Param("studentId") String studentId, @Param("teacherId") String teacherId);
}

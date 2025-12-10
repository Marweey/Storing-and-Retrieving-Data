package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.TeacherPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface TeacherDao {
    TeacherPO findOneById(String teacherId);

    void updatePhoneByTeacherId(@Param("phone") String phone, @Param("teacherId") String teacherId);

    void updateEmailByTeacherId(@Param("email") String email, @Param("teacherId") String teacherId);

    void insertTeacherPO(TeacherPO teacherPO);
    String getTeacherNameById(String teacherId);
    List<TeacherPO> getInternalTeachers();

    List<TeacherPO> getExternalTeachers();

    List<TeacherPO> getAllTeacher();

    void finishDelete(String thesisId);

}

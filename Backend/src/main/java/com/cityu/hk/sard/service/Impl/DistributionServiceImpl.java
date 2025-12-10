package com.cityu.hk.sard.service.Impl;

import com.cityu.hk.sard.service.DistributionService;
import com.cityu.hk.sard.dao.DistributionDao;
import com.cityu.hk.sard.dao.StudentDao;
import com.cityu.hk.sard.dao.TeacherDao;
import com.cityu.hk.sard.model.po.StudentPO;
import com.cityu.hk.sard.model.po.TeacherPO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DistributionServiceImpl implements DistributionService {
    private DistributionDao distributionDao;
    private StudentDao studentDao;
    private TeacherDao teacherDao;

    @Autowired
    public DistributionServiceImpl(DistributionDao distributionDao, StudentDao studentDao, TeacherDao teacherDao){
        this.distributionDao = distributionDao;
        this.studentDao = studentDao;
        this.teacherDao = teacherDao;
    }


    @Override
    public List<StudentPO> getStudentByTeacherId(String teacherId) {
        String studentArr[];
        List<StudentPO> studentList = new ArrayList<>();
        studentArr = distributionDao.getStudentIdByTeacherId(teacherId);
        for(String studentId : studentArr) {
            studentList.add(studentDao.findOneById(studentId));
        }
        return studentList;
    }

    @Override
    public List<TeacherPO> getTeacherByStudentId(String studentId) {
        String teacherArr[];
        List<TeacherPO> teacherList = new ArrayList<>();
        teacherArr = distributionDao.getTeacherIdByStudentId(studentId);
        for(String teacherId : teacherArr) {
            teacherList.add(teacherDao.findOneById(teacherId));
        }
        return teacherList;
    }
}

package com.cityu.hk.sard.service;
import com.cityu.hk.sard.model.po.StudentPO;
import com.cityu.hk.sard.model.po.TeacherPO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DistributionService {
    List<StudentPO> getStudentByTeacherId(String teacherId);
    List<TeacherPO> getTeacherByStudentId(String studentId);
}

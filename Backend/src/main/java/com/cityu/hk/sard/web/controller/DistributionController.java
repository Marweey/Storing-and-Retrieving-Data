package com.cityu.hk.sard.web.controller;

import com.cityu.hk.sard.service.DistributionService;
import com.cityu.hk.sard.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/distribution")
public class DistributionController {
    private final DistributionService distributionService;

    @Autowired
    public DistributionController(DistributionService distributionService){
        this.distributionService = distributionService;
    }

    @GetMapping("/getStudentByTeacherId")
    public Result getStudentByTeacherId(@RequestParam("teacherId") String teacherId){
        return Result.success(distributionService.getStudentByTeacherId(teacherId));
    }

    @GetMapping("/getTeacherByStudentId")
    public Result getTeacherByStudentId(@RequestParam("studentId") String studentId){
        return Result.success(distributionService.getTeacherByStudentId(studentId));
    }
}

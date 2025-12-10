package com.cityu.hk.sard.web.controller;

import com.cityu.hk.sard.service.ThesisService;
import com.cityu.hk.sard.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/thesis")
public class ThesisController {
    private final ThesisService thesisService;
    @Autowired
    public ThesisController(ThesisService thesisService){
        this.thesisService = thesisService;
    }


    @GetMapping("/getThesisByTeacherId")
    public Result getThesisByTeacherId(@RequestParam("account") String teacherId){
        return Result.success(thesisService.getThesisByTeacherId(teacherId));
    }

    @GetMapping("/getThesisByStudentId")
    public Result getThesisByStudentId(@RequestParam("account") String studentId){
        return Result.success(thesisService.getThesisByStudentId(studentId));
    }

    @GetMapping("/getThesisByTeacherIdAndStatus")
    public Result getThesisByTeacherIdAndStatus(@RequestParam("account") String teacherId,@RequestParam("status")String status){
        return Result.success(thesisService.getThesisByTeacherIdAndStatus(teacherId,status));
    }

    @GetMapping("/getThesisByThesisId")
    public Result getThesisByThesisId(@RequestParam("thesis_id") String thesisId){
        return Result.success(thesisService.getThesisByThesisId(thesisId));
    }

    @GetMapping("/getThesisByStatus")
    public Result getThesisByStatus(@RequestParam String status){
        return Result.success(thesisService.getThesisByStatus(status));
    }


}

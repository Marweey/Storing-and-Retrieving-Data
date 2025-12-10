package com.cityu.hk.sard.web.controller;

import com.cityu.hk.sard.service.ThesisDefenseService;
import com.cityu.hk.sard.model.vo.ThesisDefenseVO;
import com.cityu.hk.sard.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/thesisDefense")
public class ThesisDefenseController {

    private final ThesisDefenseService thesisDefenseService;
    @Autowired
    public ThesisDefenseController(ThesisDefenseService thesisDefenseService){
            this.thesisDefenseService = thesisDefenseService;
    }

    @PostMapping("/preliminaryResolution")
    public Result saveInformation(ThesisDefenseVO thesisDefenseVO){
        System.out.println(thesisDefenseVO);
        thesisDefenseService.saveInformation(thesisDefenseVO);
        return Result.success();
    }
    @GetMapping("/getThesisByTeacherId")
    public Result getThesisByTeacherId(@RequestParam("account") String teacherId){
        System.out.println(thesisDefenseService.getDefenseThesisByTeacherId(teacherId));
        return Result.success(thesisDefenseService.getDefenseThesisByTeacherId(teacherId));
    }

    @GetMapping("/getThesisByTeacher1Id")
    public Result getThesisByTeacher1Id(@RequestParam("account") String teacherId){
        System.out.println(thesisDefenseService.getDefenseThesisByTeacher1Id(teacherId));
        return Result.success(thesisDefenseService.getDefenseThesisByTeacher1Id(teacherId));
    }

    @GetMapping("/getAllThesisByTeachersId")
    public Result getAllThesisByTeachersId(@RequestParam("account") String teacherId){
        System.out.println(thesisDefenseService.getAllDefenseThesisByTeachersId(teacherId));
        return Result.success(thesisDefenseService.getAllDefenseThesisByTeachersId(teacherId));
    }

    @GetMapping("/getDefensedThesis")
    public Result getDefensedThesis(@RequestParam("defenseId") String defenseId){
//        System.out.println(thesisDefenseService.getDefenseThesisByTeacher1Id(teacherId));
        return Result.success(thesisDefenseService.getDefensedThesis(defenseId));
    }

    @GetMapping("/getDefenseByDefenseId")
    public Result getDefenseByDefenseId(@RequestParam("defenseId") String defenseId){
        return Result.success(thesisDefenseService.getDefenseByDefenseId(defenseId));
    }

    @GetMapping("/findDefenseByThesisId")
    public Result findDefenseByThesisId(@RequestParam("thesisId") String thesisId){
        System.out.println("111111111111");
        return Result.success(thesisDefenseService.findDefenseByThesisId(thesisId));
    }

    @PostMapping("/submission")
    public Result submitDefense(String defenseId){
        thesisDefenseService.formalSubmission(defenseId);
        System.out.println("getSubmission");
        return Result.success();
    }

    @PostMapping("/deferredDefense")
    public Result saveDeferInformation(ThesisDefenseVO thesisDefenseVO){
        System.out.println(thesisDefenseVO);
        thesisDefenseService.saveDeferredInformation(thesisDefenseVO);
        return Result.success();
    }


}


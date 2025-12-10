package com.cityu.hk.sard.web.controller;

import com.cityu.hk.sard.service.SessionService;
import com.cityu.hk.sard.model.vo.SessionMessageVO;
import com.cityu.hk.sard.model.vo.SessionVO;
import com.cityu.hk.sard.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/session")
public class SessionController {

    private final SessionService sessionService;

    @Autowired
    public SessionController(SessionService sessionService){
        this.sessionService = sessionService;
    }

    @PostMapping("/submitSessionVO")
    public Result submitSessionVO(@RequestBody SessionVO sessionVO){
        return Result.success(sessionService.submitSessionVO(sessionVO));
    }

    @PostMapping("/submitSessionMessageVO")
    public Result submitSessionMessageVO(@RequestBody SessionMessageVO sessionMessageVO){
        return Result.success(sessionService.submitSessionMessageVO(sessionMessageVO));
    }

    @GetMapping("/getSessionByTeacherId")
    public Result getSessionByTeacherId(@RequestParam("teacherId") String teacherId){
        return Result.success(sessionService.getSessionByTeacherId(teacherId));
    }

    @GetMapping("/getSessionByStudentId")
    public Result getSessionByStudentId(@RequestParam("studentId") String studentId){
        return Result.success(sessionService.getSessionByStudentId(studentId));
    }

    @GetMapping("/getSessionMessage")
    public Result getSessionMessage(@RequestParam("sessionId") String sessionId){
        return Result.success(sessionService.getSessionMessage(sessionId));
    }
}

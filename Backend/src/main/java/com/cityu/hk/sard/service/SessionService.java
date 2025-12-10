package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.SessionMessagePO;
import com.cityu.hk.sard.model.po.SessionPO;
import com.cityu.hk.sard.model.vo.SessionMessageVO;
import com.cityu.hk.sard.model.vo.SessionVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SessionService {
    String submitSessionVO(SessionVO sessionVO);
    String submitSessionMessageVO(SessionMessageVO sessionMessageVO);
    List<SessionPO> getSessionByTeacherId(String teacherId);
    List<SessionPO> getSessionByStudentId(String studentId);
    List<SessionMessagePO> getSessionMessage(String sessionId);
}

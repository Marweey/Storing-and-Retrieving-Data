package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.po.SessionMessagePO;
import com.cityu.hk.sard.model.po.SessionPO;
import com.cityu.hk.sard.model.vo.SessionMessageVO;
import com.cityu.hk.sard.model.vo.SessionVO;
import com.cityu.hk.sard.util.InsertedKeyHolder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Mapper
public interface SessionDao {
    void fileUpload(@Param("message_id") String message_id, @Param("type") String type, @Param("url") String url);
    String fileDownload(@Param("id") String id, @Param("type") String type);
    void submitSessionVO(@Param("sessionVO") SessionVO sessionVO, @Param("insertedKeyHolder") InsertedKeyHolder insertedKeyHolder);
    void  submitSessionMessageVO(@Param("sessionMessageVO") SessionMessageVO sessionMessageVO, @Param("insertedKeyHolder") InsertedKeyHolder insertedKeyHolder);
    List<SessionPO> getSessionByTeacherId(String teacherId);
    List<SessionPO> getSessionByStudentId(String studentId);
    List<SessionMessagePO> getSessionMessage(String sessionId);
}

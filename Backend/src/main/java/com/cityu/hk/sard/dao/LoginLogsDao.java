package com.cityu.hk.sard.dao;

import com.cityu.hk.sard.model.vo.LoginLogsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
@Mapper
public interface LoginLogsDao {
    List<LoginLogsVO> getAllLoginLogs();

    void insertLoginLogs(@Param("userAccount") String userAccount,@Param("ipAddress") String ipAddress);
}

package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.vo.LoginLogsVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface LoginLogsService {

    List<LoginLogsVO> getAllLoginLogs();

    void insertLoginLogs(String userAccount,String ipAddress);
}

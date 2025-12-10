package com.cityu.hk.sard.service.Impl;

import com.cityu.hk.sard.service.LoginLogsService;
import com.cityu.hk.sard.dao.LoginLogsDao;
import com.cityu.hk.sard.model.vo.LoginLogsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginLogsServiceImpl implements LoginLogsService {
    private final LoginLogsDao loginLogsDao;

    @Autowired
    public LoginLogsServiceImpl(LoginLogsDao loginLogsDao){
        this.loginLogsDao=loginLogsDao;
    }


    @Override
    public List<LoginLogsVO> getAllLoginLogs(){
        return loginLogsDao.getAllLoginLogs();
    }

    @Override
    public void insertLoginLogs(String userAccount, String ipAddress) {
        loginLogsDao.insertLoginLogs(userAccount,ipAddress);
    }
}

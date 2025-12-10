package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.po.AccountPO;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService extends UserDetailsService {
    String getUsernameByUserId(String userId);

    List<AccountPO> getAllAccount();

    void updateByAccount(AccountPO accountPO);

    String createAccount(AccountPO accountPO);

    void deleteByAccount(String account);
}

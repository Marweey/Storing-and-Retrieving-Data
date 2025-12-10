package com.cityu.hk.sard.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import com.cityu.hk.sard.model.po.AccountPO;

import java.util.List;

@Repository
@Mapper
public interface AccountDao {

    AccountPO findByAccountAndPassword(@Param("account") String account, @Param("password") String password);

    AccountPO findByAccount(String account);

    List<AccountPO> getAllAccount();

    void updateByAccount(AccountPO accountPO);

    void createAccount(AccountPO accountPO);

    List<AccountPO> getUnenteredStudents();
    List<AccountPO> getUnenteredTeachers();

    void deleteByAccount(String account);
}

package com.cityu.hk.sard;

import com.cityu.hk.sard.dao.AccountDao;
import com.cityu.hk.sard.dao.StudentDao;
import com.cityu.hk.sard.dao.TeacherDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SardApplicationTests {

    @Autowired
    private StudentDao studentDao;
    @Autowired
    private AccountDao accountDao;

    @Autowired
    private TeacherDao teacherDao;
    @Test
    void contextLoads() {
        System.out.println(studentDao.findOneById("201250187"));
        System.out.println(accountDao.findByAccountAndPassword("201250187","11111111"));
        System.out.println(teacherDao.findOneById("teacher1"));
    }

}

package com.example.studentmanage;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生管理系统启动类
 *
 * @MapperScan 扫描 Mapper 接口所在包
 */
@SpringBootApplication
@MapperScan("com.example.studentmanage.mapper")
public class StudentManageApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManageApplication.class, args);
        System.out.println("========== 学生管理系统启动成功 ==========");
    }
}
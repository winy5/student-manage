package com.example.studentmanage.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.studentmanage.entity.Student;

/**
 * 学生 Service 接口
 * 继承 IService 获得基础 CRUD 能力
 */
public interface StudentService extends IService<Student> {

    /**
     * 分页查询学生列表（支持姓名模糊搜索）
     *
     * @param pageNum     当前页码（从 1 开始）
     * @param pageSize    每页条数
     * @param studentName 学生姓名（可为空，空则查询全部）
     * @return 分页结果
     */
    Page<Student> selectPageList(Integer pageNum, Integer pageSize, String studentName);
}
package com.example.studentmanage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.studentmanage.entity.Student;
import com.example.studentmanage.mapper.StudentMapper;
import com.example.studentmanage.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 学生 Service 实现类
 * 继承 ServiceImpl 获得基础 CRUD 实现
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Override
    public Page<Student> selectPageList(Integer pageNum, Integer pageSize, String studentName) {
        // 创建分页对象
        Page<Student> page = new Page<>(pageNum, pageSize);

        // LambdaQueryWrapper 构建条件，类型安全、推荐使用
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        // 姓名非空时进行模糊查询
        if (StringUtils.hasText(studentName)) {
            wrapper.like(Student::getStudentName, studentName);
        }
        // 按创建时间倒序
        wrapper.orderByDesc(Student::getCreateTime);

        return this.page(page, wrapper);
    }
}
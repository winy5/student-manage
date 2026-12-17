package com.example.studentmanage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.studentmanage.entity.Student;
import org.apache.ibatis.annotations.Mapper;

/**
 * 学生 Mapper 接口
 * 继承 BaseMapper 即可获得基础 CRUD 方法（selectById、insert、updateById、deleteById 等）
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {
}
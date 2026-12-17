package com.example.studentmanage.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 学生实体类
 * 对应数据库表 student，字段与表列一一对应
 */
@Data
@TableName("student")
public class Student implements Serializable {

    /** 主键ID（数据库自增） */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 学生姓名 */
    @NotBlank(message = "学生姓名不能为空")
    @Size(max = 50, message = "学生姓名不能超过50个字符")
    private String studentName;

    /** 学号 */
    @NotBlank(message = "学号不能为空")
    @Size(max = 30, message = "学号不能超过30个字符")
    private String studentNo;

    /** 年龄 */
    @Min(value = 0, message = "年龄不能小于0")
    @Max(value = 150, message = "年龄不能大于150")
    private Integer age;

    /** 性别 */
    @Size(max = 10, message = "性别不能超过10个字符")
    private String gender;

    /** 专业 */
    @Size(max = 50, message = "专业不能超过50个字符")
    private String major;

    /** 创建时间（插入时自动填充） */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间（插入 + 更新时自动填充） */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
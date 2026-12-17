package com.example.studentmanage.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.studentmanage.common.Result;
import com.example.studentmanage.entity.Student;
import com.example.studentmanage.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 学生管理 Controller
 * 统一返回 Result 对象
 */
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 新增学生
     * POST /api/student/add
     *
     * @param student 学生信息（JSON）
     */
    @PostMapping("/add")
    public Result<String> add(@Valid @RequestBody Student student) {
        boolean saved = studentService.save(student);
        return saved ? Result.success("新增成功") : Result.error("新增失败");
    }

    /**
     * 根据 id 查询单个学生
     * GET /api/student/{id}
     */
    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id) {
        Student student = studentService.getById(id);
        if (student == null) {
            return Result.error(404, "学生不存在");
        }
        return Result.success(student);
    }

    /**
     * 分页查询学生列表（支持可选姓名模糊搜索）
     * GET /api/student/page?pageNum=1&pageSize=10&studentName=张
     */
    @GetMapping("/page")
    public Result<Page<Student>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                      @RequestParam(defaultValue = "10") Integer pageSize,
                                      @RequestParam(required = false) String studentName) {
        Page<Student> page = studentService.selectPageList(pageNum, pageSize, studentName);
        return Result.success(page);
    }

    /**
     * 根据 id 修改学生信息（传入完整实体，按主键更新）
     * PUT /api/student/update
     */
    @PutMapping("/update")
    public Result<String> update(@Valid @RequestBody Student student) {
        boolean updated = studentService.updateById(student);
        return updated ? Result.success("修改成功") : Result.error("修改失败");
    }

    /**
     * 根据 id 删除学生
     * DELETE /api/student/{id}
     */
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean removed = studentService.removeById(id);
        return removed ? Result.success("删除成功") : Result.error("删除失败");
    }
}
package org.example.sass.controller;

import org.example.sass.pojo.Department;
import org.example.sass.pojo.base.ResponseResultVO;
import org.example.sass.service.DepartmentService;
import org.example.sass.vo.DepartmentRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2025/6/10
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Resource
    private DepartmentService departmentService;

    @RequestMapping("/tree")
    public ResponseResultVO<List<DepartmentRespVO>> tree() {
        return ResponseResultVO.okResult(departmentService.tree());
    }

    @RequestMapping("/add")
    public ResponseResultVO<Integer> add(@RequestBody Department department) {
        return ResponseResultVO.okResult(departmentService.add(department));
    }

    @DeleteMapping("/{id}")
    public ResponseResultVO delete(@PathVariable("id") Integer id) {
        departmentService.delete(id);
        return ResponseResultVO.okResult();
    }

    @GetMapping("/{id}")
    public ResponseResultVO<Department> getById(@PathVariable("id") Integer id) {
        return ResponseResultVO.okResult(departmentService.getById(id));
    }
}

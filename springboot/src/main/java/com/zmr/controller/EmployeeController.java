package com.zmr.controller;

import com.github.pagehelper.PageInfo;
import com.zmr.common.Result;
import com.zmr.entity.Employee;
import com.zmr.service.EmployeeService;
import jakarta.annotation.Resource;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Resource
    private EmployeeService employeeService;

    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids){
        employeeService.deleteBatch(ids);
        return Result.success();
    }

    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id){
        employeeService.deleteById(id);
        return Result.success();
    }


    @PutMapping("/update")
    public Result update(@RequestBody Employee employee){
        employeeService.update(employee);
        return Result.success();
    }

    @PostMapping("/add")
    public Result add(@RequestBody Employee employee){
        employeeService.add(employee);
        return Result.success();
    }

    @GetMapping("selectAll")
    public Result selectAll(Employee employee){
        List<Employee> list =  employeeService.selectAll(employee);
        return Result.success(list);
    }

    /**
     * 路径传参
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public Result selectById(@PathVariable Integer id){
        Employee employee =  employeeService.selectById(id);
        System.out.println(employee.getName());
        return Result.success(employee);
    }
    /**
     * 传参
     * @param id
     * @return
     */
    @GetMapping("selectOne")
    public Result selectOne(@RequestParam Integer id,@RequestParam(required = false) String no){
        Employee employee =  employeeService.selectById(id);

        return Result.success(employee);
    }

    /**
     * 对象传参  可以传对象中的几个属性
     * @param employee
     * @return
     */
//    @GetMapping("selectList")
//    public Result selectList(Employee employee){
//        List<Employee> list =  employeeService.selectList();
//        return Result.success(list);
//    }


    /**
     * 分页查询
     */
    @GetMapping("selectPage")
    public Result selectPage(Employee employee,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "5") Integer pageSize){
        PageInfo<Employee> employeePageInfo = employeeService.selectPage(employee,pageNum, pageSize);
        return Result.success(employeePageInfo);
    }
}

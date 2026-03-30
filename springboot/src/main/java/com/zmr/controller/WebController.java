package com.zmr.controller;


import com.zmr.common.Result;
import com.zmr.entity.Employee;
import com.zmr.exception.CustomException;
import com.zmr.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class WebController{

    @Resource
    private EmployeeService employeeService;

    @PostMapping("/login")
    public Result login(@RequestBody Employee employee){
        Employee login = employeeService.login(employee);
        return Result.success(login);
    }

    @PostMapping("/register")
    public Result register(@RequestBody Employee employee){
        employeeService.register(employee);
        return Result.success();
    }



    @GetMapping("/hello")
    public Result hello(){
        return Result.success("hello");
    }

    @GetMapping("/count")
    public Result count(){
        throw new CustomException("400","错误！禁止请求!");
//        return Result.success(10);
    }

    @GetMapping("/mapData")
    public Result mapData(){
        HashMap<String,Object> map = new HashMap<>();
        map.put("name","zhangsan");
        map.put("age","11");
        return Result.success(map);
    }


}

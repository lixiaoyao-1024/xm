package com.zmr.service;

import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.zmr.common.Result;
import com.zmr.entity.Employee;
import com.zmr.exception.CustomException;
import com.zmr.mapper.EmployeeMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class EmployeeService {
    @Resource
    private EmployeeMapper employeeMapper;

    public List<Employee> selectAll(Employee employee) {
        return employeeMapper.selectAll(employee);

    }

    public Employee selectById(Integer id) {
        return employeeMapper.selectById(id);
    }

    public List<Employee> selectList() {
        return employeeMapper.selectList();
    }

    public PageInfo<Employee> selectPage(Employee employee,Integer pageNum,Integer pageSize){
        PageHelper.startPage(pageNum,pageSize);
        List<Employee> list =  employeeMapper.selectAll(employee);
        return PageInfo.of(list);
    }

    public void add(Employee employee) {

        String username = employee.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if (dbEmployee != null){//账号已存在
            throw new CustomException("500","账号已存在");
        }
        if(StrUtil.isBlank(employee.getPassword())){
            employee.setPassword("123");
        }
        if(StrUtil.isBlank(employee.getName())){
            employee.setName(employee.getUsername());
        }
        employee.setRole("EMP");
        employeeMapper.insert(employee);
    }

    public void update(Employee employee) {
        employeeMapper.update(employee);
    }

    public void deleteById(Integer id) {
        employeeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer i:ids) {
            employeeMapper.deleteById(i);
        }
    }

    public Employee login(Employee employee) {
        String username = employee.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if (dbEmployee == null){
            throw new CustomException("500","账号不存在");
        }
        String password = employee.getPassword();
        if (!dbEmployee.getPassword().equals(password)){
            throw new CustomException("500","账号或密码错误");
        }
        return dbEmployee;

    }

    public void register(Employee employee) {
        this.add(employee);
    }
}

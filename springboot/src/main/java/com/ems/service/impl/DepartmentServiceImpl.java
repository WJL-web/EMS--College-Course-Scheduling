package com.ems.service.impl;

import com.ems.entity.Department;
import com.ems.mapper.DepartmentMapper;
import com.ems.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private static final Logger log = LoggerFactory.getLogger(DepartmentServiceImpl.class);

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> list() {
        return departmentMapper.selectList(null);
    }

    @Override
    public List<Department> listByCollegeId(Long collegeId) {
        return departmentMapper.selectByCollegeId(collegeId);
    }
}

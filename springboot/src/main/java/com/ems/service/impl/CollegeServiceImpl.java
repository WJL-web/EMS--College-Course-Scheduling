package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ems.entity.College;
import com.ems.mapper.CollegeMapper;
import com.ems.service.CollegeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollegeServiceImpl implements CollegeService {

    private static final Logger log = LoggerFactory.getLogger(CollegeServiceImpl.class);

    @Autowired
    private CollegeMapper collegeMapper;

    @Override
    public List<College> list() {
        return collegeMapper.selectList(null);
    }

    @Override
    public College getById(Long id) {
        return collegeMapper.selectById(id);
    }
}

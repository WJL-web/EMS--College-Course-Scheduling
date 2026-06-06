package com.ems.service.impl;

import com.ems.entity.Clazz;
import com.ems.mapper.ClazzMapper;
import com.ems.service.ClazzService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    private static final Logger log = LoggerFactory.getLogger(ClazzServiceImpl.class);

    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public List<Clazz> list() {
        return clazzMapper.selectList(null);
    }

    @Override
    public List<Clazz> listByCollegeId(Long collegeId) {
        return clazzMapper.selectByCollegeId(collegeId);
    }
}

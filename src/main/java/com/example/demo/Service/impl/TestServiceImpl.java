package com.example.demo.Service.impl;


import com.example.demo.Mapper.TestMapper;
import com.example.demo.Service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService {
    @Autowired
    TestMapper testMapper;
    @Override
    public void check() {
        System.out.println(testMapper.showUser());
    }
}
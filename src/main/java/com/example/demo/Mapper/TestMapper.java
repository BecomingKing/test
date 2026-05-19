package com.example.demo.Mapper;

import com.example.demo.entity.testOne;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TestMapper {
    List<testOne> showUser();
}

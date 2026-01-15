package com.murat.big2test.service;

import com.murat.big2test.Dtos.getDto.DeptDto;
import com.murat.big2test.entity.Dept;
import com.murat.big2test.repository.DeptRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DeptService {

    private final DeptRepository deptRepository;
    public DeptService(DeptRepository deptRepository) {
        this.deptRepository = deptRepository;
    }

    @Cacheable(value="depts",key="#id")
    public Dept getDeptById(Integer id) {

        log.info("Get dept from DB with id : "+id);
        Optional<Dept> dept = deptRepository.findById(id);
        if (dept.isPresent()) {
            return dept.get();
        }
        else
            return null;
    }

    @Cacheable(value="depts",key="'all'")
    public List<Dept> findAll() {
        return deptRepository.findAll();
    }

    @Cacheable(value="deptdtos",key="'all'")
    public List<DeptDto> getAllDeptDtos(){

        log.info("Get all dept from DB");
        List<Dept> depts = deptRepository.findAll();
        return depts.stream().map(Dept::viewAsDeptDto).toList();
    }
}

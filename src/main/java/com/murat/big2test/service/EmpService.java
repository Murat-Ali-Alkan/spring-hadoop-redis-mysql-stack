package com.murat.big2test.service;

import com.murat.big2test.Dtos.getDto.EmpDto;
import com.murat.big2test.Dtos.addDto.EmpAddDto;
import com.murat.big2test.Dtos.updateDto.EmpUpdateDto;
import com.murat.big2test.entity.Dept;
import com.murat.big2test.entity.Emp;
import com.murat.big2test.repository.DeptRepository;
import com.murat.big2test.repository.EmpRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class EmpService {


    // private final HdfsService hdfsService;
//
//    private final RedisTemplate<String, Object> redisTemplate;
//    private final ObjectMapper objectMapper;

    private final EmpRepository empRepository;
    private final DeptRepository deptRepository;
    private final HadoopService hadoopService;

    public EmpService(EmpRepository empRepository, DeptRepository deptRepository, HadoopService hadoopService) {
        this.empRepository = empRepository;
       // this.hdfsService = hdfsService;
        this.deptRepository = deptRepository;
        this.hadoopService = hadoopService;
    }

    @Transactional
    @Cacheable(value="emps",key="#id")
    public Emp getEmp(Integer id) {

        log.info("Get emp from DB with id : "+id);
        Optional<Emp> emp = empRepository.findById(id);
        if (emp.isPresent()) {
            return emp.get();
        }
        else
            return null;
    }

    @Transactional
    @Cacheable(value="empDtos",key="#id")
    public EmpDto getEmpDto(Integer id) {

        log.info("Get emp from DB with id : "+id);

        Optional<Emp> emp = empRepository.findById(id);
        if (emp.isPresent()) {
            EmpDto empDto = emp.get().viewAsEmpDto();
            return empDto;
        }
        else
            return null;
    }

    @Transactional
    @Cacheable(value="empDtos",key="'all'")
    public List<EmpDto> getAllEmpDtos(){
        log.info("Get all emps from DB");
        List<Emp> emps = empRepository.findAll();
        return emps.stream().map(Emp::viewAsEmpDto).toList();
    }


    @Transactional
    @Caching(
            put = {
                    @CachePut(value = "emps", key = "#empUpdateDto.empno")
            },
            evict  = {
                @CacheEvict(value="empDtos", key = "'all'")
            }
    )
    public Emp updateEmp(EmpUpdateDto empUpdateDto, Emp manager, Dept dept) {

        Emp emp = empUpdateDto.getManagerNo() == null ?
                empUpdateDto.toEmp(null, dept) :
                empUpdateDto.toEmp(manager, dept);

        Emp updatedEmp = empRepository.saveAndFlush(emp); 

        log.info("MySQL IMAGEPATH updated for emp: " + updatedEmp.getEmpno() + " with path: " + updatedEmp.getImagePath());

        return updatedEmp; 
    }


    @Transactional
    @Caching(
            put = {
                    @CachePut(value = "emps", key = "#empNo")
            },
            evict  = {
                    @CacheEvict(value="empDtos", key = "'all'")
            }
    )
    public Emp updateEmpImagePath(Integer empNo, String newPath) {
        Emp emp = empRepository.findById(empNo).orElseThrow();

        String oldPath = emp.getImagePath();
        if (oldPath != null && !oldPath.isBlank()) {
            try {
                hadoopService.deleteFile("/user/pc_unix/scott/images/" + oldPath);
            } catch (IOException e) {
                log.error("Couldn't delete the old file : " + oldPath, e);
            }
        }

        emp.setImagePath(newPath);
        Emp updatedEmp = empRepository.saveAndFlush(emp);
        return updatedEmp; // cache'i günceller
    }




    @Transactional
    @Caching(
            put = {
                    @CachePut(value = "emps", key = "#empAddDto.empno")
            },
            evict  = {
                    @CacheEvict(value="empDtos", key = "'all'")
            }
    )
    public Emp addEmp(EmpAddDto empAddDto, Emp manager, Dept dept) {

        Emp emp = new Emp();
        empAddDto.setHiredate(LocalDate.now());


        if(empAddDto.getManagerNo() == null) {

            emp = empAddDto.toEmp(null,dept);
        }
        else{
            emp = empAddDto.toEmp(manager,dept);

        }
        return empRepository.saveAndFlush(emp);


    }

    @Transactional
    @Caching(
            evict = {
                    @CacheEvict(value = "emps", key = "#empNo"),
                    @CacheEvict(value = "empDtos", key = "#empNo"),
                    @CacheEvict(value="empDtos", key="'all'")
            }
    )
    public void deleteEmp(Integer empNo) {

        empRepository.deleteById(empNo);
    }


}

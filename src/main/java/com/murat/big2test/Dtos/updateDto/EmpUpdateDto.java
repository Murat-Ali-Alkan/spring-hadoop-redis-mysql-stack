package com.murat.big2test.Dtos.updateDto;

import com.murat.big2test.entity.Dept;
import com.murat.big2test.entity.Emp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpUpdateDto {

    private Integer empno;
    private String ename;
    private String job;
    private LocalDate hiredate;
    private BigDecimal sal;
    private BigDecimal comm;
    private String imagePath;
    private Integer managerNo;
    private Integer deptNo;

    public EmpUpdateDto(Integer empno, String ename, String job, LocalDate hiredate, BigDecimal sal, BigDecimal comm, String imagePath) {
        this.empno = empno;
        this.ename = ename;
        this.job = job;
        this.hiredate = hiredate;
        this.sal = sal;
        this.comm = comm;
        this.imagePath = imagePath;
    }

    public Emp toEmp(Emp manager, Dept dept){
        return new Emp(empno,ename,job,hiredate,sal,comm,imagePath,manager,dept);
    }
}

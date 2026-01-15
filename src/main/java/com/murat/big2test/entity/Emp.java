package com.murat.big2test.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.murat.big2test.Dtos.getDto.EmpDto;
import com.murat.big2test.Dtos.updateDto.EmpUpdateDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "emp")
@AllArgsConstructor
@NoArgsConstructor
public class Emp implements Serializable {
    @Id
    @Column(name = "EMPNO")
    private Integer empno;

    @Column(name = "ENAME")
    private String ename;

    @Column(name = "JOB")
    private String job;

//    @Column(name = "MGR")
//    private Integer mgr;

    @Column(name = "HIREDATE")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hiredate;


    @Column(name = "SAL")
    private BigDecimal sal;

    @Column(name = "COMM")
    private BigDecimal comm;

//    @Column(name = "DEPTNO")
//    private Integer deptno;

    @Column(name="IMAGEPATH")
    private String imagePath;


    @ManyToOne
    @JoinColumn(name = "MGR")
    private Emp manager;

    @ManyToOne
    @JoinColumn(name = "DEPTNO")
    private Dept dept;



    public EmpDto viewAsEmpDto() {
        EmpDto empDto =  new EmpDto(empno,ename,job,hiredate,sal,comm,imagePath);

        empDto.setManagerName(this.manager != null ? this.manager.getEname() : null);


        empDto.setDeptName(this.dept != null ? this.dept.getDname() : null);
        return empDto;
    }

    public EmpUpdateDto viewAsEmpUpdateDto() {
        EmpUpdateDto empUpdateDto = new EmpUpdateDto(empno,ename,job,hiredate,sal,comm,imagePath);

        empUpdateDto.setManagerNo(this.manager != null ? this.manager.getEmpno() : null);


        empUpdateDto.setDeptNo(this.dept != null ? this.dept.getDeptno() : null);

        return empUpdateDto;
    }

}

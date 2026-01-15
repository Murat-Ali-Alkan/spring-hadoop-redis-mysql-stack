package com.murat.big2test.Dtos.getDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpDto implements Serializable {
    private Integer empno;

    private String ename;

    private String job;

    private LocalDate hiredate;

    private BigDecimal sal;

    private BigDecimal comm;

    public EmpDto(Integer empno, String ename, String job, LocalDate hiredate, BigDecimal sal, BigDecimal comm, String imagePath) {
        this.empno = empno;
        this.ename = ename;
        this.job = job;
        this.hiredate = hiredate;
        this.sal = sal;
        this.comm = comm;
        this.imagePath = imagePath;
    }



    private String imagePath;

    private String managerName;

    private String deptName;
}

package com.murat.big2test.entity;
import com.murat.big2test.Dtos.getDto.DeptDto;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "dept")
@Data
public class Dept implements Serializable {

    @Id
    @Column(name = "deptno")
    private Integer deptno;

    @Column(name = "dname")
    private String dname;

    @Column(name = "loc")
    private String loc;

    // OneToMany — bir departmanın birden fazla çalışanı olabilir
    @OneToMany(mappedBy = "dept", cascade = CascadeType.ALL)
    private List<Emp> employees;

    public DeptDto viewAsDeptDto(){
        return new DeptDto(deptno,dname);
    }
}

package com.murat.big2test.Dtos.getDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeptDto implements Serializable {


    private Integer deptno;


    private String dname;
}

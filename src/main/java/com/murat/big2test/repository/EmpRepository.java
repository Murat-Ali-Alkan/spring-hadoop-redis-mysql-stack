package com.murat.big2test.repository;

import com.murat.big2test.entity.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpRepository extends JpaRepository<Emp, Integer> {

    List<Emp> findByDept_Deptno(Integer deptno);

//    @Query("SELECT e FROM Emp AS e LEFT JOIN FETCH e.manager LEFT JOIN FETCH e.dept")
//    List<Emp> findAllWithManagerAndDept();
}

package com.murat.big2test.controller;

import com.murat.big2test.Dtos.getDto.EmpDto;
import com.murat.big2test.Dtos.addDto.EmpAddDto;
import com.murat.big2test.Dtos.updateDto.EmpUpdateDto;
import com.murat.big2test.entity.Dept;
import com.murat.big2test.entity.Emp;
import com.murat.big2test.service.DeptService;
import com.murat.big2test.service.EmpService;
import com.murat.big2test.service.HadoopService;
import lombok.extern.slf4j.Slf4j;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IOUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Controller
@RequestMapping("/emp")
@Slf4j
public class EmpController {


    private final EmpService empService;

    private final HadoopService hadoopService;

    private final DeptService deptService;


    public EmpController(EmpService empService, HadoopService hadoopService, DeptService deptService) {
        this.empService = empService;
        this.hadoopService = hadoopService;
        this.deptService = deptService;
    }

    @GetMapping("/all")
    public String index(Model model) {
        List<EmpDto> emps = empService.getAllEmpDtos();

        emps.forEach(emp -> {
            if (emp.getImagePath() != null) {
                emp.setImagePath(
                        hadoopService.getImagePath(emp.getImagePath())
                );
               log.info("Emp image path with the id "+emp.getEmpno()+   " : "+ emp.getImagePath());
            }
        });
        model.addAttribute("emps", emps);
        log.info("-------");
        return "emps";
    }

    @GetMapping("/{empNo}")
    public String getEmp(@PathVariable Integer empNo, Model model) {

        EmpDto wantedEmp = null;


        Emp emp = empService.getEmp(empNo);

        if(emp != null) {
            wantedEmp = emp.viewAsEmpDto();
            wantedEmp.setImagePath(hadoopService.getImagePath(wantedEmp.getImagePath()));
            model.addAttribute("emp", wantedEmp);

            log.info("wanted emp image path : " + wantedEmp.getImagePath());
            log.info("-------");
        }

        return "emp/_details";
    }

    @GetMapping("/update/{empNo}")
    public String updateEmp(@PathVariable Integer empNo, Model model) {

        Emp empEntity = empService.getEmp(empNo);
        if (empEntity == null) {
            throw new RuntimeException("Emp not found with empNo: " + empNo);
        }

        EmpUpdateDto emp = empEntity.viewAsEmpUpdateDto();

        if (emp.getImagePath() != null && !emp.getImagePath().equalsIgnoreCase("null") && !emp.getImagePath().isBlank()) {
            emp.setImagePath(hadoopService.getImagePath(emp.getImagePath()));
        } else {
            emp.setImagePath(null); 
        }

        model.addAttribute("emp", emp);
        model.addAttribute("managers", empService.getAllEmpDtos());
        model.addAttribute("depts", deptService.getAllDeptDtos());

        return "emp/_update";
    }


    @PostMapping("/update")
    public String updateEmp(@ModelAttribute("emp") EmpUpdateDto empUpdateDto, @RequestParam("img") MultipartFile file) {

        try {
            Emp emp = empService.getEmp(empUpdateDto.getEmpno());
            empUpdateDto.setImagePath(emp.getImagePath());

            if (file != null && !file.isEmpty()) {
                String dfsPath = hadoopService.uploadImage(empUpdateDto.getEmpno(), file);

                empService.updateEmpImagePath(empUpdateDto.getEmpno(), dfsPath);
            }


            Dept dept = deptService.getDeptById(empUpdateDto.getDeptNo());
            Emp manager = null;
            if (empUpdateDto.getManagerNo() != null) {
                manager = empService.getEmp(empUpdateDto.getManagerNo());
            }
            emp = empService.getEmp(empUpdateDto.getEmpno());
            empUpdateDto.setImagePath(emp.getImagePath());
            empService.updateEmp(empUpdateDto, manager, dept);

        } catch (IOException e) {
            log.error("Error during image upload/delete: " + e.getMessage());
            e.printStackTrace();
        }

        return "redirect:/emp/all";
    }
    @GetMapping("/add")
    public String addEmp(Model model) {
        model.addAttribute("emp", new EmpAddDto());

        model.addAttribute("managers", empService.getAllEmpDtos());


        model.addAttribute("depts", deptService.getAllDeptDtos());
        return "emp/_add";
    }

    @PostMapping("/add")
    public String addEmp(@ModelAttribute("emp") EmpAddDto empAddDto, @RequestParam("img") MultipartFile file) throws IOException {

        try{
            if (file != null && !file.isEmpty()) {
                String imagePath = hadoopService.uploadImage(empAddDto.getEmpno(), file);

                if (imagePath == null || imagePath.isEmpty() || imagePath.equals(empAddDto.getEmpno() + "/")) {
                    empAddDto.setImagePath(null);
                } else {
                    empAddDto.setImagePath(imagePath);
                }
            }
            else{
                empAddDto.setImagePath(null);
            }
            Dept dept = deptService.getDeptById(empAddDto.getDeptNo());
            if(empAddDto.getManagerNo() != null) {
                Emp manager = empService.getEmp(empAddDto.getManagerNo());

                empService.addEmp(empAddDto,manager,dept);
            }
            else{
                empService.addEmp(empAddDto,null,dept);
            }


        }catch(IOException e){
            log.error(e.getMessage());
        }

        return "redirect:/emp/all";
    }



//    @GetMapping("/{empName}/{empNo}/upload")
//    public String showUploadForm(@PathVariable String empName,
//                                 @PathVariable Integer empNo,
//                                 Model model) {
//        model.addAttribute("empName", empName);
//        model.addAttribute("empNo", empNo);
//        return "emp/_upload";
//    }
//
//    @PostMapping("/{empName}/{empNo}/upload")
//    public String uploadPhoto(@PathVariable String empName, @PathVariable Integer empNo, @RequestParam("file") MultipartFile file) throws IOException {
//
//        try{
//            String imagePath = hadoopService.uploadImage(empNo, file);
//            empService.updateEmpImagePath(empNo,imagePath);
//
//
//        }catch(IOException e){
//            System.out.println(e.getMessage());
//        }
//        return "redirect:/emp/all";
//    }

    @GetMapping("/delete/{empNo}")
    public String showDeleteEmp(@PathVariable Integer empNo, Model model) {

        Emp emp = empService.getEmp(empNo);
        if (emp == null) {
            throw new RuntimeException("Emp not found with empNo: " + empNo);
        }

        EmpDto empDto = emp.viewAsEmpDto();
        if (empDto.getImagePath() != null) {
            empDto.setImagePath(hadoopService.getImagePath(empDto.getImagePath()));
        }

        model.addAttribute("emp", empDto);
        return "emp/_delete";
    }

    @PostMapping("/delete/{empNo}")
    public String deleteEmp(@PathVariable Integer empNo) {

        Emp emp = empService.getEmp(empNo);
        if (emp == null) {
            throw new RuntimeException("Emp not found with empNo: " + empNo);
        }

        if (emp.getImagePath() != null && !emp.getImagePath().isBlank()) {
            String hdfsPath = "/user/pc_unix/scott/images/" + emp.getImagePath();
            try {
                hadoopService.deleteFile(hdfsPath);
            } catch (IOException e) {
                System.err.println("Couldn't delete the image file: " + hdfsPath);
                e.printStackTrace();
            }
        }

        empService.deleteEmp(empNo);

        return "redirect:/emp/all";
    }


}

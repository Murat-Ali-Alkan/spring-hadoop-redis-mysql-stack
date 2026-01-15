package com.murat.big2test.service;

import com.murat.big2test.Dtos.addDto.EmpAddDto;
import com.murat.big2test.config.HdfsConfig;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IOUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class HadoopService {

    private final HdfsConfig hdfsConfig;

    private static final String HADOOP_IP = "hadoop-namenode";         
    private static final String WEBHDFS_PORT = "9870";
    private static final Path folder = new Path("/user/pc_unix/scott/images");


    private final FileSystem fileSystem;

    public HadoopService(HdfsConfig hdfsConfig, FileSystem fileSystem) {
        this.hdfsConfig = hdfsConfig;
        this.fileSystem = fileSystem;
    }

    public String getImagePath(String empImagePath) {
        if(empImagePath==null || empImagePath.isEmpty()|| empImagePath.equalsIgnoreCase("null")){
            return null;
        }

        return "http://localhost:" + WEBHDFS_PORT + "/webhdfs/v1/user/pc_unix/scott/images/" + empImagePath + "?op=OPEN&user.name=root";
    }

    public String uploadImage(Integer empNo, MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        String imagePath = empNo + "/" + fileName;
        Path path= new Path("/user/pc_unix/scott/images/"+imagePath);

        if(!fileSystem.exists(folder)){
            fileSystem.mkdirs(folder);
        }
        
        FSDataOutputStream out = fileSystem.create(path,true);
        InputStream in = file.getInputStream();
        IOUtils.copyBytes(in, out,hdfsConfig.config);
        return imagePath;
    }

    public void deleteFile(String hdfsPath) throws IOException {
        Path path = new Path(hdfsPath);
        if (fileSystem.exists(path)) {
            fileSystem.delete(path, false);
            System.out.println("Deleted old file : " + hdfsPath);
        }
    }
}

package com.murat.big2test.config;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.springframework.context.annotation.Bean;

import java.net.URI;

@org.springframework.context.annotation.Configuration
public class HdfsConfig {

    public Configuration config;

    @Bean
    public FileSystem fileSystem() throws Exception {
        config = new Configuration();
        String hdfsUri = "hdfs://hadoop-namenode:9000"; 

        config.set("fs.defaultFS", hdfsUri);
        // KRİTİK AYARLAR:
        config.set("dfs.client.use.datanode.hostname", "false");
        config.set("dfs.datanode.use.datanode.hostname", "true");

        config.set("fs.hdfs.impl", org.apache.hadoop.hdfs.DistributedFileSystem.class.getName());
        config.set("fs.file.impl", org.apache.hadoop.fs.LocalFileSystem.class.getName());

        return FileSystem.get(new URI(hdfsUri), config, "root");
    }



}
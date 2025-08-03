package org.itheima.simtest.Controller;

import lombok.extern.slf4j.Slf4j;
import org.itheima.simtest.Pojo.AliOSSProperties;
import org.itheima.simtest.Pojo.Result;
import org.itheima.simtest.utils.AliyunOSSUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliOSSProperties aliOSSProperties;

    @PostMapping("/upload")
    public Result upload(MultipartFile  file)throws  Exception{
        log.info("文件上传开始");
        String originalFilename = file.getOriginalFilename();
        log.info("文件上传，原始文件名：{}",originalFilename);

        String extName = originalFilename.substring(originalFilename.lastIndexOf("."));

        String upload = AliyunOSSUtils.upload(aliOSSProperties.getEndpoint(), aliOSSProperties.getBucketName(), file.getBytes(), extName);
        // 返回上传结果
        return Result.success(upload);
    }
}

package com.zmr.controller;

import cn.hutool.core.io.FileUtil;
import com.zmr.common.Result;
import com.zmr.exception.CustomException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 文件相关接口
 */
@RestController
@RequestMapping("files")
public class FileController {
    //获取到当前项目的根路径 System.getProperty("user.dir")
    private static final String filePath = System.getProperty("user.dir") + "/files/";

    @PostMapping("/upload")
    public Result upload(MultipartFile file){ //文件流形式接受前端发送过来的文件
        String originalFilename = file.getOriginalFilename();
        if (FileUtil.isDirectory(filePath)){//如果目录不存在，需要先创建目录
            FileUtil.mkdir(filePath);
        }
        //提供文件存储的完整路径
        // 为防止重名，给文件名加一个唯一标识 时间戳
        String fileName = System.currentTimeMillis() + "_" + originalFilename;
        String realPath = filePath + fileName;  //完整文件路径
        try {
//            file.getInputStream().transferTo(realPath);
            FileUtil.writeBytes(file.getBytes(),realPath);
        } catch (IOException e) {
            throw new CustomException("500","文件上传失败");
        }
        //返回一个网络链接 http://localhost:9090/files/xxx.png
        String url = "http:localhost:9090/files/download/"+fileName;
        return Result.success(url);
    }

    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response){
        try {
            response.addHeader("Content-Disposition","attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            response.setContentType("application/octet-stream");
            OutputStream os = response.getOutputStream();
            String realPath = filePath + fileName;  //完整文件路径
            //获取到文件的字节数组
            byte[] bytes = FileUtil.readBytes(realPath);
            os.write(bytes);
            os.flush();
            os.close();
        } catch (IOException e) {
            throw new CustomException("500","文件下载失败");
        }
    }

}

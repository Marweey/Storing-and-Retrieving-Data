package com.cityu.hk.sard.web.controller;

import com.cityu.hk.sard.service.FileTransferService;
import com.cityu.hk.sard.model.vo.FileTransferVO;
import com.cityu.hk.sard.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(path = "/filetransfer")
public class FileTransferController {
    private final FileTransferService fileTransferService;
    @Autowired
    public FileTransferController(FileTransferService fileTransferService){
        this.fileTransferService = fileTransferService;
    }

    @PostMapping("/upload")
    public Result fileUpload(@RequestPart("file") MultipartFile file, @RequestParam("id") String id, @RequestParam("type") String type){
        FileTransferVO fileTransferVO = new FileTransferVO(id, type);
        fileTransferService.fileUpload(file, fileTransferVO);
        return Result.success();
    }

    @GetMapping("/download")
    public Result fileDownload(@RequestParam("id") String id, @RequestParam("type") String type){
        String obsUrl = fileTransferService.fileDownload(id, type);
        return Result.success(obsUrl);
    }
}

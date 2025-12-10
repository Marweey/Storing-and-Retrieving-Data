package com.cityu.hk.sard.service;

import com.cityu.hk.sard.model.vo.FileTransferVO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public interface FileTransferService {
    void fileUpload(MultipartFile file, FileTransferVO fileTransferVO);

    String fileDownload(String id, String type);

    String uploadForEvaluation(String thesisId, String newFilename, String folderPath);
}

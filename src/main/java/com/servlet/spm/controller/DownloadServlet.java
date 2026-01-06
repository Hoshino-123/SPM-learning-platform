package com.servlet.spm.controller;

import com.servlet.spm.dao.MaterialDao;
import com.servlet.spm.dao.SubmissionDao;
import com.servlet.spm.dao.HomeworkDao;
import com.servlet.spm.model.Homework;
import com.servlet.spm.model.Material;
import com.servlet.spm.model.HomeworkSubmission;
import com.servlet.spm.util.FileUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {
    private MaterialDao materialDao = new MaterialDao();
    private SubmissionDao submissionDao = new SubmissionDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String type = req.getParameter("type");
        int id = Integer.parseInt(req.getParameter("id"));

        String action = req.getParameter("action");
        if (action == null) {
            action = "download";
        }

        try {
            String uploadPath = FileUtil.getUploadPath();
            String filePath = null;
            String fileName = null;
            String fileExtension = null;

            if ("material".equals(type)) {
                Material material = materialDao.findById(id);
                if (material != null) {
                    filePath = material.getFilePath();
                    fileName = material.getTitle();
                }
            } else if ("submission". equals(type)) {
                HomeworkSubmission submission = submissionDao.findById(id);
                if (submission != null) {
                    filePath = submission.getFilePath();
                    fileName = "作业_" + submission.getStudentName();
                }
            }

            else if ("homework".equals(type)) {
                HomeworkDao homeworkDao = new HomeworkDao();
                Homework homework = homeworkDao.findById(id);
                if (homework != null) {
                    filePath = homework.getFilePath();
                    fileName = "作业_" + homework.getTitle();
                }
            }

            if (filePath != null) {
                String fileNameOnly = filePath.substring(filePath.lastIndexOf("/") + 1);
                File file = new File(uploadPath, fileNameOnly);
                fileExtension = filePath.substring(filePath.lastIndexOf(".")).toLowerCase();

                if (file.exists()) {
                    if ("play".equals(action) && isVideoFile(fileExtension)) {
                        playVideo(req, resp, file, fileExtension);
                    } else {
                        downloadFile(req, resp, file, fileName, fileExtension);
                    }
                    return;
                }
            }

            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "文件不存在");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "操作失败");
        }
    }

    private void playVideo(HttpServletRequest req, HttpServletResponse resp, File file, String fileExtension) throws IOException {
        String mimeType = getMimeType(fileExtension);
        resp.setContentType(mimeType);
        resp.setHeader("Accept-Ranges", "bytes");
        resp.setContentLength((int) file.length());

        System.out.println("✅ 在线播放视频：" + file.getAbsolutePath() + "，MIME类型：" + mimeType);

        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = resp.getOutputStream()) {
            byte[] buffer = new byte[4096];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }


    private void downloadFile(HttpServletRequest req, HttpServletResponse resp, File file, String fileName, String fileExtension) throws IOException {
        resp.setContentType("application/octet-stream");
        resp.setHeader("Content-Disposition",
                "attachment; filename=" + URLEncoder.encode(fileName + fileExtension, "UTF-8"));
        resp.setContentLength((int) file.length());

        System.out.println("✅ 下载文件：" + file.getAbsolutePath());

        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = resp.getOutputStream()) {
            byte[] buffer = new byte[4096];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }


    private boolean isVideoFile(String extension) {
        return extension.matches("\\.(mp4|avi|mov|mkv|flv|wmv|webm|ogv)$");
    }

    private String getMimeType(String extension) {
        switch (extension. toLowerCase()) {
            case ".mp4":
                return "video/mp4";
            case ".avi":
                return "video/x-msvideo";
            case ".mov":
                return "video/quicktime";
            case ".mkv":
                return "video/x-matroska";
            case ".flv":
                return "video/x-flv";
            case ".wmv":
                return "video/x-ms-wmv";
            case ".webm":
                return "video/webm";
            case ".ogv":
                return "video/ogg";
            default:
                return "video/mp4";
        }
    }
}

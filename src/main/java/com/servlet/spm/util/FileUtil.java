package com.servlet.spm.util;

import java.io.File;
import java.util.UUID;

public class FileUtil {

    public static String getUploadPath() {

        String projectRoot = System.getProperty("user. dir");
        String uploadDir = projectRoot + File.separator + "upload";

        File dir = new File(uploadDir);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            System.out.println((created ?  "✅" : "⚠️") + " 上传目录创建：" + dir.getAbsolutePath());
        } else {
            System. out.println("✅ 上传目录已存在：" + dir.getAbsolutePath());
        }
        return dir.getAbsolutePath();
    }


    public static String generateFileName(String originalFileName) {
        if (originalFileName == null || originalFileName.trim().isEmpty()) {
            return UUID.randomUUID().toString();
        }
        int lastDot = originalFileName.lastIndexOf(".");
        if (lastDot <= 0) {
            return UUID.randomUUID() + "_" + originalFileName;
        }
        String extension = originalFileName. substring(lastDot);
        return UUID.randomUUID().toString() + extension;
    }


    public static String getRelativePath(String fileName) {
        return "upload/" + fileName;
    }
}
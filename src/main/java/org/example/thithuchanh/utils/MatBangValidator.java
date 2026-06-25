package org.example.thithuchanh.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.example.thithuchanh.entity.MatBang;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

public class MatBangValidator {


    public static Map<String, String> validateCreateRequest(HttpServletRequest request, MatBang mb) {
        Map<String, String> errors = new HashMap<>();

        String ma = request.getParameter("maMatBang");
        String trangThai = request.getParameter("trangThai");
        String loai = request.getParameter("loaiMatBang");

        mb.setMaMatBang(ma != null ? ma.trim() : "");
        mb.setTrangThai(trangThai);
        mb.setLoaiMatBang(loai);

        if (ma == null || ma.trim().isEmpty()) {
            errors.put("maMatBangError", "Mã mặt bằng không được để trống.");
        }
        String dienTichStr = request.getParameter("dienTich");
        if (dienTichStr == null || dienTichStr.trim().isEmpty()) {
            errors.put("dienTichError", "Không được để trống diện tích.");
        } else {
            try {
                mb.setDienTich(Double.parseDouble(dienTichStr));
            } catch (NumberFormatException e) {
                errors.put("dienTichError", "Diện tích phải là số hợp lệ.");
            }
        }
        String tangStr = request.getParameter("tang");
        if (tangStr == null || tangStr.trim().isEmpty()) {
            errors.put("tangError", "Không được để trống tầng.");
        } else {
            try {
                mb.setTang(Integer.parseInt(tangStr));
            } catch (NumberFormatException e) {
                errors.put("tangError", "Tầng phải là số nguyên.");
            }
        }
        String giaStr = request.getParameter("giaTien");
        if (giaStr == null || giaStr.trim().isEmpty()) {
            errors.put("giaError", "Không được để trống giá tiền.");
        } else {
            try {
                mb.setGiaTien(Double.parseDouble(giaStr));
            } catch (NumberFormatException e) {
                errors.put("giaError", "Giá tiền phải là số hợp lệ.");
            }
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");
        String ngayBDStr = request.getParameter("ngayBatDau");
        if (ngayBDStr == null || ngayBDStr.trim().isEmpty()) {
            errors.put("ngayBatDauError", "Không được để trống ngày bắt đầu.");
        } else {
            try {
                mb.setNgayBatDau(LocalDate.parse(ngayBDStr.trim(), formatter));
            } catch (DateTimeParseException e) {
                errors.put("ngayBatDauError", "Ngày bắt đầu không đúng định dạng dd/mm/yyyy.");
            }
        }

        String ngayKTStr = request.getParameter("ngayKetThuc");
        if (ngayKTStr == null || ngayKTStr.trim().isEmpty()) {
            errors.put("ngayKetThucError", "Không được để trống ngày kết thúc.");
        } else {
            try {
                mb.setNgayKetThuc(LocalDate.parse(ngayKTStr.trim(), formatter));
            } catch (DateTimeParseException e) {
                errors.put("ngayKetThucError", "Ngày kết thúc không đúng định dạng dd/mm/yyyy.");
            }
        }

        return errors;
    }
}

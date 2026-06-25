package org.example.thithuchanh.service;

import org.example.thithuchanh.DAO.MatBangDAO;
import org.example.thithuchanh.entity.MatBang;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatBangService {
    private MatBangDAO dao = new MatBangDAO();

    public List<MatBang> getList(String loai, String tangStr, String giaStr) {
        return dao.searchMatBang(loai, tangStr, giaStr);
    }

    public boolean delete(String id) {
        return dao.delete(id);
    }

    public Map<String, String> save(MatBang mb) {
        Map<String, String> errors = new HashMap<>();
        if (mb.getMaMatBang() == null || !mb.getMaMatBang().matches("^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$")) {
            errors.put("maMatBangError", "Mã mặt bằng không đúng định dạng XXX-XX-XX.");
        } else {
            if (dao.findById(mb.getMaMatBang()) != null) {
                errors.put("maMatBangError", "Mã mặt bằng vừa thêm đã tồn tại trong hệ thống.");
            }
        }
        if (mb.getDienTich() <= 20) {
            errors.put("dienTichError", "Diện tích phải lớn hơn 20 m².");
        }

        if (mb.getTang() < 1 || mb.getTang() > 15) {
            errors.put("tangError", "Số tầng phải nằm trong khoảng từ 1 đến 15.");
        }

        if (mb.getGiaTien() <= 1000000) {
            errors.put("giaError", "Giá tiền phải lớn hơn 1.000.000 VNĐ.");
        }

        if (mb.getNgayBatDau() != null && mb.getNgayKetThuc() != null) {
            if (mb.getNgayBatDau().plusMonths(6).isAfter(mb.getNgayKetThuc())) {
                errors.put("ngayKetThucError", "Ngày kết thúc phải sau ngày bắt đầu ít nhất là 6 tháng.");
            }
        }

        if (errors.isEmpty()) {
            try {
                boolean success = dao.insert(mb);
                if (!success) {
                    errors.put("globalError", "Lỗi hệ thống! Không thể lưu dữ liệu vào cơ sở dữ liệu.");
                }
            } catch (RuntimeException e) {
                errors.put("globalError", "Lỗi kết nối CSDL: " + e.getMessage());
            }
        }
        return errors;
    }
}
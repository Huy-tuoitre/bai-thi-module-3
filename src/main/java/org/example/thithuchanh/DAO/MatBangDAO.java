package org.example.thithuchanh.DAO;

import org.example.thithuchanh.entity.MatBang;
import org.example.thithuchanh.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatBangDAO {

    public List<MatBang> searchMatBang(String loai, String tangStr, String giaStr) {
        List<MatBang> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM mat_bang WHERE 1=1 ");

        if (loai != null && !loai.trim().isEmpty()) {
            sql.append(" AND loai_mat_bang = ? ");
        }
        if (tangStr != null && !tangStr.trim().isEmpty()) {
            sql.append(" AND tang = ? ");
        }
        if (giaStr != null && !giaStr.trim().isEmpty()) {
            sql.append(" AND gia_tien >= ? ");
        }
        sql.append(" ORDER BY dien_tich ASC ");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int index = 1;
            if (loai != null && !loai.trim().isEmpty()) {
                ps.setString(index++, loai);
            }
            if (tangStr != null && !tangStr.trim().isEmpty()) {
                ps.setInt(index++, Integer.parseInt(tangStr));
            }
            if (giaStr != null && !giaStr.trim().isEmpty()) {
                ps.setDouble(index++, Double.parseDouble(giaStr));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                MatBang mb = new MatBang(
                        rs.getString("ma_mat_bang"),
                        rs.getString("trang_thai"),
                        rs.getDouble("dien_tich"),
                        rs.getInt("tang"),
                        rs.getString("loai_mat_bang"),
                        rs.getDouble("gia_tien"),
                        rs.getDate("ngay_bat_dau").toLocalDate(),
                        rs.getDate("ngay_ket_thuc").toLocalDate()
                );
                list.add(mb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public MatBang findById(String id) {
        String sql = "SELECT * FROM mat_bang WHERE ma_mat_bang = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new MatBang(
                        rs.getString("ma_mat_bang"),
                        rs.getString("trang_thai"),
                        rs.getDouble("dien_tich"),
                        rs.getInt("tang"),
                        rs.getString("loai_mat_bang"),
                        rs.getDouble("gia_tien"),
                        rs.getDate("ngay_bat_dau").toLocalDate(),
                        rs.getDate("ngay_ket_thuc").toLocalDate()
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(MatBang mb) {
        String sql = "INSERT INTO mat_bang(ma_mat_bang, trang_thai, dien_tich, tang, loai_mat_bang, gia_tien, ngay_bat_dau, ngay_ket_thuc) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mb.getMaMatBang());
            ps.setString(2, mb.getTrangThai());
            ps.setDouble(3, mb.getDienTich());
            ps.setInt(4, mb.getTang());
            ps.setString(5, mb.getLoaiMatBang());
            ps.setDouble(6, mb.getGiaTien());
            ps.setDate(7, Date.valueOf(mb.getNgayBatDau()));
            ps.setDate(8, Date.valueOf(mb.getNgayKetThuc()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Không thể insert dữ liệu vào Database.", e);
        }
    }

    public boolean delete(String id) {
        String sql = "DELETE FROM mat_bang WHERE ma_mat_bang = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
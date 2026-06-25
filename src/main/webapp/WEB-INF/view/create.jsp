<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <title>Thêm mới Mặt Bằng</title>
</head>
<body>
<h2>Thêm Mới Mặt Bằng TComplex</h2>
<p><a href="${pageContext.request.contextPath}/matbang?action=list">⬅️ Quay lại danh sách</a></p>

<c:if test="${not empty globalError}">
  <p style="color: red; font-weight: bold;">${globalError}</p>
</c:if>

<form action="${pageContext.request.contextPath}/matbang?action=create" method="post">
  <table cellpadding="6">
    <tr>
      <td>Mã Mặt Bằng:</td>
      <td>
        <input type="text" name="maMatBang" placeholder="Ví dụ: MB1-02-05" required
               pattern="^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$" title="Định dạng bắt buộc XXX-XX-XX (Chữ in hoa/Số)">
        <span style="color: red;">${errors.maMatBangError}</span>
      </td>
    </tr>
    <tr>
      <td>Trạng Thái:</td>
      <td>
        <select name="trangThai" required>
          <option value="Trống">Trống</option>
          <option value="Hạ tầng">Hạ tầng</option>
          <option value="Đầy đủ">Đầy đủ</option>
        </select>
      </td>
    </tr>
    <tr>
      <td>Diện Tích (m²):</td>
      <td>
        <input type="number" name="dienTich" step="0.1" min="20.01" placeholder="Phải lớn hơn 20" required>
      </td>
    </tr>
    <tr>
      <td>Tầng:</td>
      <td>
        <input type="number" name="tang" min="1" max="15" placeholder="Từ 1 đến 15" required>
      </td>
    </tr>
    <tr>
      <td>Loại Mặt Bằng:</td>
      <td>
        <select name="loaiMatBang" required>
          <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
          <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
        </select>
      </td>
    </tr>
    <tr>
      <td>Giá Tiền (VNĐ):</td>
      <td>
        <input type="number" name="giaTien" min="1000001" placeholder="Phải lớn hơn 1.000.000" required>
      </td>
    </tr>
    <tr>
      <td>Ngày Bắt Đầu:</td>
      <td>
        <input type="text" name="ngayBatDau" placeholder="dd/mm/yyyy" required>
      </td>
    </tr>
    <tr>
      <td>Ngày Kết Thúc:</td>
      <td>
        <input type="text" name="ngayKetThuc" placeholder="dd/mm/yyyy" required>
        <span style="color: red;">${errors.ngayKetThucError}</span>
      </td>
    </tr>
    <tr>
      <td></td>
      <td>
        <button type="submit">Xác nhận Thêm</button>
        <button type="reset">Xóa Form</button>
      </td>
    </tr>
  </table>
</form>
</body>
</html>
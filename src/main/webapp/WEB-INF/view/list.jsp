<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<html>
<head>
  <title>Hệ thống TComplex - Quản lý Mặt Bằng (Jakarta EE)</title>
</head>
<body>
<h2>Danh Sách Mặt Bằng TComplex</h2>

<p><a href="${pageContext.request.contextPath}/matbang?action=create">➕ Thêm mặt bằng mới</a></p>

<fieldset>
  <legend>Tìm kiếm thông tin</legend>
  <form action="${pageContext.request.contextPath}/matbang" method="get">
    <input type="hidden" name="action" value="list">

    <label>Loại mặt bằng: </label>
    <select name="searchLoai">
      <option value="">-- Tất cả --</option>
      <option value="Văn phòng chia sẻ" ${searchLoai == 'Văn phòng chia sẻ' ? 'selected' : ''}>Văn phòng chia sẻ</option>
      <option value="Văn phòng trọn gói" ${searchLoai == 'Văn phòng trọn gói' ? 'selected' : ''}>Văn phòng trọn gói</option>
    </select>

    <label> Tầng: </label>
    <input type="number" name="searchTang" value="${searchTang}" min="1" max="15" style="width: 60px;">

    <label> Giá tiền từ: </label>
    <input type="number" name="searchGia" value="${searchGia}">

    <button type="submit">Tìm kiếm</button>
    <a href="${pageContext.request.contextPath}/matbang?action=list"><button type="button">Hủy lọc</button></a>
  </form>
</fieldset>
<br>

<table border="1" cellpadding="8" cellspacing="0" style="width: 100%; border-collapse: collapse;">
  <thead>
  <tr style="background-color: #f2f2f2;">
    <th>Mã Mặt Bằng</th>
    <th>Trạng Thái</th>
    <th>Diện Tích (m²)</th>
    <th>Tầng</th>
    <th>Loại Mặt Bằng</th>
    <th>Giá Tiền (VNĐ)</th>
    <th>Ngày Bắt Đầu</th>
    <th>Ngày Kết Thúc</th>
    <th>Hành Động</th>
  </tr>
  </thead>
  <tbody>
  <c:choose>
    <c:when test="${empty danhSach}">
      <tr>
        <td colspan="9" style="text-align: center; color: red;">Không tìm thấy kết quả phù hợp!</td>
      </tr>
    </c:when>
    <c:otherwise>
      <c:forEach var="mb" items="${danhSach}">
        <tr>
          <td><strong>${mb.maMatBang}</strong></td>
          <td>${mb.trangThai}</td>
          <td>${mb.dienTich}</td>
          <td>${mb.tang}</td>
          <td>${mb.loaiMatBang}</td>
          <td><fmt:formatNumber value="${mb.giaTien}" type="number"/></td>
          <td>${mb.ngayBatDau}</td>
          <td>${mb.ngayKetThuc}</td>
          <td style="text-align: center;">
            <a href="${pageContext.request.contextPath}/matbang?action=delete&id=${mb.maMatBang}"
               onclick="return confirm('Bạn có chắc chắn muốn xóa mặt bằng với mã số ${mb.maMatBang} không?')">❌ Xóa</a>
          </td>
        </tr>
      </c:forEach>
    </c:otherwise>
  </c:choose>
  </tbody>
</table>
</body>
</html>
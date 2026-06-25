package org.example.thithuchanh.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thithuchanh.entity.MatBang;
import org.example.thithuchanh.service.MatBangService;
import org.example.thithuchanh.utils.MatBangValidator;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet(name = "MatBangServlet", urlPatterns = "/matbang")
public class MatBangServlet extends HttpServlet {
    private MatBangService service = new MatBangService();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "list":
                showList(request, response);
                break;
            case "create":
                request.getRequestDispatcher("/WEB-INF/view/create.jsp").forward(request, response);
                    break;
            case "delete":
                String idToDelete = request.getParameter("id");
                service.delete(idToDelete);
                response.sendRedirect(request.getContextPath() + "/matbang?action=list");
                break;
            default:
                showList(request, response);
        }
    }

    private void showList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String searchLoai = request.getParameter("searchLoai");
        String searchTang = request.getParameter("searchTang");
        String searchGia = request.getParameter("searchGia");

        List<MatBang> list = service.getList(searchLoai, searchTang, searchGia);

        request.setAttribute("danhSach", list);
        request.setAttribute("searchLoai", searchLoai);
        request.setAttribute("searchTang", searchTang);
        request.setAttribute("searchGia", searchGia);

        request.getRequestDispatcher("/WEB-INF/view/list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("create".equals(action)) {
            MatBang mb = new MatBang();

            Map<String, String> errors = MatBangValidator.validateCreateRequest(request, mb);


            if (errors.isEmpty()) {
                Map<String, String> serviceErrors = service.save(mb);
                if (serviceErrors.isEmpty()) {
                    response.sendRedirect(request.getContextPath() + "/matbang?action=list");
                    return;
                }
                errors.putAll(serviceErrors);
            }

            request.setAttribute("errors", errors);
            request.setAttribute("oldData", request.getParameterMap());
            request.getRequestDispatcher("/WEB-INF/view/create.jsp").forward(request, response);
        }
    }
}
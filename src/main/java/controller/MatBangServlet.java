package controller;

import model.MatBang;
import service.MatBangService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/matbang")
public class MatBangServlet extends HttpServlet {

    private MatBangService matBangService = new MatBangService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "create":
                showCreateForm(request, response);
                break;
            case "delete":
                deleteMatBang(request, response);
                break;
            default:
                listMatBang(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String action = request.getParameter("action");

        if ("create".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            String ten = request.getParameter("ten");
            double dienTich = Double.parseDouble(request.getParameter("dienTich"));
            double gia = Double.parseDouble(request.getParameter("gia"));

            MatBang mb = new MatBang(id, ten, dienTich, gia);
            matBangService.save(mb);

            response.sendRedirect("matbang");
        }
    }

    private void listMatBang(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<MatBang> list = matBangService.findAll();
        request.setAttribute("list", list);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/matbang/list.jsp");
        dispatcher.forward(request, response);
    }


    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/matbang/create.jsp");
        dispatcher.forward(request, response);
    }


    private void deleteMatBang(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        matBangService.delete(id);
        response.sendRedirect("matbang");
    }
}

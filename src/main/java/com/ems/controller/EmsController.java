package com.ems.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.dao.EmsDAO;
import com.ems.dao.EmsDAOImpl;
import com.ems.model.Ems;

@WebServlet("/EmsController")
public class EmsController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private EmsDAO emsDAO = new EmsDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // DELETE
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            emsDAO.deleteById(id);
            response.sendRedirect("EmsController");
            return;
        }

        // EDIT (load data for modal)
        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Ems editEmp = emsDAO.getById(id);
            request.setAttribute("editEmp", editEmp);
        }

        // LIST (default)
        List<Ems> empList = emsDAO.getAllEmployees();
        request.setAttribute("empList", empList);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // UPDATE
        if ("update".equals(action)) {
            Ems ems = new Ems();
            ems.setId(Integer.parseInt(request.getParameter("id")));
            ems.setName(request.getParameter("name"));
            ems.setEmail(request.getParameter("email"));
            ems.setDepartment(request.getParameter("department"));
            ems.setSallary(Double.parseDouble(request.getParameter("salary")));

            emsDAO.update(ems);
            response.sendRedirect("EmsController");
            return;
        }

        // INSERT (default POST)
        Ems ems = new Ems();
        ems.setName(request.getParameter("name"));
        ems.setEmail(request.getParameter("email"));
        ems.setDepartment(request.getParameter("department"));
        ems.setSallary(Double.parseDouble(request.getParameter("salary")));

        emsDAO.insert(ems);
        response.sendRedirect("EmsController");
    }
}

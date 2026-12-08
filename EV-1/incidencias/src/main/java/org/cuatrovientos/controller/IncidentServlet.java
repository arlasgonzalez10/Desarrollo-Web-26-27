package org.cuatrovientos.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.cuatrovientos.model.Incident;
import org.cuatrovientos.persistence.IncidentRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/incidents/*")
public class IncidentServlet extends HttpServlet {

    private IncidentRepository incidentRepository;

    @Override
    public void init() {
        this.incidentRepository = new IncidentRepository();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        if ("/new".equals(path)) {
            req.getRequestDispatcher("/WEB-INF/views/incidents/new.jsp").forward(req, resp);

        } else if ("/edit".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Incident incident = this.incidentRepository.findById(id);
            req.setAttribute("incident", incident);
            req.getRequestDispatcher("/WEB-INF/views/incidents/edit.jsp").forward(req, resp);

        } else {
            List<Incident> incidents = incidentRepository.findAll();
            req.setAttribute("incidents", incidents);
            req.getRequestDispatcher("/WEB-INF/views/incidents/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();

        if ("/create".equals(path)) {
            String classroom = req.getParameter("classroom");
            String description = req.getParameter("description");

            // Lógica de negocio: fecha actual automática y estado inicial ABIERTA
            String createdDate = LocalDate.now().toString();
            String status = "ABIERTA";

            Incident incident = new Incident();
            incident.setClassroom(classroom);
            incident.setDescription(description);
            incident.setCreatedDate(createdDate);
            incident.setStatus(status);
            incident.setResolution(null);

            incidentRepository.crear(incident);
            resp.sendRedirect(req.getContextPath() + "/incidents");

        } else if ("/update".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            String resolution = req.getParameter("resolution");

            // El repositorio actualiza la resolución y cambia automáticamente el estado a RESUELTA
            incidentRepository.resolver(id, resolution);

            resp.sendRedirect(req.getContextPath() + "/incidents");

        } else if ("/delete".equals(path)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Incident incident = incidentRepository.findById(id);

            // Lógica de negocio: solo se permite eliminar si la incidencia está RESUELTA
            if (incident != null && "RESUELTA".equals(incident.getStatus())) {
                incidentRepository.eliminar(id);
            }

            resp.sendRedirect(req.getContextPath() + "/incidents");
        }
    }
}
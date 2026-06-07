/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import beans.Candidature;
import dao.CandidatureDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.OutputStream;
/**
 *
 * @author ALI
 */
@WebServlet(name = "FichierServlet", urlPatterns = {"/FichierServlet"})

public class FichierServlet extends HttpServlet {
    private CandidatureDAO candidatureDAO;

    @Override
    public void init() throws ServletException {
        candidatureDAO = new CandidatureDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String candidatureIdStr = request.getParameter("candidatureId");
        String type = request.getParameter("type"); // "cv" ou "lettre"

        if (candidatureIdStr == null || type == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Long candidatureId = Long.parseLong(candidatureIdStr);
            Candidature candidature = candidatureDAO.findById(candidatureId); // à ajouter dans DAO

            if (candidature == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            byte[] data = null;
            String fileName = null;
            String contentType = "application/octet-stream";

            if ("cv".equals(type) && candidature.getCvData() != null) {
                data = candidature.getCvData();
                fileName = candidature.getCvNom();
            } else if ("lettre".equals(type) && candidature.getLettreData() != null) {
                data = candidature.getLettreData();
                fileName = candidature.getLettreNom();
            }

            if (data == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Fichier non trouvé");
                return;
            }

            // Déterminer le type MIME simple en fonction de l'extension
            if (fileName != null) {
                if (fileName.toLowerCase().endsWith(".pdf")) {
                    contentType = "application/pdf";
                } else if (fileName.toLowerCase().endsWith(".doc") || fileName.toLowerCase().endsWith(".docx")) {
                    contentType = "application/msword";
                }
            }

            response.setContentType(contentType);
            response.setHeader("Content-Disposition", "inline; filename=\"" + fileName + "\"");
            response.setContentLength(data.length);

            OutputStream out = response.getOutputStream();
            out.write(data);
            out.flush();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}

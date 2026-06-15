package com.dating.model;

import com.dating.model.DataStore;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/app")
public class MainServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int currentUserId = 1;
        request.getSession().setAttribute("currentUserId", currentUserId);

        String action = request.getParameter("action");

        if ("view".equals(action)) {
            int targetId = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("profile", DataStore.profiles.get(targetId));
            request.setAttribute("canViewPrivate", DataStore.hasAccessToPrivateInfo(currentUserId, targetId));
            request.getRequestDispatcher("/profile.jsp").forward(request, response);
        } else if ("edit".equals(action)) {
            request.setAttribute("profile", DataStore.profiles.get(currentUserId));
            request.getRequestDispatcher("/edit.jsp").forward(request, response);
        } else {
            String keyword = request.getParameter("keyword");
            request.setAttribute("profiles", DataStore.searchByKeyword(keyword));
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int currentUserId = (int) request.getSession().getAttribute("currentUserId");
        String action = request.getParameter("action");

        if ("update".equals(action)) {
            com.dating.model.UserProfile p = DataStore.profiles.get(currentUserId);
            p.setKeywords(request.getParameter("keywords"));
            p.setPublicInfo(request.getParameter("publicInfo"));
            p.setPrivateInfo(request.getParameter("privateInfo"));
            response.sendRedirect("app?action=edit");
        } else if ("invite".equals(action)) {
            int targetId = Integer.parseInt(request.getParameter("targetId"));
            DataStore.invitations.add(new com.dating.model.Invitation(currentUserId, targetId, false));
            response.sendRedirect("app?action=view&id=" + targetId);
        } else if ("accept".equals(action)) {
            int senderId = Integer.parseInt(request.getParameter("senderId"));
            for (com.dating.model.Invitation inv : DataStore.invitations) {
                if (inv.getSenderId() == senderId && inv.getReceiverId() == currentUserId) {
                    inv.setAccepted(true);
                }
            }
            response.sendRedirect("app");
        }
    }
}
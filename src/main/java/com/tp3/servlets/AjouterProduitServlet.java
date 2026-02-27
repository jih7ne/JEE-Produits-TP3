package com.tp3.servlets;

import com.tp3.models.Produit;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/ajouter")
public class AjouterProduitServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("nom");
            double prix = Double.parseDouble(request.getParameter("prix"));

            if (id > 0 && nom != null && !nom.isBlank() && prix > 0) {
                Produit p = new Produit(id, nom, prix);

                ListeProduitsServlet servletListe = (ListeProduitsServlet)
                        request.getServletContext().getAttribute("listeServlet");

                if (servletListe != null) {
                    List<Produit> produits = servletListe.getListeProduits();
                    produits.add(p);
                }
            }
        } catch (NumberFormatException e) {

        }

        response.sendRedirect("lister");
    }
}
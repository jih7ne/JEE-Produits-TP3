package com.tp3.servlets;

import com.tp3.models.Produit;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/lister")
public class ListeProduitsServlet extends HttpServlet {

    private List<Produit> listeProduits;

    @Override
    public void init() throws ServletException {
        listeProduits = new ArrayList<>();
        listeProduits.add(new Produit(1, "Clavier", 29.9));
        listeProduits.add(new Produit(2, "Souris", 19.5));

        // Share this servlet instance with other servlets via context
        getServletContext().setAttribute("listeServlet", this);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("produits", listeProduits);
        request.getRequestDispatcher("/listeProduits.jsp").forward(request, response);
    }

    public List<Produit> getListeProduits() {
        return listeProduits;
    }
}
package com.example.register.Service;

import org.springframework.stereotype.Service;

@Service
public class ChatBotService {

    public String getRecommendation(String budget, String type, String criteria) {
        StringBuilder recommendation = new StringBuilder("Merci pour vos réponses ! Voici votre recommandation :\n");

        // Logique de recommandation
        int budgetInt = Integer.parseInt(budget);

        if ("smartphone".equalsIgnoreCase(type)) {
            if (budgetInt <= 300) {
                recommendation.append("Je vous recommande un smartphone d'entrée de gamme de chez Samsung ou Xiaomi.");
            } else if (budgetInt <= 700) {
                recommendation.append("Un smartphone milieu de gamme comme l'iPhone SE ou un Samsung Galaxy pourrait être un bon choix.");
            } else {
                recommendation.append("Avec ce budget, vous pourriez envisager un iPhone 14 ou un Samsung Galaxy S23.");
            }
        } else if ("ordinateur".equalsIgnoreCase(type)) {
            if (budgetInt <= 500) {
                recommendation.append("Je vous recommande un ordinateur portable Lenovo ou HP pour une utilisation basique.");
            } else if (budgetInt <= 1000) {
                recommendation.append("Un Dell Inspiron ou un MacBook Air pourrait être un bon compromis pour un usage professionnel.");
            } else {
                recommendation.append("Vous pouvez viser un MacBook Pro ou un Dell XPS pour une performance optimale.");
            }
        } else if ("casque".equalsIgnoreCase(type)) {
            if ("performance".equalsIgnoreCase(criteria)) {
                recommendation.append("Optez pour des casques de haute qualité comme Sony WH-1000XM5 ou Bose QC45.");
            } else if ("design".equalsIgnoreCase(criteria)) {
                recommendation.append("Les casques Beats sont parfaits si vous cherchez un bon design.");
            } else {
                recommendation.append("Des casques comme ceux de Sennheiser ou JBL offrent un bon rapport qualité/prix.");
            }
        } else {
            recommendation.append("Je ne connais pas bien ce produit, mais vous pouvez chercher des options populaires dans la catégorie choisie.");
        }

        return recommendation.toString();
    }
}
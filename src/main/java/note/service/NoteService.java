package note.service;

import note.dao.NoteDAO;
import note.dao.ParametreDAO;
import note.model.Candidat;
import note.model.Matiere;
import note.model.Note;
import note.model.Parametre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NoteService {

    @Autowired
    private NoteDAO noteDAO;

    @Autowired
    private ParametreDAO parametreDAO;

    private double trouverMaximum(List<Double> valeurs) {
        return Collections.max(valeurs);
    }

    private double trouverMinimum(List<Double> valeurs) {
        return Collections.min(valeurs);
    }

    private double calculerDifference(double maximum, double minimum) {
        return maximum - minimum;
    }

    private Double calculMoyenne(List<Double> valeurs) {
        return valeurs.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    private List<Double> recupererValeursNotes(Candidat candidat, Matiere matiere) {
        return noteDAO.findByCandidatAndMatiere(candidat, matiere)
                .stream()
                .map(Note::getNote)
                .collect(Collectors.toList());
    }

    public Double calculerNoteFinale(Candidat candidat, Matiere matiere) {
        List<Double> valeurs = recupererValeursNotes(candidat, matiere);
        if (valeurs.isEmpty()) {
            return 0.0;
        }

        Optional<Parametre> parametre = parametreDAO.findByMatiere(matiere);
        if (parametre.isEmpty()) {
            return calculMoyenne(valeurs);
        }

        return determinerNoteFinale(valeurs, parametre.get());
    }

    private Double determinerNoteFinale(List<Double> valeurs, Parametre parametre) {
        double maximum = trouverMaximum(valeurs);
        double minimum = trouverMinimum(valeurs);
        double difference = calculerDifference(maximum, minimum);

        if (!conditionRespectee(parametre, difference)) {
            return calculMoyenne(valeurs);
        }

        return appliquerResolution(valeurs, parametre, minimum, maximum);
    }

    private boolean conditionRespectee(Parametre parametre, double difference) {
        String operateur = parametre.getOperateur().getNom();
        Double seuil = parametre.getSeuil();

        return switch (operateur) {
            case "<" -> difference < seuil;
            case ">" -> difference > seuil;
            case "<=" -> difference <= seuil;
            case ">=" -> difference >= seuil;
            case "=" -> difference == seuil;
            default -> false;
        };
    }

    private Double appliquerResolution(List<Double> valeurs, Parametre parametre, double minimum, double maximum) {
        String resolution = parametre.getResolution().getNom().toLowerCase();

        if (resolution.contains("plus petit")) {
            return minimum;
        }

        if (resolution.contains("plus grand")) {
            return maximum;
        }

        if (resolution.contains("moyenne")) {
            return calculMoyenne(valeurs);
        }

        return calculMoyenne(valeurs);
    }
}

package note.service;


import note.model.Matiere;
import note.model.Parametre;
import note.dao.ParametreDAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ParametreService {
        
    @Autowired
    private ParametreDAO parametreDAO;
    
    public Optional<Parametre> getParametre(double difference, Matiere matiere) {

        List<Parametre> parametres = parametreDAO.findByMatiere(matiere);

        return parametres.stream()
                .min(Comparator
                        .comparingDouble((Parametre p) -> Math.abs(difference - p.getSeuil()))
                        .thenComparingDouble(Parametre::getSeuil));
    }
}

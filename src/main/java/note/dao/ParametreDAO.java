package note.dao;

import note.model.Parametre;
import note.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParametreDAO extends JpaRepository<Parametre, Long> {
    List<Parametre> findByMatiere(Matiere matiere);
}

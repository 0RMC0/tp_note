package note.dao;

import note.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatiereDAO extends JpaRepository<Matiere, Long> {
}

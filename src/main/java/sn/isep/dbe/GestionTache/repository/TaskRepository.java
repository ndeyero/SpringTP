package sn.isep.dbe.gestiontache.repository;

import sn.isep.dbe.gestiontache.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}

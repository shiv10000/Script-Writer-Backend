package org.shivam.script_writer.repo;

import org.shivam.script_writer.entity.Script;
import org.shivam.script_writer.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface ScriptRepository extends JpaRepository<Script, Long> {
    List<Script> findByUser(User user);

}

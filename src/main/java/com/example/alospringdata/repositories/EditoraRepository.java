package com.example.alospringdata.repositories;

import com.example.alospringdata.entities.Editora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EditoraRepository extends JpaRepository<Editora, Long> {
    public List<Editora> findAllByLocal(String local);

    @Query(value = "SELECT * FROM editora WHERE upper(edi_nome) LIKE %:kw%",nativeQuery = true)
    public List<Editora> findAllByKeyWord(@Param("kw") String kw);
}

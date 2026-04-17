package com.example.alospringdata.service;

import com.example.alospringdata.entities.Editora;
import com.example.alospringdata.repositories.EditoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EditoraService {
    @Autowired
    private EditoraRepository editoraRepository;

    public List<Editora> getAll(){
         List<Editora> editoraList = editoraRepository.findAll();
         return editoraList;
    }
    public Editora getId(Long id){
        Editora editora = editoraRepository.findById(id).orElse(null);
        return editora;
    }
    public List<Editora> getByLocal(String local){
        List<Editora> editoraList = editoraRepository.findAllByLocal(local);
        return editoraList;
    }
    public List<Editora> getByKeyWord(String kw){
        List<Editora> editoraList = editoraRepository.findAllByKeyWord(kw.toUpperCase());
        return editoraList;
    }
    public Editora save(Editora editora){
        Editora novaEditora;
        try {
            novaEditora = editoraRepository.save(editora);
        }
        catch (Exception e){
            novaEditora= null;
        }
        return novaEditora;
    }
    public boolean delete(Long id){
        if(getId(id) == null){
            return false;
        }
        else{
            editoraRepository.deleteById(id);
            return true;
        }
    }
}

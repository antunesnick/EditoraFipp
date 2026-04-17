package com.example.alospringdata.restcontrollers;

import com.example.alospringdata.entities.Editora;
import com.example.alospringdata.entities.Erro;
import com.example.alospringdata.service.EditoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("editora")
public class EditoraRestController {
    @Autowired
    EditoraService editoraService;

    @GetMapping("get-all")
    public ResponseEntity<Object> getAllEditora(){
       return ResponseEntity.ok(editoraService.getAll());
    }
    @GetMapping("get-by-id/{id}")
    public ResponseEntity<Object> getAllEditora(@PathVariable Long id){
        Editora editora=editoraService.getId(id);
        if(editora!=null){
            return ResponseEntity.ok(editora);
        }
        else
            return ResponseEntity.badRequest().body(new Erro("Editora não existe"));
    }
    @GetMapping("get-by-local/{local}")
    public ResponseEntity<Object> getAllLocal(@PathVariable String local){
        return ResponseEntity.ok(editoraService.getByLocal(local));
    }
    @GetMapping("get-by-keyword/{kw}")
    public ResponseEntity<Object> getAllKeyWord(@PathVariable String kw){
        return ResponseEntity.ok(editoraService.getByKeyWord(kw));
    }
    @PostMapping
    public ResponseEntity<Object> add(@RequestBody Editora editora){
        editora=editoraService.save(editora);
        if(editora!=null){
            return ResponseEntity.ok().body(editora);
        }
        else
            return ResponseEntity.badRequest().body(new Erro("Erro ao salvar"));
    }
    @PutMapping
    public ResponseEntity<Object> update(@RequestBody Editora editora){
        if(editoraService.save(editora)!=null){
            return ResponseEntity.ok().body(editora);
        }
        else
            return ResponseEntity.badRequest().body(new Erro("Erro ao alterar"));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id){
        if(editoraService.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.badRequest().body(new Erro("Erro ao deletar"));
    }
}

package api_marketplace.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import api_marketplace.model.Estoque;
import api_marketplace.service.EstoqueService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/estoque")
public class EstoqueController {
    
    private final EstoqueService estoqueService;

    public EstoqueController(EstoqueService estoqueService){
        this.estoqueService = estoqueService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Estoque cadastrarEstoque(@Valid @RequestBody Estoque estoque){
        return estoqueService.cadastrarEstoque(estoque);
    }

    // Bloco para uma listagem de estoques e implementação futura
    /* @GetMapping
    public List<Estoque> listarEnderecos(){
        return estoqueService.listarEstoque();
    } */

    
}

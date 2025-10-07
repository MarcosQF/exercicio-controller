package com.example.exercicio_controller.controllers;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.exercicio_controller.models.ProdutosModel;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

  private List<ProdutosModel> produtos = new ArrayList<>();

  @GetMapping
  public ResponseEntity<List<ProdutosModel>> listar_produtos(@RequestParam(required = false) String nome) {
    List<ProdutosModel> resultado;

    if (nome == null || nome.isEmpty()) {

      resultado = produtos;
    } else {

      resultado = produtos.stream()
          .filter(p -> p.getNome() != null && p.getNome().toLowerCase().contains(nome.toLowerCase()))
          .collect(Collectors.toList());
    }

    return ResponseEntity.ok(resultado);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProdutosModel> pegar_produto(@PathVariable int id) {

    Optional<ProdutosModel> produtoToReturn = this.produtos.stream().filter(p -> p.getId() == id).findFirst();

    if (produtoToReturn.isPresent()) {
      ProdutosModel produto = produtoToReturn.get();
      return ResponseEntity.ok(produto);
    } else {
      return ResponseEntity.notFound().build();
    }

  }

  @PostMapping
  public ResponseEntity<ProdutosModel> criar_produto(@RequestBody ProdutosModel produto) {

    this.produtos.add(produto);

    URI location = URI.create("/produtos/" + produto.getId());

    return ResponseEntity.created(location).body(produto);

  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> deletar_produto(@PathVariable int id) {

    Optional<ProdutosModel> produtoToReturn = this.produtos.stream().filter(p -> p.getId() == id).findFirst();

    if (produtoToReturn.isPresent()) {
      this.produtos.remove(produtoToReturn.get());
      return ResponseEntity.ok("Produto deletado com sucesso");
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProdutosModel> atualizar_produto(
      @PathVariable int id,
      @RequestBody ProdutosModel produtoAtualizado) {

    Optional<ProdutosModel> produtoExistente = this.produtos.stream()
        .filter(p -> p.getId() == id)
        .findFirst();

    if (produtoExistente.isPresent()) {
      ProdutosModel produto = produtoExistente.get();

      produto.setNome(produtoAtualizado.getNome());
      produto.setPreco(produtoAtualizado.getPreco());
      produto.setQuantidade(produtoAtualizado.getQuantidade());

      return ResponseEntity.ok(produto);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

}

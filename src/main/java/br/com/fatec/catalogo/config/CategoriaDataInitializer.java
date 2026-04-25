package br.com.fatec.catalogo.config;

import br.com.fatec.catalogo.models.CategoriaModel;
import br.com.fatec.catalogo.models.ProdutoModel;
import br.com.fatec.catalogo.repositories.CategoriaRepository;
import br.com.fatec.catalogo.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoriaDataInitializer implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Override
    public void run(String... args) {
        CategoriaModel categoriaPadrao = criarCategoriaSeNaoExistir("Geral");
        criarCategoriaSeNaoExistir("Informatica");
        criarCategoriaSeNaoExistir("Perifericos");

        List<ProdutoModel> produtosSemCategoria = produtoRepository.findByCategoriaIsNull();
        for (ProdutoModel produto : produtosSemCategoria) {
            produto.setCategoria(categoriaPadrao);
        }

        if (!produtosSemCategoria.isEmpty()) {
            produtoRepository.saveAll(produtosSemCategoria);
        }
    }

    private CategoriaModel criarCategoriaSeNaoExistir(String nome) {
        return categoriaRepository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> {
                    CategoriaModel categoria = new CategoriaModel();
                    categoria.setNome(nome);
                    return categoriaRepository.save(categoria);
                });
    }
}
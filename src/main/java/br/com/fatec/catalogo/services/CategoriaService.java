package br.com.fatec.catalogo.services;

import br.com.fatec.catalogo.models.CategoriaModel;
import br.com.fatec.catalogo.repositories.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<CategoriaModel> listarTodas() {
        return repository.findAll();
    }

    public CategoriaModel buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria nao encontrada: " + id));
    }

    @Transactional
    public void salvar(CategoriaModel categoria) {
        String nome = categoria.getNome() == null ? "" : categoria.getNome().trim();
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("O nome da categoria nao pode ser vazio.");
        }

        if (nome.length() < 3) {
            throw new IllegalArgumentException("O nome da categoria deve ter no minimo 3 caracteres.");
        }

        var existente = repository.findByNomeIgnoreCase(nome);
        if (existente.isPresent() && !existente.get().getId().equals(categoria.getId())) {
            throw new IllegalArgumentException("Ja existe uma categoria com esse nome.");
        }

        categoria.setNome(nome);
        repository.save(categoria);
    }

    @Transactional
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
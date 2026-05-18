package br.com.fatec.catalogo.controllers;

import br.com.fatec.catalogo.models.ProdutoModel;
import br.com.fatec.catalogo.services.CategoriaService;
import br.com.fatec.catalogo.services.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @Autowired
    private CategoriaService categoriaService;


    @GetMapping("/novo")
    public String exibirFormulario(Model model){
        model.addAttribute("produto", new ProdutoModel());
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "cadastro-produto";
    }

    @GetMapping("/editar/{id}")
    public String exibirEdicao(@PathVariable long id, Model model){
        model.addAttribute("produto", service.buscarPorId(id));
        model.addAttribute("categorias", categoriaService.listarTodas());
        return "editar-produto";
    }

    @PostMapping("/salvar")
    public String salvarProduto(
            @Valid @ModelAttribute("produto") ProdutoModel produto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes){

        String view = produto.getIdProduto() != null ? "editar-produto" : "cadastro-produto";

        if (result.hasErrors()){
            model.addAttribute("produto", produto);
            model.addAttribute("categorias", categoriaService.listarTodas());
            return view;
        }

        try {
            service.salvar(produto);
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("categorias", categoriaService.listarTodas());
            return view;
        }

        redirectAttributes.addFlashAttribute("mensagem", "Operação realizada com sucesso em " + LocalDateTime.now());
        return "redirect:/produtos";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable long id, RedirectAttributes redirectAttributes){
        service.excluir(id);
        redirectAttributes.addFlashAttribute("mensagem", "Produto removido com sucesso em " + LocalDateTime.now());
        return "redirect:/produtos";
    }

    @GetMapping
    public String listarProdutos(@RequestParam(required = false) String busca,
                                 @RequestParam(required = false) Long categoriaId,
                                 Model model){

        model.addAttribute("produtos", service.listarComFiltros(busca, categoriaId));
        model.addAttribute("categorias", categoriaService.listarTodas());
        model.addAttribute("busca", busca);
        model.addAttribute("categoriaId", categoriaId);
        return "lista-produtos";
    }
}

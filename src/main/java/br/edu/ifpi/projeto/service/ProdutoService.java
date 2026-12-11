package br.edu.ifpi.projeto.service;

import br.edu.ifpi.projeto.model.Produto;
import br.edu.ifpi.projeto.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrar(Produto produto) {
        produto.setId(null);
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public List<Produto> buscarPorNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um nome para a busca.");
        }
        return repository.findByNomeContainingIgnoreCase(nome.trim());
    }

    public List<Produto> listarPorCategoria(String categoria) {
        return repository.findByCategoriaIgnoreCase(categoria);
    }

    public List<Produto> listarEstoqueBaixo(Integer limite) {
        if (limite == null || limite < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O limite de estoque deve ser zero ou maior.");
        }
        return repository.findByQuantidadeEstoqueLessThanEqual(limite);
    }

    public Produto consultarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto produto = consultarPorId(id);
        produto.setNome(produtoAtualizado.getNome());
        produto.setDescricao(produtoAtualizado.getDescricao());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setQuantidadeEstoque(produtoAtualizado.getQuantidadeEstoque());
        produto.setCategoria(produtoAtualizado.getCategoria());
        produto.setMarca(produtoAtualizado.getMarca());
        produto.setCodigoBarras(produtoAtualizado.getCodigoBarras());
        return repository.save(produto);
    }

    public void excluir(Long id) {
        Produto produto = consultarPorId(id);
        repository.delete(produto);
    }
}

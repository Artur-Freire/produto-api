package com.arturfreire.produto.service;

import com.arturfreire.produto.dto.ProdutoRequest;
import com.arturfreire.produto.dto.ProdutoResponse;
import com.arturfreire.produto.expection.ProdutoDuplicadoException;
import com.arturfreire.produto.expection.ProdutoNaoEncontradoException;
import com.arturfreire.produto.model.Produto;
import com.arturfreire.produto.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<ProdutoResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ProdutoResponse buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ProdutoResponse criar(ProdutoRequest request) {
        if (repository.existsByMarcaIgnoreCaseAndModeloIgnoreCase(request.marca(), request.modelo())) {
            throw new ProdutoDuplicadoException(
                    "Já existe um produto " + request.marca() + " " + request.modelo());
        }
        Produto produto = new Produto();
        preencher(produto, request);
        return toResponse(repository.save(produto));
    }

    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        if (repository.existsByMarcaIgnoreCaseAndModeloIgnoreCaseAndIdNot(
                request.marca(), request.modelo(), id)) {
            throw new ProdutoDuplicadoException(
                    "Já existe um produto " + request.marca() + " " + request.modelo());
        }
        Produto produto = buscarEntidade(id);
        preencher(produto, request);
        return toResponse(repository.save(produto));
    }

    public void deletar(Long id) {
        Produto produto = buscarEntidade(id);
        repository.delete(produto);
    }

    private Produto buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    private void preencher(Produto produto, ProdutoRequest request) {
        produto.setNome(request.nome());
        produto.setMarca(request.marca());
        produto.setModelo(request.modelo());
        produto.setPreco(request.preco());
        produto.setQuantidade(request.quantidade());
    }

    private ProdutoResponse toResponse(Produto produto) {
        return new ProdutoResponse(produto.getId(), produto.getNome(),
                produto.getMarca(), produto.getModelo(),
                produto.getPreco(), produto.getQuantidade());
    }
}

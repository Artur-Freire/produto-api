package com.arturfreire.produto.service;

import com.arturfreire.produto.dto.ProdutoRequestDTO;
import com.arturfreire.produto.dto.ProdutoResponseDTO;
import com.arturfreire.produto.expection.ProdutoDuplicadoException;
import com.arturfreire.produto.expection.ProdutoNaoEncontradoException;
import com.arturfreire.produto.model.Produto;
import com.arturfreire.produto.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProdutoRepository repository;

    public ProductService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<ProdutoResponseDTO> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO request) {
        if (repository.existsByMarcaIgnoreCaseAndModeloIgnoreCase(request.marca(), request.modelo())) {
            throw new ProdutoDuplicadoException(
                    "Já existe um produto " + request.marca() + " " + request.modelo());
        }
        Produto produto = new Produto();
        preencher(produto, request);
        return toResponse(repository.save(produto));
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO request) {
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

    private void preencher(Produto produto, ProdutoRequestDTO request) {
        produto.setNome(request.nome());
        produto.setMarca(request.marca());
        produto.setModelo(request.modelo());
        produto.setPreco(request.preco());
        produto.setQuantidade(request.quantidade());
    }

    private ProdutoResponseDTO toResponse(Produto produto) {
        return new ProdutoResponseDTO(produto.getId(), produto.getNome(),
                produto.getMarca(), produto.getModelo(),
                produto.getPreco(), produto.getQuantidade());
    }
}

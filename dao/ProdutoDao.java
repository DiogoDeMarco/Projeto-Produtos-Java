package dao;

import interfaces.ICRUD;
import java.util.ArrayList;
import java.util.List;
import modelos.Produto;

public class ProdutoDao implements ICRUD<Produto, Integer> {

    private List<Produto> produtos;

    public ProdutoDao() {
        produtos = new ArrayList<>();
    }

    @Override
    public Produto salvar(Produto obj) {
		produtos.add(obj);
	    return obj;
    }

	@Override public void deletar(Integer id) {
    	Produto produto = consultar(id);
			if (produto != null) {
				produtos.remove(produto);
			}
	}

	@Override public void alterar(Produto obj) {
		for (Produto produto : produtos) {
       	 if (produto.getId() == obj.getId()) {
				produto.setNome(obj.getNome());
				produto.setPreco(obj.getPreco());
				produto.setEstoque(obj.getEstoque());
				return;
       	 }
    	}
	}

	@Override public Produto consultar(Integer id) {
		for (Produto produto : produtos) {
			if (produto.getId() == id) {
				return produto;
			}
		}	return null;
	}

	@Override public List<Produto> consultar() { 
		return produtos;
	 }
}
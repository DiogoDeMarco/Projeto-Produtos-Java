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
	}

	@Override public void alterar(Produto obj) {
	}

	@Override public Produto consultar(Integer id) {
		return null; 
	}

	@Override public List<Produto> consultar() { 
		return null;
	 }
}
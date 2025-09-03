package modelo;

import utils.ReflexaoTabela;

public abstract class SuperTabela<TypePK> {
	public String getPkName() {
		return ReflexaoTabela.getPkName(this);
	}
	@SuppressWarnings("unchecked")
	public TypePK getPk() {
		return (TypePK) ReflexaoTabela.getPkValue(this);
	}
	public void setPk(TypePK value) {
		ReflexaoTabela.setPkValue(this,value);
	}
	public String getTableName(){
		return ReflexaoTabela.getTabelaNome(this);
	}

	public Boolean isCamposObrigatoriosPreenchidos() throws IllegalAccessException {
		// 1. utilize a classe de reflexão para determinar
		// se os compos obrigatórios estão preenchidos
		return ReflexaoTabela.isCamposObrigatoriosPreenchidos(this);
		// 2. Criar a anotação Tabela(name="dssss") para mudar
		// o nome da tabela (Ajustar o metodo getTableName pra utilizar a anotação)
	}
}

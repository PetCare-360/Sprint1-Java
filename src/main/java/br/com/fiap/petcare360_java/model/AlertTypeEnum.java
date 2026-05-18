package br.com.fiap.petcare360_java.model;

public enum AlertTypeEnum {

	HIGH_TEMPERATURE("Temperatura alta"), HIGH_HEART_RATE("Batimento cardíaco alto"),
	LOW_ACTIVITY("Baixa atividade"), LOW_BATTERY("Bateria baixa");

	private String descricao;

	AlertTypeEnum(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return this.descricao;
	}

}

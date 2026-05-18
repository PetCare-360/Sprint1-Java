package br.com.fiap.petcare360_java.model;

public enum AlertLevelEnum {

	INFO("Informativo"), ALERTA("Alerta"), CRITICO("Crítico");

	private String descricao;

	AlertLevelEnum(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return this.descricao;
	}

}

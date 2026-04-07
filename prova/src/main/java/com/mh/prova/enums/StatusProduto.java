package com.mh.prova.enums;

public enum StatusProduto {
    DISPONIVEL(0),
    ESGOTADO(1),
    INATIVO(2);

    private int codigo;

    StatusProduto(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}

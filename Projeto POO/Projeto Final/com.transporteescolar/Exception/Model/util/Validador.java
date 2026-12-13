package com.transporteescolar.util;

import com.transporteescolar.exception.RegraNegocioException;

public final class Validador {

    private Validador() {
    }

    public static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new RegraNegocioException("O campo '" + campo + "' é obrigatório.");
        }
        return valor.trim();
    }

    public static int exigirPositivo(int valor, String campo) {
        if (valor <= 0) {
            throw new RegraNegocioException("O campo '" + campo + "' deve ser maior que zero.");
        }
        return valor;
    }

    public static <T> T exigirObjeto(T objeto, String campo) {
        if (objeto == null) {
            throw new RegraNegocioException("O campo '" + campo + "' não pode ser nulo.");
        }
        return objeto;
    }
}
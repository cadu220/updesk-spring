package com.hesk.updesk.enums;

public enum StatusTicket {

    ABERTO(0), ANDAMENTO(1), FECHADO(2);

    private final Integer statusCode;

    StatusTicket(Integer statusCode) {
        this.statusCode = statusCode;
    }

    StatusTicket() {
        this.statusCode = null;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

}

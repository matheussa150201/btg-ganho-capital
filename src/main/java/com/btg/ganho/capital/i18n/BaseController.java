/*
 * Copyright (c) 2025 Matheus Sá de Jesus Crepaldi
 *
 * Este código foi entregue exclusivamente para fins de avaliação no processo seletivo da empresa BTG.
 *
 * É proibido copiar, reutilizar, distribuir, modificar ou utilizar este código para quaisquer outros fins
 * sem autorização expressa do autor.
 *
 * Todo o direito sobre este código é reservado ao autor, exceto para uso restrito para avaliação nesta vaga.
 */


package com.btg.ganho.capital.i18n;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;


public abstract class BaseController {

    protected final MessageSource messageSource;

    protected BaseController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    protected String getMessageSuccess() {
        return messageSource.getMessage("operation.success", null, LocaleContextHolder.getLocale());
    }

    protected String getMessageError() {
        return messageSource.getMessage("operation.error", null, LocaleContextHolder.getLocale());
    }

    protected String getMessageBadRequestFormat() {
        return messageSource.getMessage("error.bad_request_format", null, LocaleContextHolder.getLocale());
    }

    protected String getMessageInvalidOperation(String valor) {
        return messageSource.getMessage("error.bad_request_operation_invalid", new Object[]{valor}, LocaleContextHolder.getLocale());
    }

}


package com.common.util;

import com.common.model.BodyData;
import com.common.model.BodyDataHttp;
import com.common.model.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;

public record CommonUtil(MessageSource messageSource) {
    private static final Logger logger = LoggerFactory.getLogger(CommonUtil.class);
    public Response success() {return new Response(getSuccessBodyData(), getSuccessBodyDataHttp());}
    public BodyData getSuccessBodyData() {
        return new BodyData(getMessageByCode(Constants.SUCCESS_MESSAGE), Constants.SUCCESS_CODE);
    }
    public BodyDataHttp getSuccessBodyDataHttp() {
        return new BodyDataHttp(HttpStatus.OK.value(), getMessageByCode(Constants.HTTP_SUCCESS_MESSAGE));
    }
    public String getMessageByCode(String message){
        return messageSource.getMessage(message, null, LocaleContextHolder.getLocale());
    }
}

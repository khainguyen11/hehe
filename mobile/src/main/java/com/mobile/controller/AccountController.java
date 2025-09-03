package com.mobile.controller;

import com.common.model.Response;
import com.common.util.CommonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {
    private final Logger logger = LoggerFactory.getLogger(AccountController.class);
    private final CommonUtil commonUtil;

    public AccountController(CommonUtil commonUtil){
        this.commonUtil = commonUtil;
    }



    @PostMapping("/login")
    public Set<Map<String, >> login() {
        return {
            code: 200,
        };
    }
}

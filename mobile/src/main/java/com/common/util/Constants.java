package com.common.util;

public class Constants {
    public static final String ADMIN = "ADMIN";
    public static final String MONITORING = "MONITORING";

    public static final String UUUU_MM_DD = "uuuu-MM-dd";
    public static final String UUUUMMDD = "uuuuMMdd";
    public static final String DDMMUUUU = "ddMMuuuu";
    public static final String UUUU_MM_DD_HH_MM_SS = "uuuu-MM-dd HH:mm:ss";

    public static final int MAX_INSERT_ROWS = 10_000;
    public static final String SUCCESS_CODE = "000";
    public static final String SUCCESS_MESSAGE = "success";
    public static final String HTTP_SUCCESS_MESSAGE = "ok";

    public static final String UNKNOWN_EXCEPTION_CODE = "001";
    public static final String UNKNOWN_EXCEPTION_MESSAGE = "unknown.exception";

    public static final String VALIDATION_FAILED_CODE = "002";
    public static final String VALIDATION_FAILED_MESSAGE = "validate.failed";

    public static final String DATA_DUPLICATION_CODE = "003";

    public static final String UNAUTHORIZED_CODE = "004";
    public static final String UNAUTHORIZED_MESSAGE = "unauthorized";

    public static final String ACCESS_DENIED_CODE = "005";
    public static final String ACCESS_DENIED_MESSAGE = "accessdenied";

    public static final String BEARER_AUTH = "bearerAuth";
    public static final String JWT_TOKEN = "JWT";
    public static final String BEARER_SCHEME ="bearer";

    public static final String INVALID_URL_CODE = "100";
    public static final String INVALID_URL_MESSAGE = "invalid.url";

    public static final String INVALID_SUSPECT_URL_ID_CODE = "101";
    public static final String INVALID_SUSPECT_URL_ID_MESSAGE = "invalid.suspectUrlId";


    public static final String SUSPECT_URL_NOT_FOUND_CODE = "102";
    public static final String SUSPECT_URL_NOT_FOUND_MESSAGE = "url.notFound";

    public static final String INVALID_COMMAND_CODE = "200";
    public static final String INVALID_COMMAND_MESSAGE = "invalid.command";


    public static final String CODE_EXCESS_LIMIT = "201";
    public static final String INVALID_START_VALUE_CODE = "202";
    public static final String INVALID_START_VALUE_MESSAGE = "invalid.start";

    public static final String INVALID_LENGTH_VALUE_CODE = "203";
    public static final String INVALID_LENGTH_VALUE_MESSAGE = "invalid.length";

    public static final String EXCESS_MAX_LIMIT_CODE = "204";
    public static final String EXCESS_MAX_LIMIT_MESSAGE = "invalid.excessInsertRow";

    public static final int UNKNOWN_EXCEPTION_STATUS = 800;

    public static final int DATA_NOT_FOUND_STATUS = 801;
    public static final String DATA_NOT_FOUND_MESSAGE = "data.notFound";
    public static final String DATA_EXISTED_MESSAGE = "data.existed";

    public static final int VALIDATE_ERROR_STATUS = 802;
    public static final String VALIDATE_ERROR_MESSAGE = "validate.error";

    public static final int DATA_DUPLICATION_STATUS = 803;
    public static final String DATA_DUPLICATION_MESSAGE = "data.duplication";

    public static final int DATA_NOT_MATCH_STATUS = 804;

    public static final int DATA_EXISTED_STATUS = 805;


    public static final String DEFAULT_PASS_PHASE = "thuthithuchulamsaoem";
    public static final String DEFAULT_PASS_SALT = "2346d6fdfb81bfa3";

    public static final String PASSWORD_REGEX = "^(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[!@#$%^&*+=-])[a-zA-Z0-9!@#$%^&*+=-]{8,20}$";

    //Admin error codes
    public static final String INVALID_PASSWORD = "A001";
    public static final String INVALID_ACCOUNT_ID = "A002";
    public static final String ACCOUNT_NOT_FOUND = "A003";
    public static final String ACCOUNT_DATA_NOT_MATCH = "A004";

    public static final String ACCOUNT_EXISTED = "A005";
    public static final String INVALID_ACCOUNT_NAME = "A006";
    public static final String INVALID_ACCOUNT_TYPE = "A007";

    //Point error codes, message
    public static final String INVALID_DTLD_MIN_MESSAGE = "invalid.dtld.min";
    public static final String INVALID_DTLD_MIN_CODE = "P001";
    public static final String INVALID_DOMAIN_CREATED_MIN_MESSAGE = "invalid.domainCreated.min";
    public static final String INVALID_DOMAIN_CREATED_MIN_CODE = "P002";
    public static final String INVALID_DOMAIN_SCORE_NUM_MIN_MESSAGE = "invalid.domainScoreNum.min";
    public static final String INVALID_DOMAIN_SCORE_NUM_MIN_CODE = "P003";
    public static final String INVALID_MAPPED_IP_SCORE_MIN_MESSAGE = "invalid.mappedIpScore.min";
    public static final String INVALID_MAPPED_IP_SCORE_MIN_CODE = "P004";
    public static final String INVALID_MAPPED_IP_COUNTRY_MIN_MESSAGE = "invalid.mappedIpCountry.min";
    public static final String INVALID_MAPPED_IP_COUNTRY_MIN_CODE = "P005";
    public static final String INVALID_DGA_SCORE_MIN_MESSAGE = "invalid.dgaScore.min";
    public static final String INVALID_DGA_SCORE_MIN_CODE = "P006";
    public static final String INVALID_OVERLONG_DOMAIN_MIN_MESSAGE = "invalid.overlongDomain.min";
    public static final String INVALID_OVERLONG_DOMAIN_MIN_CODE = "P007";
    public static final String INVALID_PHISHING_RECORD_MIN_MESSAGE = "invalid.phishingRecord.min";
    public static final String INVALID_PHISHING_RECORD_MIN_CODE = "P008";
    public static final String INVALID_URL_PHISHING_PROB_MIN_MESSAGE = "invalid.urlPhishingProb.min";
    public static final String INVALID_URL_PHISHING_PROB_MIN_CODE = "P009";
    public static final String INVALID_SPF1_MIN_MESSAGE = "invalid.spf1.min";
    public static final String INVALID_SPF1_MIN_CODE = "P010";
    public static final String INVALID_FAKE_HTTPS_URL_MIN_MESSAGE = "invalid.fakeHttpsUrl.min";
    public static final String INVALID_FAKE_HTTPS_URL_MIN_CODE = "P011";
    public static final String INVALID_FAKE_SSL_MIN_MESSAGE = "invalid.fakeSsl.min";
    public static final String INVALID_FAKE_SSL_MIN_CODE = "P012";
    public static final String INVALID_FAKE_DOMAIN_MIN_MESSAGE = "invalid.fakeDomain.min";
    public static final String INVALID_FAKE_DOMAIN_MIN_CODE = "P013";
    public static final String INVALID_DOMAIN_SIMILARITY_MIN_MESSAGE = "invalid.domainSimilarity.min";
    public static final String INVALID_DOMAIN_SIMILARITY_MIN_CODE = "P014";
    public static final String INVALID_CONTENT_LINK_MIN_MESSAGE = "invalid.contentLink.min";
    public static final String INVALID_CONTENT_LINK_MIN_CODE = "P015";

    public static final String INVALID_DTLD_MAX_MESSAGE = "invalid.dtld.max";
    public static final String INVALID_DTLD_MAX_CODE = "P016";
    public static final String INVALID_DOMAIN_CREATED_MAX_MESSAGE = "invalid.domainCreated.max";
    public static final String INVALID_DOMAIN_CREATED_MAX_CODE = "P017";
    public static final String INVALID_DOMAIN_SCORE_NUM_MAX_MESSAGE = "invalid.domainScoreNum.max";
    public static final String INVALID_DOMAIN_SCORE_NUM_MAX_CODE = "P018";
    public static final String INVALID_MAPPED_IP_SCORE_MAX_MESSAGE = "invalid.mappedIpScore.max";
    public static final String INVALID_MAPPED_IP_SCORE_MAX_CODE = "P019";
    public static final String INVALID_MAPPED_IP_COUNTRY_MAX_MESSAGE = "invalid.mappedIpCountry.max";
    public static final String INVALID_MAPPED_IP_COUNTRY_MAX_CODE = "P020";
    public static final String INVALID_DGA_SCORE_MAX_MESSAGE = "invalid.dgaScore.max";
    public static final String INVALID_DGA_SCORE_MAX_CODE = "P021";
    public static final String INVALID_OVERLONG_DOMAIN_MAX_MESSAGE = "invalid.overlongDomain.max";
    public static final String INVALID_OVERLONG_DOMAIN_MAX_CODE = "P022";
    public static final String INVALID_PHISHING_RECORD_MAX_MESSAGE = "invalid.phishingRecord.max";
    public static final String INVALID_PHISHING_RECORD_MAX_CODE = "P023";
    public static final String INVALID_URL_PHISHING_PROB_MAX_MESSAGE = "invalid.urlPhishingProb.max";
    public static final String INVALID_URL_PHISHING_PROB_MAX_CODE = "P024";
    public static final String INVALID_SPF1_MAX_MESSAGE = "invalid.spf1.max";
    public static final String INVALID_SPF1_MAX_CODE = "P025";
    public static final String INVALID_FAKE_HTTPS_URL_MAX_MESSAGE = "invalid.fakeHttpsUrl.max";
    public static final String INVALID_FAKE_HTTPS_URL_MAX_CODE = "P026";
    public static final String INVALID_FAKE_SSL_MAX_MESSAGE = "invalid.fakeSsl.max";
    public static final String INVALID_FAKE_SSL_MAX_CODE = "P027";
    public static final String INVALID_FAKE_DOMAIN_MAX_MESSAGE = "invalid.fakeDomain.max";
    public static final String INVALID_FAKE_DOMAIN_MAX_CODE = "P028";
    public static final String INVALID_DOMAIN_SIMILARITY_MAX_MESSAGE = "invalid.domainSimilarity.max";
    public static final String INVALID_DOMAIN_SIMILARITY_MAX_CODE = "P029";
    public static final String INVALID_CONTENT_LINK_MAX_MESSAGE = "invalid.contentLink.max";
    public static final String INVALID_CONTENT_LINK_MAX_CODE = "P030";
    public static final String INVALID_SAFE_MIN_MESSAGE = "invalid.safe.min";
    public static final String INVALID_SAFE_MIN_CODE = "P031";
    public static final String INVALID_SAFE_MAX_MESSAGE = "invalid.safe.max";
    public static final String INVALID_SAFE_MAX_CODE = "P032";
    public static final String INVALID_WARNING_MIN_MESSAGE = "invalid.warning.min";
    public static final String INVALID_WARNING_MIN_CODE = "P033";
    public static final String INVALID_WARNING_MAX_MESSAGE = "invalid.warning.max";
    public static final String INVALID_WARNING_MAX_CODE = "P034";
    public static final String INVALID_AI_DETECTION_MIN_CODE = "P035";
    public static final String INVALID_DETECTION_MAX_CODE = "P036";

    public static final String INVALID_SAFE_AI_MIN_MESSAGE = "invalid.safeAI.min";
    public static final String INVALID_SAFE_AI_MIN_CODE = "P037";
    public static final String INVALID_SAFE_AI_MAX_MESSAGE = "invalid.safeAI.max";
    public static final String INVALID_SAFE_AI_MAX_CODE = "P038";

    public static final String INVALID_DAYS_THRESHOLD_MIN_MESSAGE = "invalid.daysThreshold.min";
    public static final String INVALID_DAYS_THRESHOLD_MIN_CODE = "P041";
    public static final String INVALID_IS_WHO_WHO_CONNECTED_MIN_MESSAGE = "invalid.isWhoWhoConnected.min";
    public static final String INVALID_IS_WHO_WHO_CONNECTED_MIN_CODE = "P042";
    public static final String INVALID_IS_WHO_WHO_CONNECTED_MAX_MESSAGE = "invalid.isWhoWhoConnected.max";
    public static final String INVALID_IS_WHO_WHO_CONNECTED_MAX_CODE = "P043";

    public static final String INVALID_SPAM_MIN_MESSAGE = "invalid.spam.min";
    public static final String INVALID_SPAM_MIN_CODE = "P045";
    public static final String INVALID_SPAM_MAX_MESSAGE = "invalid.spam.max";
    public static final String INVALID_SPAM_MAX_CODE = "P046";
    public static final String INVALID_SMISHING_MIN_MESSAGE = "invalid.smishing.min";
    public static final String INVALID_SMISHING_MIN_CODE = "P047";
    public static final String INVALID_SMISHING_MAX_MESSAGE = "invalid.smishing.max";
    public static final String INVALID_SMISHING_MAX_CODE = "P048";
    public static final String INVALID_NORMAL_MIN_MESSAGE = "invalid.normal.min";
    public static final String INVALID_NORMAL_MIN_CODE = "P049";
    public static final String INVALID_NORMAL_MAX_MESSAGE = "invalid.normal.max";
    public static final String INVALID_NORMAL_MAX_CODE = "P050";





    public static final String INVALID_URL_REGEX = "[^.].*\\..+";
}

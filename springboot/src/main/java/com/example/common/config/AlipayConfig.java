package com.example.common.config;


import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;

/**

 * @Version 1.0
 **/

public class AlipayConfig {

    /**
     * 支付宝网关
     */
    private static final String PAY_GATEWAY = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";


    /**
     * 支付宝 APPID
     */
    public static final String APPID = "9021000122680968";

    /**
     * 应用私钥
     */
    public static final String APP_PRI_KEY = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDQG42+oInogNpwdCnHUpuYrraAWSiyk7OxzEF6zG5njKm/5WdSbfdF1Y29UYufNBYntuZ7tdSlDp1XaantwhfruNpx9fUKfaQA5odC+Jo4+HZ8EjsJS7K0FYvI5VR7SxLK+QUnnrRVXC/BAzKo5mzrgS7WOSpegUcG2c2OAf1ENHDPy3gWqmRd9j/oW8fq+ivfdk4rKDES+M91f3ohNXtqkyTEStsnzJ+70rl5/I/W9U1W2DOmvZEr4pMB/hRQKrJTyNpyjE+o9VN44JUA7GXqrjNIZNoX5hZMKF/S5148ngcDmA3cAKB6Je7/h9k20Uk6cx3mQ4cwbTS/K6ItkaqzAgMBAAECggEAWaH0fA1jOJv++X5e3DXNRIbDniZIrBmHxOWHsl9Ikhr4peklhlBMt2xSXx83NrvVaweQ3+miC/FufU7KXNhDO0jj9T+NahZRQ/4GdibjLfR9+9RSTx+meX/qM/3qVCwyjO+Sc80cOMO64bQB5tNQSGLcjHIUuJ2PvPikWyyqK+xum2hsBk94zLf8cCCC4ETuLdRLdbXubO+Wz0Yr9EKRLqK03z6ddAYv7PuW7FLAVSw37r48CBG9wzFjVhhSCxz3XO1CYmiFzld8qr+LZzsdLn/0D3ZADMZS/eI7gYfjH/ZQB3NWf4L/NFlcIOZqGhD+ArPxmp6k179hvDJyC43omQKBgQD9BP/yF/FyOTkAhUUQbSOAbs/gd6lVlkyRNMU9EvRDU3OPTj0JLt33alMoRrBMku0BA6TTicB68W/h6NZfc4QIfpEJxvU9P2AlAE4mvAA94IlmXLUUexmwrDwZn49Z/63LDGKJefnwOme6u5mkbXha2TLlvyzx9CsKQLM9rrFCDwKBgQDSjx5ZhXz6fE46f2dVgizqOqyaJA0sDRMXeT9rZ7W85ATJ1kQe+7zppKjOaPty9kj9HSMLKsj+fpWj45FKVrS8FNMdkngLNm3WtHbElYaoZG1+weRu0ZsSLQfXaWleivCUNl+lBllNt3ZMVT98SzgnZsrp8VdTIB+Ui6fLtrLhHQKBgQD3D/zEbvDK8mlgwsGPqqJx9MJzkyT8d8jIOVknq+xsGX7LvkAHSYZg46fTukLIYueeh+pYzTfwVPVFCNDbX7bbfIsvmuE5Lzs4pjWpyQYLZceE9p2zJAkP5P7CnnWiEfGoRa2qRDr0gnNreWgrkOFnBJOYl7bRg/TLDCZ54q0frQKBgQCVwZ0AZuTg8xBgosTIGHIBlgG1D/ceYZ42j9H/fh/QXQza0T5aGwnd03MMe7Z7qZd4DwUhqCiUeUvM6MopaUnai6Ur30TqFKhCkM/4ObEwi10lTpo+B26Xmtd86kg7Ke66O4IDSWSy1c2ZtPgWWxlxTLb9dN17DdnoOPv689J+MQKBgAbfW6rP14bxIRrT4bE8yNNJQ55Ro5eAKN7SGfp1dB7QBWPBHOcU10urizsQBhNMK3tEQFvrlKcbECsGy+sHb8afzmBBtm8dJvyzZuLoQvmarzxO7I/xCHDwqAB9HR6vpORYwD+2QZHsgXP2XsDlm9hrnRsWhpzPc4Q+jdmAcvkY";
    /**
     * 应用公钥
     */
    public static final String APP_PUB_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0BuNvqCJ6IDacHQpx1KbmK62gFkospOzscxBesxuZ4ypv+VnUm33RdWNvVGLnzQWJ7bme7XUpQ6dV2mp7cIX67jacfX1Cn2kAOaHQviaOPh2fBI7CUuytBWLyOVUe0sSyvkFJ560VVwvwQMyqOZs64Eu1jkqXoFHBtnNjgH9RDRwz8t4FqpkXfY/6FvH6vor33ZOKygxEvjPdX96ITV7apMkxErbJ8yfu9K5efyP1vVNVtgzpr2RK+KTAf4UUCqyU8jacoxPqPVTeOCVAOxl6q4zSGTaF+YWTChf0udePJ4HA5gN3ACgeiXu/4fZNtFJOnMd5kOHMG00vyuiLZGqswIDAQAB";
    /**
     * 支付宝公钥
     */
    public static final String ALIPAY_PUB_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAzKiy7myrp7v240VzBtQV5wia5UMoAli0S2RlMzEvPGU7XVxjrvLK8NNMpZhk6mpaKneSXF9ZTZDDLZ30jvCiip9AYC5mYtTsIsgOg7D/YOf+KyWTI5IATn3l/Eqw5oKz3h4lKkVssvr2fP7PlgHVlnabUk+3wqwNCWy8sNnbbLCLcEqjoY1mlmtruf881YL1Lkb2MM7dqv6Ll9dI+H/iHgBSIymnVLFpmbcdXUKAqP1H+uIPEbwyBJLSYGTBVyB2uWmN+M5oqp377xkd8ucrMqzUSQrt8a0N5mQl2q2aQgoZm+98igbWQdASeNxuGuswEjEGGRSHhMV4uMRFICMpcQIDAQAB";
    /**
     * 签名类型
     */
    public static final String SIGN_TYPE = "RSA2";


    /**
     * 字符编码
     */
    public static final String CHARSET = "UTF-8";

    /**
     * 返回参数格式
     */
    public static final String FORMAT = "json";


    private AlipayConfig() {

    }

    private volatile static AlipayClient instance = null;

    /**
     * 单例模式获取, 双重锁校验
     *
     * @return
     */
    public static AlipayClient getInstance() {

        if (instance == null) {
            synchronized (AlipayConfig.class) {
                if (instance == null) {
                    instance = new DefaultAlipayClient(PAY_GATEWAY, APPID, APP_PRI_KEY, FORMAT, CHARSET,
                            ALIPAY_PUB_KEY, SIGN_TYPE);
                }
            }
        }
        return instance;
    }

}

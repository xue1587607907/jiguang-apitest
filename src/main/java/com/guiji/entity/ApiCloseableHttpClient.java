package com.guiji.entity;

import lombok.Data;
import org.apache.http.client.CookieStore;
import org.apache.http.impl.client.CloseableHttpClient;

@Data
public class ApiCloseableHttpClient {

    private CloseableHttpClient client;
    private CookieStore cookieStore;
}

package com.guiji.entity;

import lombok.Data;
import org.apache.http.Header;

@Data
public class HttpResult {
    private int code;
    private String msg;
    private Header[] headers;
}

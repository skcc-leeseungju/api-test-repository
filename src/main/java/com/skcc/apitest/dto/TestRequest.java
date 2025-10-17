package com.skcc.apitest.dto;

import lombok.Data;

@Data
public class TestRequest {
    private String conversationId;
    private String type;
    private String result;
}

package com.example.b2.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

//bao ben api ve client
//goi phuong thuc hanh dong API thi tra ve dau
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ApiDataResponse <T>{
    private boolean success;
    private String message;
    private T data;//neu ma sucess that bai thi dât chua eror
    private HttpStatus httpStatus;//ma trang thai dieu huong hanh dong xu ly
}

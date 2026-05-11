package com.example.chatmind.model.common;

import lombok.Getter;
import lombok.AllArgsConstructor;

/**
 * 统一 API 响应封装类，用于规范后端接口的返回格式。
 *
 * @param <T> 响应数据的类型
 */
@Getter
public class ApiResponse<T>{

    private int code;
    private String message;
    private T data;

    private ApiResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<T>(ApiCode.SUCCESS.code, "success", data);
    }

    public static <T> ApiResponse<T> success() {
        return new ApiResponse<T>(ApiCode.SUCCESS.code, "success", null);
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<T>(ApiCode.SUCCESS.code, message, data);
    }

    public static <T> ApiResponse<T> error(ApiCode code, String message){
        return new ApiResponse<T>(code.getCode(), message, null);
    }

    public static <T> ApiResponse<T> error(String message){
        return new ApiResponse<T>(ApiCode.ERROR.getCode(), message, null);
    }

    /**
     * 标准业务状态码枚举。
     */
    @Getter
    @AllArgsConstructor
    public enum ApiCode {
        SUCCESS(200, "success"),
        ERROR(500, "error");

        private final int code;
        private final String message;

        /**
         * 根据状态码数值查找对应的枚举值。
         *
         * @param code 状态码数值
         * @return 对应的枚举值
         * @throws IllegalArgumentException 如果找不到匹配的枚举值
         */
        public static ApiCode fromCode(int code) {
            for (ApiCode value : values()) {
                if (value.code == code) {
                    return value;
                }
            }
            throw new IllegalArgumentException("Invalid Api Code: " + code);
        }
    }
}

package com.example.demo.api;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BlogRequest {
    @NotBlank(message = "タイトルを入力してください")
    private String title;

    @NotBlank(message = "本文を入力してください")
    private String body;
}

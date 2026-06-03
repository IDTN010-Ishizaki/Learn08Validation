package com.example.demo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BlogForm {
    @NotBlank(message = "タイトルを入力してください")
    private String title;

    @NotBlank(message = "本文を入力してください")
    private String body;
}

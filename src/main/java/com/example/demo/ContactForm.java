package com.example.demo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ContactForm {
    @NotBlank(message = "空白は許可されていません")
    private String name;

    @NotBlank
    @Email(message = "電子メールとして有効な形式にしてください")
    private String email;

    @NotBlank
    @Size(min = 10, max = 30, message = "お問い合わせ内容は10文字以上30文字以下にしてください")
    private String details;
}

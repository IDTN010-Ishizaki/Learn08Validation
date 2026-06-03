package com.example.demo;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeForm {
    @NotBlank(message = "名前は必須です")
    private String name;

    @NotBlank(message = "従業員IDは必須です")
    @Size(min = 1, max = 10, message = "1文字以上10文字以下で入力してください")
    private String employeeId;

    @NotBlank(message = "メールアドレスは必須です")
    @Email(message = "無効なメールアドレスです")
    private String email;

    @NotNull(message = "年齢は必須です")
    @Min(value = 18, message = "18歳以上を入力してください")
    private Integer age;

    @NotNull(message = "誕生日は必須です")
    @Past(message = "過去の日付を入力してください")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birth;
}

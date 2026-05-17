package com.example.board.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
public class BoardCreateRequestDto {

    private String title;
    private String content;
    private String email;

    // MultipartFile: Spring에서 업로드된 파일을 다루는 객체
    // List로 선언해서 여러 파일을 한번에 받을 수 있음
    private List<MultipartFile> files;
}

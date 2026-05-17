package com.example.board.controller;

import com.example.board.dto.BoardCreateRequestDto;
import com.example.board.entity.Board;
import com.example.board.service.BoardService;
import com.example.board.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

// @RestController: @Controller + @ResponseBody
// @Controller만 쓰면 View를 반환하려고 함.
// @RestController는 메서드의 반환값을 JSON/텍스트로 바로 응답함.
@RestController
@RequiredArgsConstructor
@Slf4j
public class BoardController {

    private final BoardService boardService;
    private final MailService mailService;

    // multipart/form-data 형식으로 파일 + 텍스트를 함께받음
    // @ModelAttribute: multipart/form-data를 DTO로 바인딩
    //   - @RequestBody는 JSON만 파싱 가능
    //   - 파일 업로드는 반드시 @ModelAttribute 사용
    // throws IOException: 파일 저장 중 입출력 오류 발생 가능성 선언
    @PostMapping("/api/board")
    public ResponseEntity<String> createBoard(@ModelAttribute BoardCreateRequestDto requestDto) throws IOException {
        // 게시글 + 첨부파일 DB 저장
        Board board = boardService.saveBoard(requestDto);

        // 메일 발송 + 이력 저장
        mailService.sendMail(board, requestDto.getEmail());

        // 완료 메세지 반환
        return ResponseEntity.ok("게시글 등록 완료");
    }

}

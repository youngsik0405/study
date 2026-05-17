package com.example.board.service;

import com.example.board.dto.BoardCreateRequestDto;
import com.example.board.dto.FileRequestDto;
import com.example.board.entity.Attachment;
import com.example.board.entity.Board;
import com.example.board.repository.AttachmentRepository;
import com.example.board.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;
    private final AttachmentRepository attachmentRepository;

    @Transactional
    public Board saveBoard(BoardCreateRequestDto requestDto) throws IOException {
        // 게시글 엔티티 생성 후 DB 저장
        Board board = new Board(requestDto.getTitle(), requestDto.getContent());
        Board saveBoard = boardRepository.save(board);

        // 첨부파일 저장
        if (requestDto.getFiles() != null) {
            for (MultipartFile file : requestDto.getFiles()) {
                // 빈 파일이면 건너뜀 (파일 선택 안하고 추가 버튼 누른 경우)
                if (file.isEmpty()) continue;

                // 파일 저장 디렉토리
                String uploadDir = "uploads/";
                // 원본 파일명 추출
                String fileName = file.getOriginalFilename();
                // 저장할 전체 경로 생성
                Path filePath = Paths.get(uploadDir + fileName);

                // 디렉토리가 없으면 자동 생성
                Files.createDirectories(filePath.getParent());
                // 실제 파일을 디스크에 저장
                Files.write(filePath, file.getBytes());

                // DB에 경로 저장
                Attachment attachment = new Attachment(
                        saveBoard.getId(),
                        fileName,
                        "/" + uploadDir + fileName
                );
                attachmentRepository.save(attachment);
            }
        }
        return saveBoard;
    }
}

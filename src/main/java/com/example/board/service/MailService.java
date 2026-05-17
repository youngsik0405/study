package com.example.board.service;

import com.example.board.entity.Board;
import com.example.board.entity.MailHistory;
import com.example.board.repository.MailHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailService {

    private final MailHistoryRepository mailHistoryRepository;
    private final JavaMailSender mailSender;

    public void sendMail(Board board, String email) {
        boolean success = false;
        String failReason = null;

        log.info("메일 발송 시작 boardId={}, email={}", board.getId(), email);

        try {
            // SimpleMailMessage: 텍스트 전용 메일 객체
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("게시글이 등록되었습니다.");
            message.setText("제목: " + board.getTitle());
            mailSender.send(message);  // SMTP 서버로 발송

            success = true;
            log.info("메일 발송 완료 boardId={}, recipient={}", board.getId(), email);
        } catch (MailException e) {
            // 발송 실패 여부를 이력에 기록
            success = false;
            failReason = e.getMessage();
            log.error("메일 발송 실패 boardId={}", board.getId(), e);
        }

        // 발송 성공/실패 여부 모두 이력으로 저장
        saveHistory(board.getId(), email, success, failReason);
    }

    @Transactional
    public void saveHistory(Long boardId, String email, boolean success, String failReason) {
        MailHistory history = new MailHistory(boardId, email, success, failReason);
        mailHistoryRepository.save(history);
    }
}

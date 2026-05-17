package com.example.board.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "mail_history")
public class MailHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "board_id")
    private Long boardId;

    @Column(name = "email")
    private String email;

    @Column(name = "success")
    private boolean success;

    @Column(name = "fail_reason")
    private String failReason;

    public MailHistory(Long boardId, String email, Boolean success, String failReason) {
        this.boardId = boardId;
        this.email = email;
        this.success = success;
        this.failReason = failReason;
    }

}

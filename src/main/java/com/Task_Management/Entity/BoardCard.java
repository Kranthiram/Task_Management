package com.Task_Management.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "board_cards",
    indexes = {
        @Index(columnList = "board_id,position")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long issueId;

    @Column(nullable = false)
    private Long boardId;

    @Column(nullable = false)
    private Integer position;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "column_id", nullable = false)
    private BoardColumn boardColum;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIssueId() {
        return issueId;
    }

    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }

    public Long getBoardId() {
        return boardId;
    }

    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public BoardColumn getBoardColum() {
        return boardColum;
    }

    public void setBoardColum(BoardColumn boardColum) {
        this.boardColum = boardColum;
    }
}
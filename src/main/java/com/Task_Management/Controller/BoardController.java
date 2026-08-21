package com.Task_Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Task_Management.Entity.Board;
import com.Task_Management.Entity.BoardCard;
import com.Task_Management.Entity.BoardColumn;
import com.Task_Management.Service.BoardService;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    @Autowired
    private BoardService boardService;

    @PostMapping
    public ResponseEntity<Board> createBoard(
            @RequestBody Board board) {

        return ResponseEntity.ok(
                boardService.createBoard(board));
    }


    @GetMapping
    public ResponseEntity<List<Board>> getAllBoards() {

        return ResponseEntity.ok(
                boardService.getAllBoard());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Board> getBoardById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                boardService.getBoardById(id));
    }


    @GetMapping("/project/{projectKey}")
    public ResponseEntity<Board> getBoardByProjectKey(
            @PathVariable String projectKey) {

        return ResponseEntity.ok(
                boardService.getBoardByProjectKey(projectKey));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Board> updateBoard(
            @PathVariable Long id,
            @RequestBody Board board) {

        return ResponseEntity.ok(
                boardService.updateBoard(id, board));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBoard(
            @PathVariable Long id) {

        boardService.deleteBoard(id);

        return ResponseEntity.ok(
                "Board deleted successfully");
    }



    @PostMapping("/{boardId}/columns")
    public ResponseEntity<BoardColumn> createColumn(
            @PathVariable Long boardId,
            @RequestBody BoardColumn column) {

        return ResponseEntity.ok(
                boardService.createColumn(
                        boardId,
                        column));
    }


    @GetMapping("/{boardId}/columns")
    public ResponseEntity<List<BoardColumn>> getColumns(
            @PathVariable Long boardId) {

        return ResponseEntity.ok(
                boardService.getColumns(boardId));
    }


    @GetMapping("/columns/{columnId}")
    public ResponseEntity<BoardColumn> getColumnById(
            @PathVariable Long columnId) {

        return ResponseEntity.ok(
                boardService.getColumnById(columnId));
    }


    @PutMapping("/columns/{columnId}")
    public ResponseEntity<BoardColumn> updateColumn(
            @PathVariable Long columnId,
            @RequestBody BoardColumn column) {

        return ResponseEntity.ok(
                boardService.updateColumn(
                        columnId,
                        column));
    }


    @DeleteMapping("/columns/{columnId}")
    public ResponseEntity<String> deleteColumn(
            @PathVariable Long columnId) {

        boardService.deleteColumn(columnId);

        return ResponseEntity.ok(
                "Column deleted successfully");
    }



    @PostMapping("/{boardId}/columns/{columnId}/issues/{issueId}")
    public ResponseEntity<BoardCard> addIssueToBoard(
            @PathVariable Long boardId,
            @PathVariable Long columnId,
            @PathVariable Long issueId) {

        return ResponseEntity.ok(
                boardService.addIssueToBoard(
                        boardId,
                        columnId,
                        issueId));
    }


    @GetMapping("/{boardId}/columns/{columnId}/cards")
    public ResponseEntity<List<BoardCard>> getCardsForColumn(
            @PathVariable Long boardId,
            @PathVariable Long columnId) {

        return ResponseEntity.ok(
                boardService.getCardsForColumn(
                        boardId,
                        columnId));
    }


    @GetMapping("/cards/{cardId}")
    public ResponseEntity<BoardCard> getCardById(
            @PathVariable Long cardId) {

        return ResponseEntity.ok(
                boardService.getCardById(cardId));
    }


    @PutMapping("/{boardId}/cards/{cardId}/move")
    public ResponseEntity<String> moveCard(
            @PathVariable Long boardId,
            @PathVariable Long cardId,
            @RequestParam Long columnId,
            @RequestParam int position,
            @RequestParam String performedBy) {

        boardService.moveCard(
                boardId,
                cardId,
                columnId,
                position,
                performedBy);

        return ResponseEntity.ok(
                "Card moved successfully");
    }


    @PutMapping("/{boardId}/columns/{columnId}/reorder")
    public ResponseEntity<String> reorderColumn(
            @PathVariable Long boardId,
            @PathVariable Long columnId,
            @RequestBody List<Long> orderedCardIds) {

        boardService.reorderColumn(
                boardId,
                columnId,
                orderedCardIds);

        return ResponseEntity.ok(
                "Column order updated successfully");
    }


    @DeleteMapping("/cards/{cardId}")
    public ResponseEntity<String> deleteCard(
            @PathVariable Long cardId) {

        boardService.deleteCard(cardId);

        return ResponseEntity.ok(
                "Card deleted successfully");
    }
}
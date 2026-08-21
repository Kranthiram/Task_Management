package com.Task_Management.Service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Board;
import com.Task_Management.Entity.BoardCard;
import com.Task_Management.Entity.BoardColumn;
import com.Task_Management.Entity.Issue;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Exception.BadRequestException;
import com.Task_Management.Exception.ConflictException;
import com.Task_Management.Exception.ResourceNotFoundException;
import com.Task_Management.Repository.BoardCardRepository;
import com.Task_Management.Repository.BoardColumnRepository;
import com.Task_Management.Repository.BoardRepository;
import com.Task_Management.Repository.IssueRepository;

import jakarta.transaction.Transactional;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepo;

    @Autowired
    private BoardColumnRepository boardColumnRepo;

    @Autowired
    private BoardCardRepository boardCardRepo;

    @Autowired
    private IssueRepository issueRepo;


    public Board createBoard(Board board) {

        if (board.getName() == null ||
            board.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Board name cannot be empty");
        }


        if (board.getProjectKey() == null ||
            board.getProjectKey().trim().isEmpty()) {

            throw new BadRequestException(
                    "Project key cannot be empty");
        }


        if (board.getBoardType() == null) {

            throw new BadRequestException(
                    "Board type is required");
        }


        if (boardRepo.findByProjectKey(
                board.getProjectKey()).isPresent()) {

            throw new ConflictException(
                    "Board already exists for this project key");
        }


        return boardRepo.save(board);
    }


    public List<Board> getAllBoard() {

        return boardRepo.findAll();
    }


    public Board getBoardById(Long id) {

        return boardRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Board not found with id: "
                                + id));
    }


    public Board getBoardByProjectKey(
            String projectKey) {

        return boardRepo.findByProjectKey(projectKey)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Board not found with project key: "
                                + projectKey));
    }


    public Board updateBoard(
            Long id,
            Board updatedBoard) {

        Board board = getBoardById(id);


        if (updatedBoard.getName() == null ||
            updatedBoard.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Board name cannot be empty");
        }


        board.setName(
                updatedBoard.getName());


        if (updatedBoard.getBoardType() != null) {

            board.setBoardType(
                    updatedBoard.getBoardType());
        }


        return boardRepo.save(board);
    }


    @Transactional
    public void deleteBoard(Long id) {

        Board board = getBoardById(id);


        List<BoardColumn> columns =
                boardColumnRepo
                        .findByBoardIdOrderByPosition(id);


        for (BoardColumn column : columns) {

            List<BoardCard> cards =
                    boardCardRepo
                    .findByBoardIdAndBoardColumIdOrderByPosition(
                            id,
                            column.getId());

            boardCardRepo.deleteAll(cards);
        }


        boardRepo.delete(board);
    }


    public BoardColumn createColumn(
            Long boardId,
            BoardColumn column) {

        Board board = getBoardById(boardId);


        if (column.getName() == null ||
            column.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Column name cannot be empty");
        }


        if (column.getIssueStatus() == null) {

            throw new BadRequestException(
                    "Issue status is required");
        }


        List<BoardColumn> existing =
                boardColumnRepo
                        .findByBoardIdOrderByPosition(
                                boardId);


        int position = existing.size();


        column.setBoard(board);
        column.setPosition(position);


        return boardColumnRepo.save(column);
    }


    public List<BoardColumn> getColumns(
            Long boardId) {

        getBoardById(boardId);

        return boardColumnRepo
                .findByBoardIdOrderByPosition(
                        boardId);
    }


    public BoardColumn getColumnById(
            Long columnId) {

        return boardColumnRepo.findById(columnId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Column not found with id: "
                                + columnId));
    }


    public BoardColumn updateColumn(
            Long columnId,
            BoardColumn updatedColumn) {

        BoardColumn column =
                getColumnById(columnId);


        if (updatedColumn.getName() == null ||
            updatedColumn.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Column name cannot be empty");
        }


        column.setName(
                updatedColumn.getName());


        if (updatedColumn.getIssueStatus() != null) {

            column.setIssueStatus(
                    updatedColumn.getIssueStatus());
        }


        if (updatedColumn.getWiplimit() != null) {

            if (updatedColumn.getWiplimit() < 0) {

                throw new BadRequestException(
                        "WIP limit cannot be negative");
            }


            column.setWiplimit(
                    updatedColumn.getWiplimit());
        }


        return boardColumnRepo.save(column);
    }


    @Transactional
    public void deleteColumn(
            Long columnId) {

        BoardColumn column =
                getColumnById(columnId);


        List<BoardCard> cards =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        column.getBoard().getId(),
                        columnId);


        if (!cards.isEmpty()) {

            throw new ConflictException(
                    "Cannot delete column containing cards");
        }


        boardColumnRepo.delete(column);
    }

    @Transactional
    public BoardCard addIssueToBoard(
            Long boardId,
            Long columnId,
            Long issueId) {

        getBoardById(boardId);


        Issue issue = issueRepo.findById(issueId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Issue not found with id: "
                                + issueId));


        BoardColumn column =
                getColumnById(columnId);


        if (!Objects.equals(
                column.getBoard().getId(),
                boardId)) {

            throw new BadRequestException(
                    "Column does not belong to this board");
        }


        boardCardRepo.findByIssueId(issueId)
                .ifPresent(existing -> {

                    if (Objects.equals(
                            existing.getBoardId(),
                            boardId)) {

                        boardCardRepo.delete(existing);
                    }
                });


        checkWipLimit(
                boardId,
                columnId);


        List<BoardCard> existing =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        columnId);


        BoardCard card =
                new BoardCard();


        card.setBoardId(boardId);
        card.setIssueId(issue.getId());
        card.setBoardColum(column);
        card.setPosition(existing.size());


        return boardCardRepo.save(card);
    }


    public List<BoardCard> getCardsForColumn(
            Long boardId,
            Long columnId) {

        getBoardById(boardId);


        BoardColumn column =
                getColumnById(columnId);


        if (!Objects.equals(
                column.getBoard().getId(),
                boardId)) {

            throw new BadRequestException(
                    "Column does not belong to this board");
        }


        return boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        columnId);
    }


    public BoardCard getCardById(
            Long cardId) {

        return boardCardRepo.findById(cardId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Card not found with id: "
                                + cardId));
    }


    @Transactional
    public void moveCard(
            Long boardId,
            Long cardId,
            Long targetColumnId,
            int targetPosition,
            String performedBy) {

        BoardCard card =
                getCardById(cardId);


        if (!Objects.equals(
                card.getBoardId(),
                boardId)) {

            throw new BadRequestException(
                    "Card does not belong to this board");
        }


        BoardColumn fromColumn =
                card.getBoardColum();


        BoardColumn toColumn =
                getColumnById(targetColumnId);


        if (!Objects.equals(
                toColumn.getBoard().getId(),
                boardId)) {

            throw new BadRequestException(
                    "Target column does not belong to this board");
        }


        if (targetPosition < 0) {

            throw new BadRequestException(
                    "Position cannot be negative");
        }


        boolean sameColumn =
                Objects.equals(
                        fromColumn.getId(),
                        toColumn.getId());


        if (!sameColumn) {

            checkWipLimit(
                    boardId,
                    targetColumnId);
        }


        List<BoardCard> targetCards =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        targetColumnId);


        int maxPosition =
                sameColumn
                        ? targetCards.size() - 1
                        : targetCards.size();


        if (targetPosition > maxPosition) {

            targetPosition = maxPosition;
        }


        if (targetPosition < 0) {

            targetPosition = 0;
        }


        // Remove card from current column

        List<BoardCard> sourceCards =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        fromColumn.getId());


        sourceCards.removeIf(
                c -> Objects.equals(
                        c.getId(),
                        cardId));


        int position = 0;


        for (BoardCard sourceCard :
                sourceCards) {

            sourceCard.setPosition(
                    position++);

            boardCardRepo.save(
                    sourceCard);
        }


        // Refresh target cards

        targetCards =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        targetColumnId);


        targetCards.removeIf(
                c -> Objects.equals(
                        c.getId(),
                        cardId));


        if (targetPosition > targetCards.size()) {

            targetPosition =
                    targetCards.size();
        }


        targetCards.add(
                targetPosition,
                card);


        position = 0;


        for (BoardCard targetCard :
                targetCards) {

            targetCard.setPosition(
                    position++);

            targetCard.setBoardColum(
                    toColumn);

            boardCardRepo.save(
                    targetCard);
        }


        // Synchronize Issue status

        if (toColumn.getIssueStatus() != null) {

            issueRepo.findById(
                    card.getIssueId())
                    .ifPresent(issue -> {

                        issue.setIssueStatus(
                                toColumn.getIssueStatus());

                        issueRepo.save(issue);
                    });
        }
    }


    @Transactional
    public void reorderColumn(
            Long boardId,
            Long columnId,
            List<Long> orderedCardIds) {

        List<BoardCard> cards =
                getCardsForColumn(
                        boardId,
                        columnId);


        if (orderedCardIds == null) {

            throw new BadRequestException(
                    "Card order cannot be null");
        }


        if (cards.size() !=
                orderedCardIds.size()) {

            throw new BadRequestException(
                    "All cards must be included in reorder request");
        }


        for (int i = 0;
             i < orderedCardIds.size();
             i++) {

            Long cardId =
                    orderedCardIds.get(i);


            if (cardId == null) {

                throw new BadRequestException(
                        "Card ID cannot be null");
            }


            BoardCard card =
                    getCardById(cardId);


            if (!Objects.equals(
                    card.getBoardId(),
                    boardId)) {

                throw new BadRequestException(
                        "Card does not belong to this board");
            }


            if (!Objects.equals(
                    card.getBoardColum().getId(),
                    columnId)) {

                throw new BadRequestException(
                        "Card does not belong to this column");
            }


            card.setPosition(i);

            boardCardRepo.save(card);
        }
    }


    @Transactional
    public void deleteCard(
            Long cardId) {

        BoardCard card =
                getCardById(cardId);


        Long boardId =
                card.getBoardId();

        Long columnId =
                card.getBoardColum().getId();


        boardCardRepo.delete(card);


        List<BoardCard> remaining =
                boardCardRepo
                .findByBoardIdAndBoardColumIdOrderByPosition(
                        boardId,
                        columnId);


        for (int i = 0;
             i < remaining.size();
             i++) {

            remaining.get(i)
                    .setPosition(i);

            boardCardRepo.save(
                    remaining.get(i));
        }
    }


    private void checkWipLimit(
            Long boardId,
            Long columnId) {

        BoardColumn column =
                getColumnById(columnId);


        if (column.getWiplimit() == null ||
            column.getWiplimit() <= 0) {

            return;
        }


        long count =
                boardCardRepo
                .countByBoardIdAndBoardColumId(
                        boardId,
                        columnId);


        if (count >= column.getWiplimit()) {

            throw new ConflictException(
                    "WIP limit reached for column: "
                    + column.getName());
        }
    }
}
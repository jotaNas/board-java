package service;

import java.util.List;
import java.util.Scanner;

import model.Board;
import model.Coluna;
import model.TipoColuna;
import repository.BoardRepository;

public class BoardService {

    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public void criarBoard(Scanner scanner) {
        System.out.print("Digite o nome do novo board: ");
        String nome = scanner.nextLine();

        Board board = new Board(nome);

        board.getColunas().add(new Coluna("Entrada", 0, TipoColuna.INICIAL, board));
        board.getColunas().add(new Coluna("Em andamento", 1, TipoColuna.PENDENTE, board));
        board.getColunas().add(new Coluna("Finalizadas", 2, TipoColuna.FINAL, board));
        board.getColunas().add(new Coluna("Canceladas", 3, TipoColuna.CANCELAMENTO, board));

        boardRepository.save(board);
        System.out.println("Board criado com sucesso.");
    }

    public void listarBoards() {
        List<Board> boards = boardRepository.findAll();
        if (boards.isEmpty()) {
            System.out.println("Nenhum board cadastrado.");
        } else {
            boards.forEach(b -> System.out.println(b.getId() + " - " + b.getNome()));
        }
    }

    public void excluirBoard(Scanner scanner) {
        listarBoards();
        System.out.print("Digite o ID do board para excluir: ");
        Long id = Long.parseLong(scanner.nextLine());
        boardRepository.delete(id);
        System.out.println("Board excluído.");
    }
}




import java.util.Scanner;

import jakarta.persistence.*;
import repository.BoardRepository;
import service.BoardService;


public class MenuPrincipal {

    public static void main(String[] args) {
    	  EntityManagerFactory emf = Persistence.createEntityManagerFactory("taskBoardPU");
          EntityManager em = emf.createEntityManager();

          BoardRepository boardRepository = new BoardRepository(em);
          BoardService boardService = new BoardService(boardRepository);

          Scanner scanner = new Scanner(System.in);
          while (true) {
              System.out.println("\n1 - Criar novo board");
              System.out.println("2 - Listar boards");
              System.out.println("3 - Excluir board");
              System.out.println("4 - Sair");

              String opcao = scanner.nextLine();
              switch (opcao) {
              case "1":
                  boardService.criarBoard(scanner);
                  break;
              case "2":
                  boardService.listarBoards();
                  break;
              case "3":
                  boardService.excluirBoard(scanner);
                  break;
              case "4":
                  em.close();
                  emf.close();
                  return;
              default:
                  System.out.println("Opção inválida.");
                  break;
          }
          }}
}

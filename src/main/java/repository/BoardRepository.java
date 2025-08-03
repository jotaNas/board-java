package repository;

import jakarta.persistence.*;
import model.Board;

import java.util.List;

public class BoardRepository {

    private final EntityManager em;

    public BoardRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Board board) {
        em.getTransaction().begin();
        em.persist(board);
        em.getTransaction().commit();
    }

    public List<Board> findAll() {
        return em.createQuery("SELECT b FROM Board b", Board.class).getResultList();
    }

    public void delete(Long id) {
        em.getTransaction().begin();
        Board b = em.find(Board.class, id);
        if (b != null) em.remove(b);
        em.getTransaction().commit();
    }
}

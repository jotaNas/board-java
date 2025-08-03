package model;

import java.time.LocalDateTime;
import java.util.List;

class Card {
    Long id;
    String titulo;
    String descricao;
    LocalDateTime dataCriacao;
    boolean bloqueado;
    String motivoBloqueio;
    Coluna colunaAtual;
    Board board;
    List<HistoricoMovimentacao> historico;
    List<HistoricoBloqueio> bloqueios;
}


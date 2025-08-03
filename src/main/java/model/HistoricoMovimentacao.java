package model;

import java.time.LocalDateTime;

class HistoricoMovimentacao {
    Long id;
    Card card;
    Coluna coluna;
    LocalDateTime dataEntrada;
    LocalDateTime dataSaida;
}

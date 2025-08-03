package model;

import java.time.LocalDateTime;

class HistoricoBloqueio {
    Long id;
    Card card;
    LocalDateTime dataBloqueio;
    LocalDateTime dataDesbloqueio;
    String motivoBloqueio;
    String motivoDesbloqueio;
}
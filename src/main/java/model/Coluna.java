package model;

import jakarta.persistence.*;

@Entity
public class Coluna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int ordem;

    @Enumerated(EnumType.STRING)
    private TipoColuna tipo;

    @ManyToOne
    private Board board;

    public Coluna() {}

    public Coluna(String nome, int ordem, TipoColuna tipo, Board board) {
        this.nome = nome;
        this.ordem = ordem;
        this.tipo = tipo;
        this.board = board;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getOrdem() {
		return ordem;
	}

	public void setOrdem(int ordem) {
		this.ordem = ordem;
	}

	public TipoColuna getTipo() {
		return tipo;
	}

	public void setTipo(TipoColuna tipo) {
		this.tipo = tipo;
	}

	public Board getBoard() {
		return board;
	}

	public void setBoard(Board board) {
		this.board = board;
	}
    
    
}


package hva.core;
import java.io.Serializable;

public interface Estacao extends Serializable {
    EstacaoArvore getEstacaoCaduca();
    EstacaoArvore getEstacaoPerene();
    Estacao getNext();
    String estacaoAtual();
}

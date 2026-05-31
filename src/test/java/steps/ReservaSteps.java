package steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Entao;
import reserva.ReservaService;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaSteps {

    private ReservaService service = new ReservaService();
    private String cidadeAtual;
    private String enderecoAtual;
    private String mensagemRetornada;

    @Dado("que o passageiro esta na cidade {string} e no endereco {string}")
    public void que_o_passageiro_esta_na_cidade_e_no_endereco(String cidade, String endereco) {
        this.cidadeAtual = cidade;
        this.enderecoAtual = endereco;
    }

    @Quando("ele solicitar a reserva")
    public void ele_solicitar_a_reserva() {
        this.mensagemRetornada = service.reservar(cidadeAtual, enderecoAtual);
    }

    @Entao("o sistema deve retornar a mensagem {string}")
    public void o_sistema_deve_retornar_a_mensagem(String mensagemEsperada) {
        assertEquals(mensagemEsperada, this.mensagemRetornada);
    }
}
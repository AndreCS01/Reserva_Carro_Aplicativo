package reserva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaServiceTest {

    @Test
    public void testReservaDentroDaCoberturaBeloHorizonte() {
        ReservaService service = new ReservaService();
        String resultado = service.reservar("Belo Horizonte", "Avenida Afonso Pena, 1000");
        assertEquals("Motorista a caminho", resultado);
    }

    @Test
    public void testReservaForaDaCobertura() {
        ReservaService service = new ReservaService();
        String resultado = service.reservar("São Paulo", "Avenida Paulista, 500");
        assertEquals("Área fora de cobertura", resultado);
    }
}
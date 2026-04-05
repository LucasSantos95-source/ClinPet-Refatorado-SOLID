import org.junit.Test;
import static org.junit.Assert.*;
import modelo.convenio; // IMPORTANTE

public class ConvenioTest {

    @Test
    public void testDobroId() {
        Convenio c = new Convenio();
        c.setIdConvenio(5);

        int resultado = c.getIdConvenio() * 2;

        assertEquals(10, resultado);
    }
}
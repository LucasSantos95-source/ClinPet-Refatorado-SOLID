import org.junit.Test;
import static org.junit.Assert.*;
import model.Tutor;

public class ClienteTest {

    @Test
    public void testarCriacaoTutor() {
        Tutor tutor = new Tutor();

        assertNotNull(tutor);
    }
}
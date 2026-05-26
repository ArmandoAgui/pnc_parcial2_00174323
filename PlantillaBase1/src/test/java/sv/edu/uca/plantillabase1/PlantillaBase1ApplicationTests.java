package sv.edu.uca.plantillabase1;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class PlantillaBase1ApplicationTests {

    @Test
    void applicationClassCanBeInstantiated() {
        assertDoesNotThrow(PlantillaBase1Application::new);
    }
}

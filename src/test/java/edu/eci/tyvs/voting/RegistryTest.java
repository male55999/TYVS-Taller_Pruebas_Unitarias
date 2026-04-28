package edu.eci.tyvs.voting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegistryTest {

    @Test
    public void shouldRegisterValidPerson() {

        Registry registry = new Registry();
        Person person = new Person("Maria", 25, "123", "F", true);

        RegisterResult result = registry.registerVoter(person);

        assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldNotRegisterUnderagePerson() {

        Registry registry = new Registry();
        Person person = new Person("Juan", 15, "456", "M", true);

        RegisterResult result = registry.registerVoter(person);

        assertEquals(RegisterResult.UNDERAGE, result);
    }

    @Test
    public void shouldNotRegisterDeadPerson() {

        Registry registry = new Registry();
        Person person = new Person("Carlos", 30, "789", "M", false);

        RegisterResult result = registry.registerVoter(person);

        assertEquals(RegisterResult.DEAD, result);
    }

    @Test
    public void shouldNotRegisterDuplicatedPerson() {

        Registry registry = new Registry();
        Person person = new Person("Ana", 28, "111", "F", true);

        registry.registerVoter(person);
        RegisterResult result = registry.registerVoter(person);

        assertEquals(RegisterResult.DUPLICATED, result);
    }
}

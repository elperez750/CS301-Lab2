package project2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SequenceTest {
    @Test
    void sizeInteger() {
        Sequence<Integer> sequence = new Sequence<>();
        sequence.append(1);
        assertEquals(1, sequence.size());
        sequence.append(2);
        assertEquals(2, sequence.size());
        sequence.append(3);

        assertEquals(3, sequence.size());


    }

    @Test
    void sizeString() {
        Sequence<String> sequence = new Sequence<>();

        sequence.append("a");
        assertEquals(1, sequence.size());
        sequence.append("b");
        assertEquals(2, sequence.size());
        sequence.append("c");
        assertEquals(3, sequence.size());
    }

    @Test
    void appendString(){
        Sequence<String> sequence = new Sequence<>();
        sequence.append("a");
        sequence.append("b");
        sequence.append("c");
        assertEquals(3 , sequence.size());
    }

    @Test
    void appendInteger() {
        Sequence<Integer> sequence = new Sequence<>();
        sequence.append(1);
        sequence.append(2);
        sequence.append(3);
        assertEquals(3 , sequence.size());
    }

    @Test
    void getString() {
        Sequence<String> sequence = new Sequence<>();
        sequence.append("a");
        sequence.append("b");
        assertEquals("a", sequence.get(0));
    }

    @Test
    void getInteger() {
        Sequence<Integer> sequence = new Sequence<>();
        sequence.append(1);
        sequence.append(2);
        sequence.append(3);
        assertEquals(1 , sequence.get(0));
    }


    @Test
    void setString() {
        Sequence<String> sequence = new Sequence<>();
        sequence.append("a");
        sequence.append("b");
        sequence.append("c");
        sequence.set(0, "d");
        assertEquals("d", sequence.get(0));

    }


    @Test
    void setInteger() {
        Sequence<Integer> sequence = new Sequence<>();
        sequence.append(1);
        sequence.append(2);
        sequence.append(3);
        sequence.set(0, 4);
        assertEquals(4, sequence.get(0));
    }



    @Test
    void NoElements() {
        Sequence<Integer> sequence = new Sequence<>();

        assertEquals(0, sequence.size());
    }


    @Test
    void appendTriggersResize() {
        Sequence<Integer> seq = new Sequence<>(2);  // Small capacity
        seq.append(1);
        seq.append(2);
        seq.append(3);
        assertEquals(3, seq.size());
        assertEquals(1, seq.get(0));
    }


}

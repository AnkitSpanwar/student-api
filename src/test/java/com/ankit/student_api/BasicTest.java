package com.ankit.student_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BasicTest {

    @Test
    void testAddition(){
         
        //Arrange
        int i=1;
        int j=2;

        //Act
        int result=j+i;

        //assert
        assertEquals(3,result);

    }

    
}

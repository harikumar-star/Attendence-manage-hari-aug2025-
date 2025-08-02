package com.attendence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.attendence.service.Jtesing;

@ExtendWith(MockitoExtension.class)
class AttendenceMangementApplicationTests {

	@Mock
	Jtesing jt;

	@Test
	void cube()
	{
		 when(jt.cube(1)).thenReturn(1);

	        // Now the mock will return 8 when cube(2) is called
	        int a = jt.cube(1);

	        // Assert the expected value
	        assertEquals(1, a);
	}

}

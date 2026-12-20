/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package me.geso.caller;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Tokuhiro Matsuno <tokuhirom@gmail.com>
 */
public class CallerTest {

	public CallerTest() {
	}

	@Test
	public void testCaller() throws Exception {
		assertEquals("me.geso.caller.CallerTest", Caller.caller(0).getClassName());
		testit();
		if (Caller.getStackTraceElement != null) {
			// Reflection method was enabled... Testing with normal way.

			// Clear the native method information.
			Caller.getStackTraceElement = null;

			// run test again.
			testit();
		}
	}

	private void testit() throws Caller.CallerExcetion {
		assertEquals("me.geso.caller.CallerTest", Caller.caller(0).getClassName());
		assertEquals("testit", Caller.caller(0).getMethodName());
		assertEquals("testCaller", Caller.caller(1).getMethodName());
	}

}

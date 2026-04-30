package br.edu.ifpb.es.tt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HelloWorldCoberturaTest {
	
	private HelloWorldCobertura hwc;
	
	@BeforeEach
	public void init() {
		hwc = new HelloWorldCobertura();
	}

	/**
	 * A = -1, B = -1, X = -1
	 */
	@Test
	public void cenario01() {
		int res = hwc.foo(-1, -1, -1);

		assertThat(res)
				.as("A = -1, B = -1, X = -1")
				.isEqualTo(-1);
	}
	
	/**
	 * A = 3, B = -1, X = 2
	 */
	@Test
	public void cenario02() {
		int res = hwc.foo(3, -1, 2);

		assertThat(res)
				.as("A = 3, B = -1, X = 2")
				.isEqualTo(3);
	}
	
	/**
	 * A = 2, B = 0, X = 4
	 */
	@Test
	public void cenario03() {
		int res = hwc.foo(2, 0, 4);
		
		assertThat(res)
				.as("A = 2, B = 0, X = 4")
				.isEqualTo(3);
	}
	
	/**
	 * A = 2, B = 0, X = 1
	 */
	@Test
	public void cenario04() {
		int res = hwc.foo(2, 0, 1);
		
		assertThat(res)
				.as("A = 2, B = 0, X = 1")
				.isEqualTo(1);
	}
	
}

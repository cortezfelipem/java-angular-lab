package com.interviewlab.backend;

import static org.assertj.core.api.Assertions.assertThat;

import com.interviewlab.backend.domain.PaymentMethod;
import com.interviewlab.backend.patterns.PaymentStrategyFactory;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BackendApplicationTests {

	@Test
	void paymentFactoryCreatesPixStrategy() {
		PaymentStrategyFactory factory = new PaymentStrategyFactory();

		String result = factory.create(PaymentMethod.PIX).pay(BigDecimal.TEN);

		assertThat(result).contains("PIX");
	}

}

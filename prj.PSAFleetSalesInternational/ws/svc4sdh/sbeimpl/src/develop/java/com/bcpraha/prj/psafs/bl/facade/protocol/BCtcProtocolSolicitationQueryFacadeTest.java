package com.bcpraha.prj.psafs.bl.facade.protocol;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCiSolicitationServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCxServerSolicitationQueryException;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCcgdSolicitationQueryRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCiSolicitationQueryRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCigdSolicitationQueryRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationQueryResponseTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;

/**
 * <p>
 * Title: {@link BCtcProtocolSolicitationQueryFacadeTest}
 * </p>
 * <p>
 * Description: Protocol solicitation query facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.12.2020 14:54
 */
public class BCtcProtocolSolicitationQueryFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiSolicitationServerBusinessEndpoint businessEndpoint;

	private final BCiProtocolSolicitationQueryTestParameter testParameter;

	/**
	 * Constructs {@link BCtcProtocolSolicitationQueryFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolSolicitationQueryFacadeTestParameterProvider.class)
	public BCtcProtocolSolicitationQueryFacadeTest(BCiProtocolSolicitationQueryTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiSolicitationServerBusinessEndpoint#querySolicitation(BCiSolicitationQueryRequestTO)}
	 */
	@Test
	public void testQuerySolicitation() {

		BCiProtocolSolicitationQueryTestParameter testParameter = getTestParameter();

		BCigdSolicitationQueryRequestTO solicitationQueryRequestTO = new BCcgdSolicitationQueryRequestTO();
		solicitationQueryRequestTO.setDealerPdvCode(testParameter.getFrrBrsNumber());
		solicitationQueryRequestTO.setSolicitationCountryIso2Code(testParameter.getCountryIso2Code());
		solicitationQueryRequestTO.setSolicitationBrand(testParameter.getPsaBrand());
		solicitationQueryRequestTO.setCustomerNationalIdentificationCode(testParameter.getCustomerNationalIdent());
		solicitationQueryRequestTO.setMinimumSolicitationCreationDate(null);
		solicitationQueryRequestTO.setSolicitationState(testParameter.getSolicitationState());

		BCiMethodCallResult<BCcProtocolSolicitationQueryResult> methodCallResult = BCsAssert.assertMethodCall(
				() -> executeSolicitationQuery(solicitationQueryRequestTO),
				testParameter.getExpectedException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcProtocolSolicitationQueryResult protocolSolicitationQueryResult = methodCallResult.getResult();
		BCxServerSolicitationQueryException exception = protocolSolicitationQueryResult.getSolicitationQueryException();
		BCiSolicitationQueryResponseTO solicitationQueryResponseTO = protocolSolicitationQueryResult.getSolicitationQueryResponseTO();

		if (!testParameter.isSuccessExpected()) {
			Assert.assertNotNull(exception);
			Assert.assertNull(solicitationQueryResponseTO);
			return;
		}

		Assert.assertNull(exception);
		Assert.assertNotNull(solicitationQueryResponseTO);
		Assert.assertEquals(
				testParameter.getExpectedProtocolRequestSolicitationCount(),
				solicitationQueryResponseTO.getResponseSolicitations().size());
	}

	private BCcProtocolSolicitationQueryResult executeSolicitationQuery(BCiSolicitationQueryRequestTO aSolicitationQueryRequestTO) {

		BCiSolicitationQueryResponseTO solicitationQueryResponseTO = null;
		BCxServerSolicitationQueryException exception = null;

		try {
			solicitationQueryResponseTO = businessEndpoint.querySolicitation(aSolicitationQueryRequestTO);
		}
		catch (BCxServerSolicitationQueryException aSolicitationQueryException) {
			exception = aSolicitationQueryException;
		}
		catch (Exception aE) {
			throw new RuntimeException(aE.getMessage(), aE);
		}

		return new BCcProtocolSolicitationQueryResult(solicitationQueryResponseTO, exception);
	}

	@Override
	protected BCiProtocolSolicitationQueryTestParameter getTestParameter() {
		return testParameter;
	}

	private static final class BCcProtocolSolicitationQueryResult {

		private final BCiSolicitationQueryResponseTO solicitationQueryResponseTO;
		private final BCxServerSolicitationQueryException solicitationQueryException;

		BCcProtocolSolicitationQueryResult(
				BCiSolicitationQueryResponseTO aSolicitationQueryResponseTO,
				BCxServerSolicitationQueryException aSolicitationQueryException) {
			solicitationQueryResponseTO = aSolicitationQueryResponseTO;
			solicitationQueryException = aSolicitationQueryException;
		}

		/**
		 * @return the solicitationQueryResponseTO
		 */
		public BCiSolicitationQueryResponseTO getSolicitationQueryResponseTO() {
			return solicitationQueryResponseTO;
		}

		/**
		 * @return the solicitationQueryException
		 */
		public BCxServerSolicitationQueryException getSolicitationQueryException() {
			return solicitationQueryException;
		}
	}
}

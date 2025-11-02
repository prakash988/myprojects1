package com.bcpraha.prj.psafs.bl.facade.protocol;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stConsultSolicitationsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsServerBusinessEndpoint;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stConsultSolicitationsRequestTO;

/**
 * <p>
 * Title: {@link BCtcC1stConsultSolicitationsFacadeTest}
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
public class BCtcC1stConsultSolicitationsFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiC1stConsultSolicitationsServerBusinessEndpoint businessEndpoint;

	private final BCiC1stConsultSolicitationsTestParameter testParameter;

	/**
	 * Constructs {@link BCtcC1stConsultSolicitationsFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsC1stConsultSolicitationsFacadeTestParameterProvider.class)
	public BCtcC1stConsultSolicitationsFacadeTest(BCiC1stConsultSolicitationsTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiC1stConsultSolicitationsServerBusinessEndpoint#getConsultation4Solicitation(BCiC1stConsultSolicitationsRequestTO)}
	 */
	@Test
	public void testGetConsultation4Solicitation() {

		BCiC1stConsultSolicitationsTestParameter testParameter = getTestParameter();

		BCigdC1stConsultSolicitationsRequestTO requestTO = new BCcgdC1stConsultSolicitationsRequestTO();
		requestTO.setExternalDealerCode(testParameter.getFrrBrsNumber());
		requestTO.setCountryIso2Code(testParameter.getCountryIso2Code());
		requestTO.setBrand(testParameter.getStellantisBrand());
		requestTO.setCustomerNationalIdent(testParameter.getCustomerNationalIdent());
		requestTO.setExternalC1stCustomerIdent(testParameter.getExternalC1stCustomerIdent());
		requestTO.setCreatedAtStartDate(null);
		requestTO.setProtocolRequestState(testParameter.getProtocolRequestState());

		BCiMethodCallResult<BCiC1stConsultSolicitationsResponseTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> businessEndpoint.getConsultation4Solicitation(requestTO),
				testParameter.getExpectedException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiC1stConsultSolicitationsResponseTO responseTO = methodCallResult.getResult();


		Assert.assertNotNull(responseTO);
		Assert.assertEquals(
				testParameter.getExpectedProtocolRequestSolicitationCount(),
				responseTO.getProfitabilityStudyList().size());
	}

	@Override
	protected BCiC1stConsultSolicitationsTestParameter getTestParameter() {
		return testParameter;
	}
}

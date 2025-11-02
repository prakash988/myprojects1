package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniCarModelSelectorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniDealerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolConditionsForVersionsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniRequestCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniRequestDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniResultOptionTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniErrorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionServerBusinessEndpoint;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionsForVersionsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionsForVersionsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniCarModelSelectorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniDealerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolConditionsForVersionsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniRequestCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniRequestDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniResultOptionTO;

/**
 * <p>
 * Title: {@link BCtcOmniProtocolConditionBusinessEndpointTest}
 * </p>
 * <p>
 * Description: Omni Protocol Condition Business Endpoint Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.01.2023 8:16
 */
public class BCtcOmniProtocolConditionBusinessEndpointTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiOmniProtocolConditionServerBusinessEndpoint omniBusinessEndpoint;

	private final BCiOmniProtocolConditionBusinessEndpointTestParameter testParameter;

	/**
	 * Constructs {@link BCtcOmniProtocolConditionBusinessEndpointTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsOmniProtocolConditionBusinessEndpointTestParameterProvider.class)
	public BCtcOmniProtocolConditionBusinessEndpointTest(BCiOmniProtocolConditionBusinessEndpointTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiOmniProtocolConditionServerBusinessEndpoint#getProtocolConditionsForVersions(BCiOmniProtocolConditionsForVersionsRequestTO)}
	 */
	@Test
	public void testGetCarModelVersionDetails() {
		BCiOmniProtocolConditionsForVersionsRequestTO requestTO = createGetProtocolConditionsForVersionsRequest();

		BCiMethodCallResult<BCiOmniProtocolConditionsForVersionsResponseTO> result = BCsAssert.assertMethodCall(
				() -> omniBusinessEndpoint.getProtocolConditionsForVersions(requestTO), testParameter.getExpectedException()
		);

		if (result.isTestSkipped()) {
			return;
		}

		BCiOmniProtocolConditionsForVersionsResponseTO responseTO = result.getResult();
		Assert.assertNotNull(responseTO);

		Set<String> errorCodeSet = responseTO.getErrorList().stream()
				.map(BCiOmniErrorTO::getErrorCode)
				.collect(Collectors.toSet());
		Assert.assertEquals(errorCodeSet, testParameter.getErrorSet());

	}

	private BCiOmniProtocolConditionsForVersionsRequestTO createGetProtocolConditionsForVersionsRequest() {

		BCigdOmniRequestDataTO requestDataTO = new BCcgdOmniRequestDataTO();
		requestDataTO.setRequestDate(BCsDateTimeUtils.createCurrentDate());

		BCigdOmniRequestCustomerDataTO customerDataTO = new BCcgdOmniRequestCustomerDataTO();
		customerDataTO.setCountryIso2Code(testParameter.getCountryIso2Code());
		customerDataTO.setBrand(testParameter.getStellantisBrand());
		customerDataTO.setExternalC1stCustomerIdent(testParameter.getExternalC1stCustomerIdent());
		customerDataTO.setCustomerNationalIdent(testParameter.getCustomerNationalIdent());

		BCigdOmniDealerDataTO dealerDataTO = new BCcgdOmniDealerDataTO();
		dealerDataTO.setExternalDealerCode(testParameter.getExternalDealerCode());
		dealerDataTO.setWebDacOic(null);

		BCigdOmniCarModelSelectorTO carModelSelectorTO = new BCcgdOmniCarModelSelectorTO();
		carModelSelectorTO.setCarLineCode(null);
		carModelSelectorTO.setCarModelVersionCode(null);

		BCigdOmniResultOptionTO resultOptionTO = new BCcgdOmniResultOptionTO();
		resultOptionTO.setOnlyCarLinesRequired(testParameter.isOnlyCarLinesRequired());
		resultOptionTO.setCarModelOptionsIncluded(true);
		resultOptionTO.setProtocolLeasersIncluded(true);
		resultOptionTO.setLeaserNationalIdent(null);

		BCigdOmniProtocolConditionsForVersionsRequestTO requestTO = new BCcgdOmniProtocolConditionsForVersionsRequestTO();
		requestTO.setRequestData(requestDataTO);
		requestTO.setCustomerData(customerDataTO);
		requestTO.setDealerData(dealerDataTO);
		requestTO.setCarModelSelector(carModelSelectorTO);
		requestTO.setResultOption(resultOptionTO);
		requestTO.setLanguageCode(null);

		return requestTO;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}
}

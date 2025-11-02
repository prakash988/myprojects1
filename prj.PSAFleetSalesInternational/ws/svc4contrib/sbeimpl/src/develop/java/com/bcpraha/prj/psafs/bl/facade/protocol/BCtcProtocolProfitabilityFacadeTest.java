package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdProtocolIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdProtocolIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCcgdLcdv16ItemTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCiLcdv16ItemTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiProfitabilityServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCxServerProfitabilityStudyProtocolDataQueryException;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCxServerProfitabilityStudySubmissionException;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdProfitabilityPerCarModelFamilyTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdProfitabilityStudyMainDataTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdProfitabilityStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdQueryProfitabilityStudyCarModelDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdQueryProfitabilityStudyProtocolDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityPerCarModelFamilyTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyCarModelDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyCarModelDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyProtocolDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyProtocolDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdProfitabilityPerCarModelFamilyTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdProfitabilityStudyMainDataTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdProfitabilityStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyProtocolDataQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;
import com.bcpraha.lib.ws.BCxWsServerBcBusinessException;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;

/**
 * <p>
 * Title: {@link BCtcProtocolProfitabilityFacadeTest}
 * </p>
 * <p>
 * Description: Protocol profitability facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.07.2021 10:50
 */
public class BCtcProtocolProfitabilityFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiProfitabilityServerBusinessEndpoint profitabilityFacade;

	private final BCiProfitabilityStudyFacadeTestParameter testParameter;

	/**
	 * Constructs {@link BCtcProtocolProfitabilityFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolProfitabilityFacadeTestParameterProvider.class)
	public BCtcProtocolProfitabilityFacadeTest(BCiProfitabilityStudyFacadeTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiProfitabilityServerBusinessEndpoint#submitProfitabilityStudy(BCiProfitabilityStudySubmissionRequestTO)}
	 */
	@Test
	public void testSubmitProfitabilityStudy() {

		BCiProfitabilityStudySubmissionRequestTO profitabilityStudySubmissionRequestTO = createProfitabilityStudySubmissionRequest();
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		BCsAssert.assertMethodCall(() -> {
			try {
				profitabilityFacade.submitProfitabilityStudy(profitabilityStudySubmissionRequestTO);
			}
			catch (BCxServerProfitabilityStudySubmissionException aE) {
				Set<BCnProfitabilityStudySubmissionErrorCode> errorCodeSet = aE.getErrorList().stream()
						.map((aErrorTO) -> (BCnProfitabilityStudySubmissionErrorCode) aErrorTO.getErrorCode())
						.collect(Collectors.toSet());

				Assert.assertEquals(errorCodeSet, profitabilityStudySubmissionTestParameter.getErrorCodeSet());
			}
			catch (BCxWsServerBcBusinessException ex) {
				throw new IllegalStateException(ex);
			}
		}, profitabilityStudySubmissionTestParameter.getExpectedException());

	}

	private BCiProfitabilityStudySubmissionRequestTO createProfitabilityStudySubmissionRequest() {
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		BCigdProtocolIdentificationTO protocolIdentificationTO = new BCcgdProtocolIdentificationTO();
		protocolIdentificationTO.setPsaBrand(profitabilityStudySubmissionTestParameter.getBrand());
		protocolIdentificationTO.setStellantisBrand(profitabilityStudySubmissionTestParameter.getBrand() == null ? null : profitabilityStudySubmissionTestParameter.getBrand().getStellantisBrand());
		protocolIdentificationTO.setCustomerId(profitabilityStudySubmissionTestParameter.getCustomerCode());
		protocolIdentificationTO.setProtocolId(profitabilityStudySubmissionTestParameter.getProtocolCode());

		ZonedDateTime zonedDateTime = ZonedDateTime.now();

		BCigdProfitabilityStudyMainDataTO profitabilityStudyMainDataTO = new BCcgdProfitabilityStudyMainDataTO();
		profitabilityStudyMainDataTO.setCurrency("EUR");
		profitabilityStudyMainDataTO.setValidSince(zonedDateTime.toLocalDate());
		profitabilityStudyMainDataTO.setValidUntil(zonedDateTime.toLocalDate());
		profitabilityStudyMainDataTO.setAnnualPotentialVolume(BigInteger.TEN);
		profitabilityStudyMainDataTO.setEstimatedRBCVPercent(BigDecimal.ONE);
		profitabilityStudyMainDataTO.setEstimatedRBCVPerUnit(BigDecimal.TEN);
		profitabilityStudyMainDataTO.setExchangeRate(BigDecimal.ONE);
		profitabilityStudyMainDataTO.setFlagClientBonusForVolume(BigInteger.ONE);
		profitabilityStudyMainDataTO.setFlagClientBonusForClientLevel(BigInteger.ONE);
		profitabilityStudyMainDataTO.setFlagClientBonusOther(BigInteger.ONE);

		List<BCiProfitabilityPerCarModelFamilyTO> profitabilityPerCarModelFamilyList = profitabilityStudySubmissionTestParameter.getCarModelCodeList().stream().map(
				e -> {
					BCigdProfitabilityPerCarModelFamilyTO profitabilityPerCarModelFamilyTO = new BCcgdProfitabilityPerCarModelFamilyTO();
					profitabilityPerCarModelFamilyTO.setCarModelFamilyCode(e);
					profitabilityPerCarModelFamilyTO.setCarModelFamilyName(e + "Name");
					profitabilityPerCarModelFamilyTO.setCarModelFamilyCountryIso2Code(profitabilityStudySubmissionTestParameter.getCountryIso2Code());
					profitabilityPerCarModelFamilyTO.setDiscountType("DISCOUNT_WITH_OPTIONS");
					profitabilityPerCarModelFamilyTO.setDiscountPercent(BigDecimal.TEN);
					profitabilityPerCarModelFamilyTO.setDiscountAmount(null);
					profitabilityPerCarModelFamilyTO.setFamilyPotentialVolume(BigInteger.TEN);
					profitabilityPerCarModelFamilyTO.setFamilyEstimatedRCBVPercent(BigDecimal.ONE);
					profitabilityPerCarModelFamilyTO.setFamilyEstimatedRCBVPerUnit(BigDecimal.ONE);
					return profitabilityPerCarModelFamilyTO;
				}).collect(Collectors.toList());

		BCigdProfitabilityStudySubmissionRequestTO profitabilityStudySubmissionRequestTO = new BCcgdProfitabilityStudySubmissionRequestTO();
		profitabilityStudySubmissionRequestTO.setProtocolIdentification(protocolIdentificationTO);
		profitabilityStudySubmissionRequestTO.setCountryIso2Code(profitabilityStudySubmissionTestParameter.getCountryIso2Code());
		profitabilityStudySubmissionRequestTO.setProfitabilityStudyCode("test123");
		profitabilityStudySubmissionRequestTO.setProfitabilityStudyMainData(profitabilityStudyMainDataTO);
		profitabilityStudySubmissionRequestTO.setProfitabilitiesPerCarModelFamilies(profitabilityPerCarModelFamilyList);

		return profitabilityStudySubmissionRequestTO;
	}

	/**
	 * Tests {@link BCiProfitabilityServerBusinessEndpoint#queryProfitabilityStudyProtocolData(BCiQueryProfitabilityStudyProtocolDataRequestTO)}.
	 */
	@Test(enabled = true)
	public void testQueryProfitabilityStudyProtocolData() {

		BCiQueryProfitabilityStudyProtocolDataTestParameter queryProfitabilityStudyProtocolDataTestParameter
				= testParameter.getQueryProfitabilityStudyProtocolDataTestParameter();

		BCcgdQueryProfitabilityStudyProtocolDataRequestTO dataRequestTO = new BCcgdQueryProfitabilityStudyProtocolDataRequestTO();
		BCcgdProtocolIdentificationTO protocolIdentificationTO = new BCcgdProtocolIdentificationTO();

		protocolIdentificationTO.setPsaBrand(queryProfitabilityStudyProtocolDataTestParameter.getBrand());
		protocolIdentificationTO.setStellantisBrand(queryProfitabilityStudyProtocolDataTestParameter.getBrand().getStellantisBrand());
		protocolIdentificationTO.setCustomerId(queryProfitabilityStudyProtocolDataTestParameter.getCustomerCode());
		protocolIdentificationTO.setProtocolId(queryProfitabilityStudyProtocolDataTestParameter.getProtocolCode());

		dataRequestTO.setProtocolIdentification(protocolIdentificationTO);

		BCsAssert.assertMethodCall(
				() -> {
					BCiQueryProfitabilityStudyProtocolDataResponseTO queryProfitabilityStudyProtocolDataResponseTO = null;
					try {
						queryProfitabilityStudyProtocolDataResponseTO = profitabilityFacade.queryProfitabilityStudyProtocolData(
								dataRequestTO);
					}
					catch (BCxServerProfitabilityStudyProtocolDataQueryException aE) {
						Set<BCnProfitabilityStudyProtocolDataQueryErrorCode> errorCodeSet = aE.getErrorList().stream()
								.map((aErrorTO) -> (BCnProfitabilityStudyProtocolDataQueryErrorCode) aErrorTO.getErrorCode())
								.collect(Collectors.toSet());

						Assert.assertEquals(errorCodeSet, queryProfitabilityStudyProtocolDataTestParameter.getErrorCodeSet());
					}
					catch (BCxWsServerBcBusinessException ex) {
						throw new IllegalStateException(ex);
					}
					return queryProfitabilityStudyProtocolDataResponseTO;
				});
	}

	/**
	 * Tests {@link BCiProfitabilityServerBusinessEndpoint#queryProfitabilityStudyCarModelData(BCiQueryProfitabilityStudyCarModelDataRequestTO)}
	 *
	 * @throws Exception e
	 */
	@Test(enabled = true)
	public void testQueryProfitabilityStudyCarModelData() throws Exception {

		BCiProfitabilityStudyCarModelTestParameter profitabilityStudyCarModelTestParameter = testParameter.getProfitabilityStudyCarModelTestParameter();

		List<BCiLcdv16ItemTO> lcdv16ItemList = new ArrayList<>();
		for (String carModelVersionCode : profitabilityStudyCarModelTestParameter.getCarModelVersionCodeList()) {
			BCcgdLcdv16ItemTO lcdv16ItemTO = new BCcgdLcdv16ItemTO();
			lcdv16ItemTO.setLcdv16Code(carModelVersionCode);
			lcdv16ItemTO.setLcdv16Properties(Collections.emptyList());
			lcdv16ItemList.add(lcdv16ItemTO);
		}

		BCcgdQueryProfitabilityStudyCarModelDataRequestTO queryProfitabilityStudyCarModelDataRequestTO = new BCcgdQueryProfitabilityStudyCarModelDataRequestTO();
		queryProfitabilityStudyCarModelDataRequestTO.setBrand(profitabilityStudyCarModelTestParameter.getBrand());
		queryProfitabilityStudyCarModelDataRequestTO.setCountryIso2Code(profitabilityStudyCarModelTestParameter.getCountryIso2Code());
		queryProfitabilityStudyCarModelDataRequestTO.setLcdv16Items(lcdv16ItemList);

		Class<?> expectedException = profitabilityStudyCarModelTestParameter.getExpectedException();

		BCiQueryProfitabilityStudyCarModelDataResponseTO queryProfitabilityStudyCarModelDataResponseTO;
		try {
			queryProfitabilityStudyCarModelDataResponseTO = profitabilityFacade.queryProfitabilityStudyCarModelData(
					queryProfitabilityStudyCarModelDataRequestTO);
		}
		catch (Exception aE) {
			if (aE.getClass().equals(expectedException)) {
				return;
			}
			throw aE;
		}
		Assert.assertNotNull(queryProfitabilityStudyCarModelDataResponseTO);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}
}

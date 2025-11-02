package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCiSolicitationServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCxServerSolicitationSubmissionException;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCarModelDiscountTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerAddressTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerBranchTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCarModelDiscountTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCarModelDiscountTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerAddressTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerBranchTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnProtocolCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationCustomerType;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCcgdSolicitationSubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCcgdSolicitationSubmissionTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCiSolicitationSubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCigdSolicitationSubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCigdSolicitationSubmissionTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationSubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionResponseType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;

/**
 * <p>
 * Title: {@link BCtcProtocolSolicitationSubmissionFacadeTest}
 * </p>
 * <p>
 * Description: Protocol solicitation submission facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2020 12:14
 */
public class BCtcProtocolSolicitationSubmissionFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiSolicitationServerBusinessEndpoint businessEndpoint;

	private final BCiProtocolSolicitationSubmissionTestParameter testParameter;

	/**
	 * Constructs {@link BCtcProtocolSolicitationSubmissionFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolSolicitationSubmissionFacadeTestParameterProvider.class)
	public BCtcProtocolSolicitationSubmissionFacadeTest(BCiProtocolSolicitationSubmissionTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiSolicitationServerBusinessEndpoint#submitSolicitation(BCiSolicitationSubmissionRequestTO)}
	 */
	@Test
	public void testSubmitSolicitation() {

		BCiSolicitationSubmissionRequestTO solicitationSubmissionRequestTO = createRequestTO();

		BCiMethodCallResult<BCcProtocolSolicitationSubmissionResult> methodCallResult = BCsAssert.assertMethodCall(
				() -> executeSolicitationSubmit(solicitationSubmissionRequestTO),
				testParameter.getExpectedException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcProtocolSolicitationSubmissionResult protocolSolicitationSubmissionResult = methodCallResult.getResult();
		BCxServerSolicitationSubmissionException solicitationSubmissionException =
				protocolSolicitationSubmissionResult.getSolicitationSubmissionException();

		Set<BCnSolicitationSubmissionErrorCode> errorCodeSet = Collections.emptySet();
		if (solicitationSubmissionException != null) {
			errorCodeSet = solicitationSubmissionException.getErrorList().stream()
					.map((aErrorTO) -> (BCnSolicitationSubmissionErrorCode) aErrorTO.getErrorCode())
					.collect(Collectors.toSet());
		}
		Assert.assertEquals(errorCodeSet, testParameter.getErrorCodeSet());

		if (!errorCodeSet.isEmpty()) {
			return;
		}
		BCiSolicitationSubmissionResponseTO solicitationSubmissionResponseTO
				= protocolSolicitationSubmissionResult.getSolicitationSubmissionResponseTO();
		Assert.assertNotNull(solicitationSubmissionResponseTO);
		Assert.assertEquals(
				solicitationSubmissionResponseTO.getResponseType(),
				BCnSolicitationSubmissionResponseType.REQUEST_TAKEN_INTO_ACCOUNT);

	}

	private BCcProtocolSolicitationSubmissionResult executeSolicitationSubmit(BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO) {

		BCiSolicitationSubmissionResponseTO solicitationSubmissionResponseTO = null;
		BCxServerSolicitationSubmissionException exception = null;

		try {
			solicitationSubmissionResponseTO = businessEndpoint.submitSolicitation(
					aSolicitationSubmissionRequestTO);
		}
		catch (BCxServerSolicitationSubmissionException aSolicitationSubmissionException) {
			exception = aSolicitationSubmissionException;
		}
		catch (Exception aE) {
			throw new RuntimeException(aE.getMessage(), aE);
		}
		return new BCcProtocolSolicitationSubmissionResult(solicitationSubmissionResponseTO, exception);
	}

	private BCiSolicitationSubmissionRequestTO createRequestTO() {

		BCiSolicitationDealerPersonTO dealerPersonTO = createDealerPersonTO();
		BCiSolicitationCustomerTO customerTO = createCustomerTO();
		List<BCiSolicitationCustomerContactPersonTO> customerContactPersonList = createCustomerContactPersonList();
		BCiSolicitationCustomerCarPoolTO customerCarPoolTO = createCustomerCarPoolTO();

		BCigdSolicitationFinancingTO solicitationFinancingTO = new BCcgdSolicitationFinancingTO();
		solicitationFinancingTO.setFinancingMode("Short Term Renting");
		solicitationFinancingTO.setUsedPsaFinancing(false);

		BCiSolicitationTechnicalInfoTO technicalInfoTO = createTechnicalInfoTO();
		List<BCiSolicitationCarModelDiscountTO> carModelDiscountList = createCarModelDiscountList();

		BCigdSolicitationSubmissionTO solicitationSubmissionTO = new BCcgdSolicitationSubmissionTO();
		solicitationSubmissionTO.setDealerPerson(dealerPersonTO);
		solicitationSubmissionTO.setCustomer(customerTO);
		solicitationSubmissionTO.setContactPersonList(customerContactPersonList);
		solicitationSubmissionTO.setCustomerCarPool(customerCarPoolTO);
		solicitationSubmissionTO.setFinancing(solicitationFinancingTO);
		solicitationSubmissionTO.setTechnicalInformation(technicalInfoTO);
		solicitationSubmissionTO.setPromoCode(testParameter.getPromoCode());
		solicitationSubmissionTO.setDemandedDiscounts(carModelDiscountList);

		BCigdSolicitationSubmissionRequestTO solicitationSubmissionRequestTO = new BCcgdSolicitationSubmissionRequestTO();
		solicitationSubmissionRequestTO.setDealerPdvCode(testParameter.getFrrBrsNumber());
		solicitationSubmissionRequestTO.setSubmissionSolicitation(solicitationSubmissionTO);

		return solicitationSubmissionRequestTO;
	}

	private BCiSolicitationTechnicalInfoTO createTechnicalInfoTO() {
		BCigdSolicitationTechnicalInfoTO technicalInfoTO = new BCcgdSolicitationTechnicalInfoTO();
		technicalInfoTO.setSdhSolicitationCreationTimestamp(ZonedDateTime.now());
		technicalInfoTO.setSolicitationCountryIso2Code(testParameter.getCountryIso2Code());
		technicalInfoTO.setSolicitationForPsaBrand(testParameter.getPsaBrand());
		technicalInfoTO.setSolicitationCurrency("EUR");

		return technicalInfoTO;
	}

	private BCiSolicitationDealerPersonTO createDealerPersonTO() {
		BCigdSolicitationDealerPersonTO solicitationDealerPersonTO = new BCcgdSolicitationDealerPersonTO();
		solicitationDealerPersonTO.setPersonalRpiCode("001");
		solicitationDealerPersonTO.setFirstName("John");
		solicitationDealerPersonTO.setSurname("Doe");
		solicitationDealerPersonTO.setPhoneNumber("1231513");
		solicitationDealerPersonTO.setEmail("test@test.cź");

		return solicitationDealerPersonTO;
	}

	private List<BCiSolicitationCustomerContactPersonTO> createCustomerContactPersonList() {

		List<BCiSolicitationCustomerContactPersonTO> customerContactPersonList = Stream.of(1, 2, 3, 4, 5).map(e -> {
			BCigdSolicitationCustomerContactPersonTO customerContactPersonTO = new BCcgdSolicitationCustomerContactPersonTO();
			customerContactPersonTO.setCustomerContactOrder(e);
			customerContactPersonTO.setFirstName("Test");
			customerContactPersonTO.setSurname("Test " + e);
			customerContactPersonTO.setSalutation("F");
			customerContactPersonTO.setJobName("Tester");
			customerContactPersonTO.setEmail("test@test.cz");
			customerContactPersonTO.setPhoneNumber("12315");
			customerContactPersonTO.setMobileNumber("123");

			return customerContactPersonTO;
		}).collect(Collectors.toList());
		return customerContactPersonList;
	}

	private BCiSolicitationCustomerTO createCustomerTO() {

		BCigdSolicitationCustomerBranchTO customerBranchTO = new BCcgdSolicitationCustomerBranchTO();
		customerBranchTO.setBrancheCode("123");
		customerBranchTO.setBrancheName("234");

		BCigdSolicitationCustomerAddressTO customerAddressTO = new BCcgdSolicitationCustomerAddressTO();
		customerAddressTO.setStreet1("Legerova 36");
		customerAddressTO.setStreet2("Legerova");
		customerAddressTO.setCity("Praha");
		customerAddressTO.setZipCode("12000");
		customerAddressTO.setProvince(null);
		customerAddressTO.setCountryIso2Code("IT");

		BCigdSolicitationCustomerTO solicitationCustomerTO = new BCcgdSolicitationCustomerTO();

		solicitationCustomerTO.setCommercialName("Customer 123");
		solicitationCustomerTO.setLegalName("Customer 123*");
		solicitationCustomerTO.setNationalIdentificationCode(testParameter.getCustomerNationalIdent());
		solicitationCustomerTO.setBranche(customerBranchTO);
		solicitationCustomerTO.setEmployeeCount(10);
		solicitationCustomerTO.setCustomerAddress(customerAddressTO);
		solicitationCustomerTO.setPhoneNumber("123153");
		solicitationCustomerTO.setFaxNumber("1231");
		solicitationCustomerTO.setCustomerType(BCnSolicitationCustomerType.PROSPECT);

		return solicitationCustomerTO;
	}

	private BCiSolicitationCustomerCarPoolTO createCustomerCarPoolTO() {
		BCigdSolicitationCustomerCarPoolBrandSegmentTO carPoolBrandSegmentTO = new BCcgdSolicitationCustomerCarPoolBrandSegmentTO();
		carPoolBrandSegmentTO.setBrand("OP");
		carPoolBrandSegmentTO.setPassengerCarCount(5);
		carPoolBrandSegmentTO.setLightCommercialCarCount(20);
		carPoolBrandSegmentTO.setTotalCarCount(25);

		BCigdSolicitationCustomerCarPoolTO customerCarPoolTO = new BCcgdSolicitationCustomerCarPoolTO();

		customerCarPoolTO.setTotalCarCount(25);
		customerCarPoolTO.setCommentForZeroTotalCarCountReason(null);
		customerCarPoolTO.setBrandSegments(List.of(carPoolBrandSegmentTO));

		return customerCarPoolTO;
	}

	private List<BCiSolicitationCarModelDiscountTO> createCarModelDiscountList() {

		List<String> carModelCodeList = testParameter.getCarModelCodeList();
		List<BCiSolicitationCarModelDiscountTO> carModelDiscountList = carModelCodeList.stream().map(e -> {
			BCigdSolicitationCarModelDiscountTO carModelDiscountTO = new BCcgdSolicitationCarModelDiscountTO();
			carModelDiscountTO.setCarModel(e);
			carModelDiscountTO.setCarCount(2);
			carModelDiscountTO.setDemandedDiscountPercentage(BigDecimal.TEN);
			carModelDiscountTO.setDiscountType(BCnProtocolCarModelDiscountType.WITH_OPTIONS);
			carModelDiscountTO.setDiscountAdditionalInformation(e + "- comment");

			return carModelDiscountTO;
		}).collect(Collectors.toList());
		return carModelDiscountList;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	private static final class BCcProtocolSolicitationSubmissionResult {

		private final BCiSolicitationSubmissionResponseTO solicitationSubmissionResponseTO;
		private final BCxServerSolicitationSubmissionException solicitationSubmissionException;

		BCcProtocolSolicitationSubmissionResult(
				BCiSolicitationSubmissionResponseTO aSolicitationSubmissionResponseTO,
				BCxServerSolicitationSubmissionException aSolicitationSubmissionException) {
			solicitationSubmissionResponseTO = aSolicitationSubmissionResponseTO;
			solicitationSubmissionException = aSolicitationSubmissionException;
		}

		/**
		 * @return the solicitationSubmissionResponseTO
		 */
		public BCiSolicitationSubmissionResponseTO getSolicitationSubmissionResponseTO() {
			return solicitationSubmissionResponseTO;
		}

		/**
		 * @return the solicitationSubmissionException
		 */
		public BCxServerSolicitationSubmissionException getSolicitationSubmissionException() {
			return solicitationSubmissionException;
		}
	}
}

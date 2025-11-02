package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.lib.customer.psa.ws.common.BCcPercentOrMoneyAmountData;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiLcdv16ErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarModelEquipmentIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarValueOnBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdLeasingEndForBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelEquipmentIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarModelEquipmentIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarValueOnBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdLeasingEndForBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasProfitabilityServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasGetCarModelVersionDetailsRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudyRentabilityTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionBuybackDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionCarModelMiscellaneousDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasGetCarModelVersionDetailsRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasGetCarModelVersionDetailsResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudyRentabilityTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionBuybackDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionCarModelMiscellaneousDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionRequestTO;
import com.bcpraha.lib.ws.BCxWsServerBcBusinessException;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.lib.ws.to.common.BCnIso3CurrencyCode;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;

/**
 * <p>
 * Title: {@link BCtcProtocolProfitabilityAnalysisFacadeTest}
 * </p>
 * <p>
 * Description: Protocol profitability analysis facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.02.2022 17:25
 */
public class BCtcProtocolProfitabilityAnalysisFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiPpasProfitabilityServerBusinessEndpoint ppasProfitabilityFacade;

	private final BCiProtocolProfitabilityAnalysisFacadeTestParameter testParameter;

	/**
	 * Constructs {@link BCtcProtocolProfitabilityAnalysisFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolProfitabilityAnalysisFacadeTestParameterProvider.class)
	public BCtcProtocolProfitabilityAnalysisFacadeTest(BCiProtocolProfitabilityAnalysisFacadeTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCiPpasProfitabilityServerBusinessEndpoint#getCarModelVersionDetails(BCiUserBrandMarketContextTO, BCiPpasGetCarModelVersionDetailsRequestTO)}
	 */
	@Test
	public void testGetCarModelVersionDetails() {
		BCiPpasGetCarModelVersionDetailsRequestTO requestTO = createGetCarModelVersionDetailsRequest();
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		BCiUserBrandMarketContextTO contextTO = createContext(profitabilityStudySubmissionTestParameter);

		BCiMethodCallResult<BCiPpasGetCarModelVersionDetailsResponseTO> result = BCsAssert.assertMethodCall(() -> {
			BCiPpasGetCarModelVersionDetailsResponseTO responseTO;
			try {
				responseTO = ppasProfitabilityFacade.getCarModelVersionDetails(
						contextTO,
						requestTO);
			}
			catch (BCxWsServerBcBusinessException ex) {
				throw new IllegalStateException(ex);
			}
			return responseTO;
		}, profitabilityStudySubmissionTestParameter.getExpectedException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPpasGetCarModelVersionDetailsResponseTO responseTO = result.getResult();
		Assert.assertNotNull(responseTO);

		Set<String> errorList = responseTO.getVersionResolutionErrors().stream()
				.map(BCiLcdv16ErrorTO::getLcdv16Code)
				.collect(Collectors.toSet());
		Assert.assertEquals(errorList, profitabilityStudySubmissionTestParameter.getLcdv16ErrorList());

	}

	private BCiPpasGetCarModelVersionDetailsRequestTO createGetCarModelVersionDetailsRequest() {
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		BCigdPpasStudyIdentificationTO studyIdentificationTO = new BCcgdPpasStudyIdentificationTO();
		studyIdentificationTO.setStudyId(profitabilityStudySubmissionTestParameter.getStudyCode());
		studyIdentificationTO.setProtocolId(profitabilityStudySubmissionTestParameter.getProtocolCode());

		BCcgdPpasGetCarModelVersionDetailsRequestTO requestTO = new BCcgdPpasGetCarModelVersionDetailsRequestTO();
		requestTO.setStudyIdentification(studyIdentificationTO);
		requestTO.setLcdv16Codes(profitabilityStudySubmissionTestParameter.getLcdv16CodeList());

		return requestTO;
	}

	/**
	 * Tests {@link BCiPpasProfitabilityServerBusinessEndpoint#submitProfitabilityStudy(BCiUserBrandMarketContextTO, BCiPpasStudySubmissionRequestTO)}
	 */
	@Test
	public void testSubmitProfitabilityStudy() {
		BCiPpasStudySubmissionRequestTO ppasStudySubmissionRequestTO = createStudySubmissionRequest();
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		BCiUserBrandMarketContextTO contextTO = createContext(profitabilityStudySubmissionTestParameter);

		BCiMethodCallResult<BCiPpasStudySubmissionResponseTO> result = BCsAssert.assertMethodCall(() -> {
			BCiPpasStudySubmissionResponseTO studySubmissionResponseTO;
			try {
				studySubmissionResponseTO = ppasProfitabilityFacade.submitProfitabilityStudy(
						contextTO,
						ppasStudySubmissionRequestTO);
			}
			catch (BCxWsServerBcBusinessException ex) {
				throw new IllegalStateException(ex);
			}
			return studySubmissionResponseTO;
		}, profitabilityStudySubmissionTestParameter.getExpectedException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPpasStudySubmissionResponseTO ppasStudySubmissionResponseTO = result.getResult();
		Assert.assertNotNull(ppasStudySubmissionResponseTO);

		Set<BCnPpasStudySubmissionErrorType> studySubmissionErrorTOSet = ppasStudySubmissionResponseTO.getProtocolStudySubmissionErrors().stream()
				.map(to -> BCnPpasStudySubmissionErrorType.findByCode(to.getCode()))
				.collect(Collectors.toSet());
		Assert.assertEquals(studySubmissionErrorTOSet, profitabilityStudySubmissionTestParameter.getErrorCodeSet());

		if (!studySubmissionErrorTOSet.isEmpty()) {
			return;
		}

		List<BCiPpasStudyIdentificationTO> ppasStudyIdentificationTOList = ppasStudySubmissionResponseTO.getProtocolStudySubmissionSuccessList();
		Assert.assertFalse(ppasStudyIdentificationTOList.isEmpty());
		Assert.assertEquals(ppasStudyIdentificationTOList.size(), 1);

		BCiPpasStudyIdentificationTO ppasStudyIdentificationTO = ppasStudyIdentificationTOList.get(0);
		Assert.assertEquals(ppasStudyIdentificationTO.getProtocolId(), profitabilityStudySubmissionTestParameter.getProtocolCode());
		Assert.assertEquals(ppasStudyIdentificationTO.getStudyId(), profitabilityStudySubmissionTestParameter.getStudyCode());
	}

	private BCiPpasStudySubmissionRequestTO createStudySubmissionRequest() {
		BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter = testParameter.getProfitabilityStudySubmissionTestParameter();

		ZonedDateTime zonedDateTime = ZonedDateTime.now();
		BCcPercentOrMoneyAmountData percentOrMoneyAmountData = new BCcPercentOrMoneyAmountData(BigDecimal.ONE);
		BCcMoneyAmount moneyAmount = new BCcMoneyAmount(BigDecimal.ONE, BCnIso3CurrencyCode.EUR);

		BCigdPpasStudyRentabilityTO protocolDealRentabilityTO = new BCcgdPpasStudyRentabilityTO();
		protocolDealRentabilityTO.setEstimatedRbcvPercent(BigDecimal.TEN);
		protocolDealRentabilityTO.setEstimatedRbcvAmount(moneyAmount);
		protocolDealRentabilityTO.setTargetedRbcvAmount(moneyAmount);

		BCigdPpasStudyVariedPriceTO studyVariedPriceTO = new BCcgdPpasStudyVariedPriceTO();
		studyVariedPriceTO.setPrice(moneyAmount);
		studyVariedPriceTO.setDiscount(percentOrMoneyAmountData);

		BCigdCarValueOnBuyback carValueOnBuyback = new BCcgdCarValueOnBuyback();
		carValueOnBuyback.setOriginallyForecastedRetailPrice(moneyAmount);
		carValueOnBuyback.setPercentOfSpecificDegradation(BigDecimal.ONE);
		carValueOnBuyback.setResidualValue(BigDecimal.TEN);

		BCigdLeasingEndForBuyback leasingEndForBuyback = new BCcgdLeasingEndForBuyback();
		leasingEndForBuyback.setDurationMonths(1);
		leasingEndForBuyback.setMileage(1);

		BCigdPpasStudySubmissionBuybackDataTO buybackDataTO = new BCcgdPpasStudySubmissionBuybackDataTO();
		buybackDataTO.setBuybackProvisionPerModel(percentOrMoneyAmountData);
		buybackDataTO.setBuybackCarValue(carValueOnBuyback);
		buybackDataTO.setBuybackLeasingEnd(leasingEndForBuyback);

		BCigdPpasStudySubmissionCarModelMiscellaneousDataTO carModelMiscellaneousDataTO = new BCcgdPpasStudySubmissionCarModelMiscellaneousDataTO();
		carModelMiscellaneousDataTO.setOtherSubsidiaryBonuses(percentOrMoneyAmountData);
		carModelMiscellaneousDataTO.setPerformancePrime(percentOrMoneyAmountData);
		carModelMiscellaneousDataTO.setServiceOrContractMaintenance(moneyAmount);
		carModelMiscellaneousDataTO.setSubsidingOfFinantialRate(moneyAmount);
		carModelMiscellaneousDataTO.setTransporationCosts(moneyAmount);
		carModelMiscellaneousDataTO.setWarrantyConditions(moneyAmount);

		BCigdPpasStudyRentabilityTO studyRentabilityTO = new BCcgdPpasStudyRentabilityTO();
		studyRentabilityTO.setEstimatedRbcvPercent(BigDecimal.ONE);
		studyRentabilityTO.setEstimatedRbcvAmount(moneyAmount);
		studyRentabilityTO.setTargetedRbcvAmount(moneyAmount);

		List<BCiPpasStudySubmissionProtocolCarModelDataTO> studySubmissionProtocolCarModelDataTOList =
				profitabilityStudySubmissionTestParameter.getProfitabilityStudyCarModelTestParameterCollection().stream()
						.map(e -> {
							List<BCiCarModelOptionalEquipmentDiscount> carModelOptionalEquipmentDiscountList =
									createCarModelOptionalEquipmentDiscountList(
											e.getCarModelOptionCodeCollection(),
											percentOrMoneyAmountData,
											zonedDateTime.toLocalDate());
							List<BCiPpasStudySubmissionCarModelDiscountVersionDataTO> carModelVersionList =
									createCarModelDiscountVersionDataTOList(e.getProfitabilityStudyCarModelVersionTestParameterCollection());

							BCigdPpasStudySubmissionProtocolCarModelDataTO studySubmissionProtocolCarModelDataTO = new BCcgdPpasStudySubmissionProtocolCarModelDataTO();
							studySubmissionProtocolCarModelDataTO.setCarModelCode(e.getCarModelCode());
							studySubmissionProtocolCarModelDataTO.setDiscount(percentOrMoneyAmountData);
							studySubmissionProtocolCarModelDataTO.setDiscountType(BCnCarModelDiscountType.PRICE_LIST_WITH_OPTION);
							studySubmissionProtocolCarModelDataTO.setRestMargin(percentOrMoneyAmountData);
							studySubmissionProtocolCarModelDataTO.setFreeToMoveMargin(percentOrMoneyAmountData);
							studySubmissionProtocolCarModelDataTO.setCarModelEstimatedPotentialAnnualCarVolume(BigInteger.ONE);
							studySubmissionProtocolCarModelDataTO.setOptionalEquipmentDiscounts(carModelOptionalEquipmentDiscountList);
							studySubmissionProtocolCarModelDataTO.setVariedPrice(studyVariedPriceTO);
							studySubmissionProtocolCarModelDataTO.setBuyback(buybackDataTO);
							studySubmissionProtocolCarModelDataTO.setMiscellaneous(carModelMiscellaneousDataTO);
							studySubmissionProtocolCarModelDataTO.setVersions(carModelVersionList);
							studySubmissionProtocolCarModelDataTO.setRentability(studyRentabilityTO);
							return studySubmissionProtocolCarModelDataTO;
						})
						.collect(Collectors.toList());

		BCigdPpasStudyIdentificationTO studyIdentificationTO = new BCcgdPpasStudyIdentificationTO();
		studyIdentificationTO.setStudyId(profitabilityStudySubmissionTestParameter.getStudyCode());
		studyIdentificationTO.setProtocolId(profitabilityStudySubmissionTestParameter.getProtocolCode());

		List<BCiPpasStudySubmissionDataTO> studySubmissionDataTOList = new ArrayList<>();
		BCigdPpasStudySubmissionDataTO studySubmissionDataTO = new BCcgdPpasStudySubmissionDataTO();
		studySubmissionDataTO.setProtocolDealBuybackProvision(percentOrMoneyAmountData);
		studySubmissionDataTO.setProtocolDealRentability(protocolDealRentabilityTO);
		studySubmissionDataTO.setStudySubmissionCarModelDiscountDataList(studySubmissionProtocolCarModelDataTOList);
		studySubmissionDataTO.setStudyIdentification(studyIdentificationTO);
		studySubmissionDataTO.setProtocolEstimatedPotentialAnnualCarVolume(1);
		studySubmissionDataTOList.add(studySubmissionDataTO);

		BCigdPpasStudySubmissionRequestTO studySubmissionRequestTO = new BCcgdPpasStudySubmissionRequestTO();
		studySubmissionRequestTO.setStudySubmissionList(studySubmissionDataTOList);

		return studySubmissionRequestTO;
	}

	private List<BCiCarModelOptionalEquipmentDiscount> createCarModelOptionalEquipmentDiscountList(
			Collection<String> aCarModelOptionCodeCollection,
			BCcPercentOrMoneyAmountData aPercentOrMoneyAmountData,
			LocalDate aLocalDate) {

		List<BCiCarModelOptionalEquipmentDiscount> carModelOptionalEquipmentDiscountList =
				aCarModelOptionCodeCollection.stream()
						.map(e -> {
							BCigdCarModelOptionalEquipmentDiscount carModelDiscountVersionDataTO = new BCcgdCarModelOptionalEquipmentDiscount();
							carModelDiscountVersionDataTO.setCode(e);
							carModelDiscountVersionDataTO.setName("CM Discount Test Name");
							carModelDiscountVersionDataTO.setDiscount(aPercentOrMoneyAmountData);
							carModelDiscountVersionDataTO.setValidSince(aLocalDate);
							carModelDiscountVersionDataTO.setValidUntil(aLocalDate);
							return carModelDiscountVersionDataTO;
						})
						.collect(Collectors.toList());
		return carModelOptionalEquipmentDiscountList;
	}

	private List<BCiPpasStudySubmissionCarModelDiscountVersionDataTO> createCarModelDiscountVersionDataTOList(
			Collection<BCiProfitabilityStudyCarModelVersionTestParameter> aCarModelVersionTestParameterCollection) {

		List<BCiPpasStudySubmissionCarModelDiscountVersionDataTO> carModelDiscountVersionDataTOList =
				aCarModelVersionTestParameterCollection.stream()
						.map(e -> {
							List<BCiCarModelEquipmentIdentification> carModelEquipmentIdentificationList = e.getCarModelOptionCodeCollection().stream()
									.map(code -> {
										BCigdCarModelEquipmentIdentification carModelEquipmentIdentification = new BCcgdCarModelEquipmentIdentification();
										carModelEquipmentIdentification.setCode(code);
										return carModelEquipmentIdentification;
									})
									.collect(Collectors.toList());

							BCigdPpasStudySubmissionCarModelDiscountVersionDataTO carModelDiscountVersionDataTO =
									new BCcgdPpasStudySubmissionCarModelDiscountVersionDataTO();
							carModelDiscountVersionDataTO.setLcdv16Code(e.getCarModelVersionCode());
							carModelDiscountVersionDataTO.setSelectedForStudy(true);
							carModelDiscountVersionDataTO.setVersionEstimatedPotentialAnnualCarVolume(BigInteger.ONE);
							carModelDiscountVersionDataTO.setOptionalEquipments(carModelEquipmentIdentificationList);
							return carModelDiscountVersionDataTO;
						})
						.collect(Collectors.toList());
		return carModelDiscountVersionDataTOList;
	}

	private BCiUserBrandMarketContextTO createContext(BCiProfitabilityStudySubmissionTestParameter aTestParameter) {
		BCcgdUserBrandMarketContextTO contextTO = new BCcgdUserBrandMarketContextTO();
		contextTO.setPsaUserCode(aTestParameter.getUserIdent());
		contextTO.setMarketCode(aTestParameter.getMarketCode());
		contextTO.setBrand(aTestParameter.getBrand());
		return contextTO;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}
}

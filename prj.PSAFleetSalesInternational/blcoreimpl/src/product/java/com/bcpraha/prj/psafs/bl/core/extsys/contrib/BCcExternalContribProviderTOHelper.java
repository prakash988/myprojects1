package com.bcpraha.prj.psafs.bl.core.extsys.contrib;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;

import org.springframework.stereotype.Service;

import com.bcpraha.lib.customer.psa.ws.common.BCcPercentOrMoneyAmountData;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarValueOnBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCustomerBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdLeasingEndForBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelEquipmentBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarValueOnBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCustomerBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCiLeasingEndForBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCiProtocolBonusData;
import com.bcpraha.lib.customer.psa.ws.pms.BCiProtocolBonusIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarModelEquipmentBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarValueOnBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCustomerBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdLeasingEndForBuyback;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdProtocolBonusData;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdProtocolBonusIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusLevel;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusRecipient;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusType;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBuybackType;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolInvoicingLevel;
import com.bcpraha.lib.customer.psa.ws.ppas.BCnPpasCustomerActivityKind;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyCommonBuybackDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyCommonCarModelMiscellaneousDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonBuybackDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonCarModelMiscellaneousDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyCommonBuybackDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyCommonCarModelMiscellaneousDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyCommonProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCigdPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCigdPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCigdPpasStudyInitiationDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCigdPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCnPpasStudyInitiationType;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProviderTOHelper;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolRequestCarModelEffectiveData;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalContribProviderTOHelper}
 * </p>
 * <p>
 * Description: The external Contrib provider TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.02.2022 13:07
 */
@Service
public class BCcExternalContribProviderTOHelper extends BCcExternalCommonProviderTOHelper {

	private static final Map<String, BCnPpasCustomerActivityKind> CUSTOMER_ACTIVITY_KIND_MAP;

	static {
		Map<String, BCnPpasCustomerActivityKind> customerActivityKindMap = new HashMap<>();

		customerActivityKindMap.put("Local Account", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Local Prescriber", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Key Account", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("Prescriber", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("Partner", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("Local Long Term Rental", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Long Term Rental", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("Short Term Rental", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("Local Short Term Rental", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Small B2B", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Self-employed", BCnPpasCustomerActivityKind.FLEET_DEALER_NETWORK);
		customerActivityKindMap.put("Campers", BCnPpasCustomerActivityKind.KEY_ACCOUNT);
		customerActivityKindMap.put("International Key Account", BCnPpasCustomerActivityKind.KEY_ACCOUNT);

		CUSTOMER_ACTIVITY_KIND_MAP = customerActivityKindMap;
	}

	/**
	 * Fills {@link BCiUserBrandMarketContextTO}
	 *
	 * @param aUserBrandMarketContextTO TO to fill
	 * @param aMarketMandantEO the market mandant
	 * @param aUserIdent the user identification
	 * @return Filled TO
	 */
	public BCigdUserBrandMarketContextTO fillUserBrandMarketContextTO(
			BCigdUserBrandMarketContextTO aUserBrandMarketContextTO,
			BCcMarketMandantEO aMarketMandantEO,
			String aUserIdent) {

		BCcMarketEO marketEO = aMarketMandantEO.getMarket();
		BCnStellantisBrand brand = resolveStellantisBrand(aMarketMandantEO.getMandant().getMandant());

		aUserBrandMarketContextTO.setMarketCode(marketEO.getMarketCode());
		aUserBrandMarketContextTO.setBrand(brand);
		aUserBrandMarketContextTO.setPsaUserCode(aUserIdent);

		return aUserBrandMarketContextTO;
	}

	private BCnStellantisBrand resolveStellantisBrand(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return BCnStellantisBrand.PEUGEOT;
		case CITROEN:
		case DS:
			return BCnStellantisBrand.CITROEN;
		case OPEL:
		case VAUXHALL:
			return BCnStellantisBrand.OPEL_VAUXHALL;

		default:
			throw new IllegalStateException("Unknown mandant [" + aMandant + "]!");
		}

	}

	/**
	 * Fills {@link BCiPpasStudyInitiationRequestTO}
	 *
	 * @param aStudyInitiationRequestTO TO to fill
	 * @param aProfitabilityStudyEO the source data
	 * @param aStudyStatusInitiationList the list of the study status initiations
	 * @return Filled TO
	 */
	public BCigdPpasStudyInitiationRequestTO fillStudyInitiationRequestTO(
			BCigdPpasStudyInitiationRequestTO aStudyInitiationRequestTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			List<BCiPpasStudyInitiationDataTO> aStudyStatusInitiationList) {

		BCnPpasStudyInitiationType studyInitiationType = resolveStudyInitiationType(aProfitabilityStudyEO.getProfitabilityStudyType());

		aStudyInitiationRequestTO.setInitiationType(studyInitiationType);
		aStudyInitiationRequestTO.setRequestedEvaluationOfStudyIdsForResponse(BCnPpasStudyInitiationType.MANUAL_SIMULATION.equals(
				studyInitiationType));
		aStudyInitiationRequestTO.setStudyStatusInitiations(aStudyStatusInitiationList);

		return aStudyInitiationRequestTO;
	}

	private BCnPpasStudyInitiationType resolveStudyInitiationType(BCnProfitabilityStudyType aProfitabilityStudyType) {

		if (BCnProfitabilityStudyType.AUTOMATIC.equals(aProfitabilityStudyType)) {
			return BCnPpasStudyInitiationType.AUTOMATIC_ENGAGED;
		}
		else if (BCnProfitabilityStudyType.MANUAL.equals(aProfitabilityStudyType)) {
			return BCnPpasStudyInitiationType.MANUAL_SIMULATION;
		}
		else if (BCnProfitabilityStudyType.HISTORICAL.equals(aProfitabilityStudyType)) {
			throw new IllegalArgumentException("The legacy manual study is not supported!");
		}
		else {
			throw new IllegalStateException("Unknown profitability study type [" + aProfitabilityStudyType + "]!");
		}
	}

	/**
	 * Fills {@link BCiPpasStudyInitiationDataTO}
	 *
	 * @param aStudyInitiationDataTO TO to fill
	 * @param aProfitabilityStudyEO the protocol EO
	 * @param aStudyInitiationCarModelDataList the list of the car model data
	 * @return the filled TO
	 */
	public BCigdPpasStudyInitiationDataTO fillStudyInitiationDataTO(
			BCigdPpasStudyInitiationDataTO aStudyInitiationDataTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> aStudyInitiationCarModelDataList) {

		BCcProtocolEO protocolEO = aProfitabilityStudyEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = aProfitabilityStudyEO.getProtocolRequest();
		BCiCustomerBasicData customerBasicData = fillCustomerBasicData(new BCcgdCustomerBasicData(), protocolEO.getCustomer());

		BigInteger totalCarCount = aStudyInitiationCarModelDataList.stream().map(BCiPpasStudyCommonProtocolCarModelDataTO::getCarModelEstimatedPotentialAnnualCarVolume).filter(
				Objects::nonNull).reduce(BigInteger::add).orElse(null);

		aStudyInitiationDataTO.setProtocolId(protocolEO.getProtocolCode());
		aStudyInitiationDataTO.setProtocolValidityPeriod(createDateInterval(
				protocolRequestEO != null ? protocolRequestEO.getEffectiveProtocolValidSince() : protocolEO.getValidSince(),
				protocolRequestEO != null ? protocolRequestEO.getEffectiveProtocolValidUntil() : protocolEO.getValidUntil()));
		aStudyInitiationDataTO.setProtocolInvoicing(resolveProtocolInvoicingLevel(protocolEO));
		aStudyInitiationDataTO.setBuybackType(resolveProtocolBuybackType(protocolEO));
		aStudyInitiationDataTO.setActivityKind(resolveCustomerActivityKind(protocolEO.getCustomer()));
		aStudyInitiationDataTO.setCustomerBasicData(customerBasicData);
		aStudyInitiationDataTO.setProtocolEstimatedPotentialAnnualCarVolume(totalCarCount == null ? null : totalCarCount.intValue());
		aStudyInitiationDataTO.setStudyInitiationCarModelDiscountDataList(aStudyInitiationCarModelDataList);

		return aStudyInitiationDataTO;
	}

	private BCnProtocolInvoicingLevel resolveProtocolInvoicingLevel(BCcProtocolEO aProtocolEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolSalesType protocolSalesType = protocolTypeEO.getProtocolSalesType();

		if (BCnProtocolSalesType.DIRECT.equals(protocolSalesType)) {
			return BCnProtocolInvoicingLevel.BRAND;
		}
		else {
			return BCnProtocolInvoicingLevel.DEALER;
		}
	}

	private BCnProtocolBuybackType resolveProtocolBuybackType(BCcProtocolEO aProtocolEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		switch (protocolTypeEO.getProtocolBuybackType()) {
		case NO_BUYBACK:
			return BCnProtocolBuybackType.NO_BUYBACK;
		case LONG_TERM_LEASER:
			return BCnProtocolBuybackType.LONG_TIME_LEASING;
		case SHORT_TERM_LEASER:
			return BCnProtocolBuybackType.SHORT_TIME_LEASING;
		default:
			throw new IllegalStateException("Unknown protocol buyback type [" + protocolTypeEO.getProtocolBuybackType() + "]!");
		}

	}

	private BCnPpasCustomerActivityKind resolveCustomerActivityKind(BCcCustomerEO aCustomerEO) {

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();
		String customerBusinessTypeCode = customerBusinessTypeEO.getCustomerBusinessTypeCode();

		BCnPpasCustomerActivityKind customerActivityKind = CUSTOMER_ACTIVITY_KIND_MAP.get(customerBusinessTypeCode);
		if (customerActivityKind == null) {
			throw new IllegalStateException("Unknown customer business type code [" + customerBusinessTypeCode + "]!");
		}

		return customerActivityKind;
	}

	/**
	 * Fills {@link BCiCustomerBasicData}
	 *
	 * @param aCustomerBasicData TO to fill
	 * @param aCustomerEO the customer EO
	 * @return filled TO
	 */
	public BCigdCustomerBasicData fillCustomerBasicData(BCigdCustomerBasicData aCustomerBasicData, BCcCustomerEO aCustomerEO) {

		aCustomerBasicData.setFleetsalesCustomerId(aCustomerEO.getCustomerCode());
		aCustomerBasicData.setNationalId(aCustomerEO.getCustomerNationalIdent());
		aCustomerBasicData.setNationalIdType(null);
		aCustomerBasicData.setCustomerLegalName(aCustomerEO.getCustomerLegalName());

		return aCustomerBasicData;
	}

	/**
	 * Fills {{@link BCiPpasStudyCommonProtocolCarModelDataTO}}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aCurrencyEO currency EO
	 * @param aProtocolCarModelEO the protocol car model EO
	 * @param aCarModelEO the car model EO
	 * @param aProtocolCarModelOptionDataList list of protocol car model option data
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonProtocolCarModelDataTO fillStudyCommonProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDataTO aProtocolCarModelDataTO,
			BCcCurrencyEO aCurrencyEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcCarModelEO aCarModelEO,
			List<BCiCarModelOptionalEquipmentDiscount> aProtocolCarModelOptionDataList) {

		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO =
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getProfitabilityStudyCarModel();

		fillStudyCommonProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aCarModelEO,
				profitabilityStudyCarModelEO,
				aCurrencyEO,
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getCarCount(),
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getDiscountType(),
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getDiscount(),
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getDealerRestMargin(),
				aProtocolCarModelEO == null ? null : aProtocolCarModelEO.getDealerRestMarginAmount(),
				aProtocolCarModelOptionDataList);

		return aProtocolCarModelDataTO;
	}

	/**
	 * Fills {{@link BCiPpasStudyCommonProtocolCarModelDataTO}}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aProtocolRequestCarModelEO the protocol request car model EO
	 * @param aCarModelEO the car model EO
	 * @param aProfitabilityStudyCarModelEO the profitability study car model EO
	 * @param aProtocolRequestCarModelEffectiveData effective protocol car model data
	 * @param aProtocolCarModelOptionDataList list of protocol car model option data
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonProtocolCarModelDataTO fillStudyCommonProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDataTO aProtocolCarModelDataTO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcCarModelEO aCarModelEO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiProtocolRequestCarModelEffectiveData aProtocolRequestCarModelEffectiveData,
			List<BCiCarModelOptionalEquipmentDiscount> aProtocolCarModelOptionDataList) {

		BCcCurrencyEO currencyEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol().getMarket().getCurrency();

		fillStudyCommonProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aCarModelEO,
				aProfitabilityStudyCarModelEO,
				currencyEO,
				aProtocolRequestCarModelEffectiveData.getCarCount(),
				aProtocolRequestCarModelEffectiveData.getDiscountType(),
				aProtocolRequestCarModelEffectiveData.getDiscount(),
				aProtocolRequestCarModelEffectiveData.getDealerRestMargin(),
				aProtocolRequestCarModelEffectiveData.getDealerRestMarginAmount(),
				aProtocolCarModelOptionDataList);

		return aProtocolCarModelDataTO;
	}

	private BCigdPpasStudyCommonProtocolCarModelDataTO fillStudyCommonProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDataTO aProtocolCarModelDataTO,
			BCcCarModelEO aCarModelEO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO,
			Integer aCarCount,
			BCnDiscountType aDiscountType,
			BigDecimal aDiscount,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount,
			List<BCiCarModelOptionalEquipmentDiscount> aProtocolCarModelOptionDataList) {

		BCiPpasStudyVariedPriceTO studyVariedPriceTO = aProfitabilityStudyCarModelEO == null
				? null
				: fillStudyVariedPriceTO(
						new BCcgdPpasStudyVariedPriceTO(),
						aProfitabilityStudyCarModelEO,
						aCurrencyEO);

		aProtocolCarModelDataTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aProtocolCarModelDataTO.setDiscountType(resolveCarModelDiscountType(aDiscountType));
		aProtocolCarModelDataTO.setDiscount(createPercentOrMoneyAmountData(aDiscount, null, aCurrencyEO));
		aProtocolCarModelDataTO.setRestMargin(createPercentOrMoneyAmountData(
				aDealerRestMargin,
				aDealerRestMarginAmount,
				aCurrencyEO));
		aProtocolCarModelDataTO.setFreeToMoveMargin(aProfitabilityStudyCarModelEO == null
				? null
				: createPercentOrMoneyAmountData(
						aProfitabilityStudyCarModelEO.getF2mRestMargin(),
						aProfitabilityStudyCarModelEO.getF2mRestMarginAmount(),
						aCurrencyEO));
		aProtocolCarModelDataTO.setCarModelEstimatedPotentialAnnualCarVolume(aCarCount == null ? null : BigInteger.valueOf(aCarCount));
		aProtocolCarModelDataTO.setVariedPrice(studyVariedPriceTO);
		aProtocolCarModelDataTO.setOptionalEquipmentDiscounts(aProtocolCarModelOptionDataList);

		return aProtocolCarModelDataTO;
	}

	private BCnCarModelDiscountType resolveCarModelDiscountType(BCnDiscountType aDiscountType) {

		if (aDiscountType == null) {
			return null;
		}

		switch (aDiscountType) {
		case DISCOUNT_WITH_OPTIONS:
			return BCnCarModelDiscountType.PRICE_LIST_WITH_OPTION;
		case DISCOUNT_WITHOUT_OPTIONS:
			return BCnCarModelDiscountType.PRICE_LIST_WITHOUT_OPTION;
		default:
			throw new IllegalStateException("Unknown discount type [" + aDiscountType + "]!");
		}

	}

	/**
	 * Fills {@link BCiPpasStudyVariedPriceTO}
	 *
	 * @param aStudyVariedPriceTO TO to fill
	 * @return Filled TO
	 */
	private BCigdPpasStudyVariedPriceTO fillStudyVariedPriceTO(
			BCigdPpasStudyVariedPriceTO aStudyVariedPriceTO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO) {

		BCcPercentOrMoneyAmountData discount = createPercentOrMoneyAmountData(
				aProfitabilityStudyCarModelEO.getVariedPriceDiscount(),
				aProfitabilityStudyCarModelEO.getVariedPriceDiscountAmount(),
				aCurrencyEO);

		BCcMoneyAmount price = createMoneyAmount(aProfitabilityStudyCarModelEO.getVariedPrice(), aCurrencyEO);

		aStudyVariedPriceTO.setDiscount(discount);
		aStudyVariedPriceTO.setPrice(price);

		return aStudyVariedPriceTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonProtocolCarModelDetailDataTO}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aProtocolCarModelEO the protocol car model EO
	 * @param aCarModelEO the car model EO
	 * @param aExternalCarLineEO the external car line EO
	 * @param aProtocolCarModelOptionDataList list of protocol car model option data
	 * @param aStudyInitiationProtocolCarModelVersionDataList list of study initiation protocol car model version data
	 * @return Filled TO
	 */
	public BCigdPpasStudyCommonProtocolCarModelDetailDataTO fillStudyInitiationProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDetailDataTO aProtocolCarModelDataTO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			List<BCiCarModelOptionalEquipmentDiscount> aProtocolCarModelOptionDataList,
			List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> aStudyInitiationProtocolCarModelVersionDataList) {

		BCcCurrencyEO currencyEO = aProtocolCarModelEO.getProtocol().getMarket().getCurrency();
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = aProtocolCarModelEO.getProfitabilityStudyCarModel();

		fillStudyCommonProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				currencyEO,
				aProtocolCarModelEO,
				aCarModelEO,
				aProtocolCarModelOptionDataList);
		fillStudyInitiationProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aCarModelEO,
				aExternalCarLineEO,
				profitabilityStudyCarModelEO,
				currencyEO,
				aStudyInitiationProtocolCarModelVersionDataList);

		return aProtocolCarModelDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonProtocolCarModelDetailDataTO}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aCurrencyEO currency EO
	 * @param aCarModelEO car model EO
	 * @param aExternalCarLineEO external car line EO
	 * @param aStudyInitiationProtocolCarModelVersionDataList study initiation protocol car model version data list
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonProtocolCarModelDetailDataTO fillStudyInitiationProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDetailDataTO aProtocolCarModelDataTO,
			BCcCurrencyEO aCurrencyEO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> aStudyInitiationProtocolCarModelVersionDataList) {

		fillStudyCommonProtocolCarModelDataTO(aProtocolCarModelDataTO, aCurrencyEO, null, aCarModelEO, Collections.emptyList());
		fillStudyInitiationProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aCarModelEO,
				aExternalCarLineEO,
				null,
				aCurrencyEO,
				aStudyInitiationProtocolCarModelVersionDataList);

		return aProtocolCarModelDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonProtocolCarModelDetailDataTO}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aProtocolRequestCarModelEO the protocol request car model EO
	 * @param aCarModelEO the car model EO
	 * @param aExternalCarLineEO the external car line EO
	 * @param aProfitabilityStudyCarModelEO the profitability study car model EO
	 * @param aProtocolRequestCarModelEffectiveData effective protocol request car model data
	 * @param aProtocolCarModelOptionDataList list of protocol car model option data
	 * @param aStudyInitiationProtocolCarModelVersionDataList list of study initiation protocol car model version data
	 * @return Filled TO
	 */
	public BCigdPpasStudyCommonProtocolCarModelDetailDataTO fillStudyInitiationProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDetailDataTO aProtocolCarModelDataTO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiProtocolRequestCarModelEffectiveData aProtocolRequestCarModelEffectiveData,
			List<BCiCarModelOptionalEquipmentDiscount> aProtocolCarModelOptionDataList,
			List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> aStudyInitiationProtocolCarModelVersionDataList) {

		BCcCurrencyEO currencyEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol().getMarket().getCurrency();

		fillStudyCommonProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aProtocolRequestCarModelEO,
				aCarModelEO,
				aProfitabilityStudyCarModelEO,
				aProtocolRequestCarModelEffectiveData,
				aProtocolCarModelOptionDataList);

		fillStudyInitiationProtocolCarModelDataTO(
				aProtocolCarModelDataTO,
				aCarModelEO,
				aExternalCarLineEO,
				aProfitabilityStudyCarModelEO,
				currencyEO,
				aStudyInitiationProtocolCarModelVersionDataList);

		return aProtocolCarModelDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonProtocolCarModelDetailDataTO}
	 *
	 * @param aProtocolCarModelDataTO TO to fill
	 * @param aCarModelEO the car model EO
	 * @param aExternalCarLineEO the external car line EO
	 * @param aProfitabilityStudyCarModelEO the profitability study car model EO
	 * @param aCurrencyEO the currency EO
	 * @param aStudyInitiationProtocolCarModelVersionDataList list of study initiation protocol car model version data
	 * @return Filled TO
	 */
	private BCigdPpasStudyCommonProtocolCarModelDetailDataTO fillStudyInitiationProtocolCarModelDataTO(
			BCigdPpasStudyCommonProtocolCarModelDetailDataTO aProtocolCarModelDataTO,
			BCcCarModelEO aCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO,
			List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> aStudyInitiationProtocolCarModelVersionDataList) {

		BCiPpasStudyCommonBuybackDetailDataTO studyInitiationBuybackDataTO = fillStudyInitiationBuybackDataTO(
				new BCcgdPpasStudyCommonBuybackDetailDataTO(),
				aProfitabilityStudyCarModelEO,
				aCurrencyEO);

		BCiPpasStudyCommonCarModelMiscellaneousDetailDataTO studyInitiationCarModelMiscellaneousDataTO = fillStudyInitiationCarModelMiscellaneousDataTO(
				new BCcgdPpasStudyCommonCarModelMiscellaneousDetailDataTO(),
				aProfitabilityStudyCarModelEO,
				aCurrencyEO);

		aProtocolCarModelDataTO.setCarModelName(aCarModelEO.getCarModelName());
		aProtocolCarModelDataTO.setCarModelRange(aExternalCarLineEO == null ? null : aExternalCarLineEO.getCarLineName());
		aProtocolCarModelDataTO.setBuyback(studyInitiationBuybackDataTO);
		aProtocolCarModelDataTO.setMiscellaneous(studyInitiationCarModelMiscellaneousDataTO);
		aProtocolCarModelDataTO.setVersions(aStudyInitiationProtocolCarModelVersionDataList);

		return aProtocolCarModelDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonBuybackDetailDataTO}
	 *
	 * @param aStudyInitiationBuybackDataTO TO to fill
	 * @return Filled TO
	 */
	private BCigdPpasStudyCommonBuybackDetailDataTO fillStudyInitiationBuybackDataTO(
			BCigdPpasStudyCommonBuybackDetailDataTO aStudyInitiationBuybackDataTO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO) {

		BCiLeasingEndForBuyback leasingEndForBuyback = fillLeasingEndForBuyback(
				new BCcgdLeasingEndForBuyback(),
				aProfitabilityStudyCarModelEO);

		BCiCarValueOnBuyback carValueOnBuyback = fillCarValueOnBuyback(
				new BCcgdCarValueOnBuyback(),
				aProfitabilityStudyCarModelEO,
				aCurrencyEO);

		aStudyInitiationBuybackDataTO.setBuybackLeasingEnd(leasingEndForBuyback);
		aStudyInitiationBuybackDataTO.setBuybackCarValue(carValueOnBuyback);

		return aStudyInitiationBuybackDataTO;
	}

	/**
	 * Fills {BCiLeasingEndForBuyback}
	 *
	 * @param aLeasingEndForBuyback TO to fill
	 * @param aProfitabilityStudyCarModelEO the profitability study car model
	 * @return Filled TO
	 */
	private BCigdLeasingEndForBuyback fillLeasingEndForBuyback(
			BCigdLeasingEndForBuyback aLeasingEndForBuyback,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO) {

		aLeasingEndForBuyback.setDurationMonths(
				aProfitabilityStudyCarModelEO == null ? null : aProfitabilityStudyCarModelEO.getMinimalRetentionInMonths());
		aLeasingEndForBuyback.setMileage(aProfitabilityStudyCarModelEO == null ? null : aProfitabilityStudyCarModelEO.getMaximalMileage());

		return aLeasingEndForBuyback;
	}

	/**
	 * Fills {BCiCarValueOnBuyback}
	 *
	 * @param aCarValueOnBuyback TO to fill
	 * @param aProfitabilityStudyCarModelEO the profitability study car model
	 * @param aCurrencyEO the currency
	 * @return Filled TO
	 */
	private BCigdCarValueOnBuyback fillCarValueOnBuyback(
			BCigdCarValueOnBuyback aCarValueOnBuyback,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO) {

		BCcMoneyAmount originallyForecastedPrice = aProfitabilityStudyCarModelEO == null
				? null
				: createMoneyAmount(aProfitabilityStudyCarModelEO.getOriginallyForecastedPrice(), aCurrencyEO);

		aCarValueOnBuyback.setResidualValue(
				aProfitabilityStudyCarModelEO == null ? null : aProfitabilityStudyCarModelEO.getResidualValuePercentage());
		aCarValueOnBuyback.setOriginallyForecastedRetailPrice(originallyForecastedPrice);
		aCarValueOnBuyback.setPercentOfSpecificDegradation(
				aProfitabilityStudyCarModelEO == null ? null : aProfitabilityStudyCarModelEO.getSpecificDegradationPercentage());

		return aCarValueOnBuyback;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonCarModelMiscellaneousDetailDataTO}
	 *
	 * @param aStudyInitiationCarModelMiscellaneousDataTO TO to fill
	 * @param aProfitabilityStudyCarModelEO the profitability study car model
	 * @param aCurrencyEO the currency
	 * @return Filled TO
	 */
	private BCigdPpasStudyCommonCarModelMiscellaneousDetailDataTO fillStudyInitiationCarModelMiscellaneousDataTO(
			BCigdPpasStudyCommonCarModelMiscellaneousDetailDataTO aStudyInitiationCarModelMiscellaneousDataTO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcCurrencyEO aCurrencyEO) {

		BCcMoneyAmount subsidingOfFinancingRate = aProfitabilityStudyCarModelEO == null
				? null
				: createMoneyAmount(aProfitabilityStudyCarModelEO.getSubsidingOfFinancingRate(), aCurrencyEO);
		BCcMoneyAmount serviceContractMaintenance = aProfitabilityStudyCarModelEO == null
				? null
				: createMoneyAmount(aProfitabilityStudyCarModelEO.getServiceContractMaintenanceAmount(), aCurrencyEO);
		BCcMoneyAmount warrantyConditions = aProfitabilityStudyCarModelEO == null
				? null
				: createMoneyAmount(aProfitabilityStudyCarModelEO.getWarrantyConditionsAmount(), aCurrencyEO);
		BCcMoneyAmount transportationCosts = aProfitabilityStudyCarModelEO == null
				? null
				: createMoneyAmount(aProfitabilityStudyCarModelEO.getTransportationCost(), aCurrencyEO);

		BCcPercentOrMoneyAmountData otherSubsidiaryBonuses = aProfitabilityStudyCarModelEO == null
				? null
				: createPercentOrMoneyAmountData(
						aProfitabilityStudyCarModelEO.getOtherSubsidiaryBonusPercentage(),
						aProfitabilityStudyCarModelEO.getOtherSubsidiaryBonusAmount(),
						aCurrencyEO);

		BCcPercentOrMoneyAmountData performancePrime = aProfitabilityStudyCarModelEO == null
				? null
				: createPercentOrMoneyAmountData(
						aProfitabilityStudyCarModelEO.getPerformancePrimePercentage(),
						aProfitabilityStudyCarModelEO.getPerformancePrimeAmount(),
						aCurrencyEO);

		aStudyInitiationCarModelMiscellaneousDataTO.setSubsidingOfFinantialRate(subsidingOfFinancingRate);
		aStudyInitiationCarModelMiscellaneousDataTO.setServiceOrContractMaintenance(serviceContractMaintenance);
		aStudyInitiationCarModelMiscellaneousDataTO.setWarrantyConditions(warrantyConditions);
		aStudyInitiationCarModelMiscellaneousDataTO.setTransporationCosts(transportationCosts);
		aStudyInitiationCarModelMiscellaneousDataTO.setOtherSubsidiaryBonuses(otherSubsidiaryBonuses);
		aStudyInitiationCarModelMiscellaneousDataTO.setPerformancePrime(performancePrime);

		return aStudyInitiationCarModelMiscellaneousDataTO;
	}

	/**
	 * Fill {@link BCiCarModelOptionalEquipmentDiscount}
	 *
	 * @param aProtocolCarModelOptionData TO to fill
	 * @param aProtocolCarModelOptionEO protocol car model option EO
	 * @return filled TO
	 */
	public BCigdCarModelOptionalEquipmentDiscount fillCarModelOptionalEquipmentDiscount(
			BCigdCarModelOptionalEquipmentDiscount aProtocolCarModelOptionData,
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {

		BCcCurrencyEO currencyEO = aProtocolCarModelOptionEO.getProtocolCarModel().getProtocol().getMarket().getCurrency();

		fillCarModelOptionalEquipmentDiscount(
				aProtocolCarModelOptionData,
				aProtocolCarModelOptionEO.getCarModelOption(),
				aProtocolCarModelOptionEO.getDiscount(),
				aProtocolCarModelOptionEO.getDiscountAmount(),
				currencyEO);

		return aProtocolCarModelOptionData;
	}

	/**
	 * fills {@link BCiCarModelOptionalEquipmentDiscount}
	 *
	 * @param aProtocolCarModelOptionData To to fill
	 * @param aProtocolRequestCarModelOptionEO protocol request car model option EO
	 * @return filled TO
	 */
	public BCigdCarModelOptionalEquipmentDiscount fillCarModelOptionalEquipmentDiscount(
			BCigdCarModelOptionalEquipmentDiscount aProtocolCarModelOptionData,
			BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO) {

		BCcCurrencyEO currencyEO = aProtocolRequestCarModelOptionEO.getProtocolRequestCarModel().getProtocolRequest().getProtocol().getMarket().getCurrency();

		fillCarModelOptionalEquipmentDiscount(
				aProtocolCarModelOptionData,
				aProtocolRequestCarModelOptionEO.getCarModelOption(),
				aProtocolRequestCarModelOptionEO.getDiscount(),
				aProtocolRequestCarModelOptionEO.getDiscountAmount(),
				currencyEO);

		return aProtocolCarModelOptionData;
	}

	/**
	 * fills {@link BCiCarModelOptionalEquipmentDiscount}
	 *
	 * @param aProtocolCarModelOptionData TO to fill
	 * @param aCarModelOptionEO car model option EO
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aCurrencyEO currency EO
	 * @return filled TO
	 */
	public BCigdCarModelOptionalEquipmentDiscount fillCarModelOptionalEquipmentDiscount(
			BCigdCarModelOptionalEquipmentDiscount aProtocolCarModelOptionData,
			BCcCarModelOptionEO aCarModelOptionEO,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			BCcCurrencyEO aCurrencyEO) {

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aCarModelOptionEO.getExternalCarModelOption();

		TimeZone timeZone = BCsLocaleContextHolder.getTimeZone();

		BCcPercentOrMoneyAmountData discount = createPercentOrMoneyAmountData(aDiscount, aDiscountAmount, aCurrencyEO);

		LocalDate validSince = aCarModelOptionEO.getValidSince() == null
				? null
				: aCarModelOptionEO.getValidSince().toInstant().atZone(timeZone.toZoneId()).toLocalDate();

		LocalDate validUntil = aCarModelOptionEO.getValidUntil() == null
				? null
				: aCarModelOptionEO.getValidUntil().toInstant().atZone(timeZone.toZoneId()).toLocalDate();

		fillCarModelEquipmentBasicData(
				aProtocolCarModelOptionData,
				externalCarModelOptionEO.getCarModelOptionCode(),
				externalCarModelOptionEO.getCarModelOptionName());

		aProtocolCarModelOptionData.setDiscount(discount);
		aProtocolCarModelOptionData.setValidSince(validSince);
		aProtocolCarModelOptionData.setValidUntil(validUntil);

		return aProtocolCarModelOptionData;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO}
	 *
	 * @param aStudyInitiationProtocolCarModelVersionDataTO TO to fill
	 * @param aProtocolCarModelVersionEO protocol car model version EO
	 * @param aProtocolCarModelOptionDataList protocol car model option data list
	 * @param aProtocolBonusDataList protocol bonus data list
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO fillStudyInitiationCarModelDiscountVersionDataTO(
			BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO aStudyInitiationProtocolCarModelVersionDataTO,
			BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO,
			List<BCiCarModelEquipmentBasicData> aProtocolCarModelOptionDataList,
			List<BCiProtocolBonusData> aProtocolBonusDataList) {

		fillStudyInitiationCarModelDiscountVersionDataTO(
				aStudyInitiationProtocolCarModelVersionDataTO,
				aProtocolCarModelVersionEO.getCarModelVersion(),
				aProtocolCarModelVersionEO.getSelected(),
				aProtocolCarModelVersionEO.getCarCount(),
				aProtocolCarModelOptionDataList,
				aProtocolBonusDataList);

		return aStudyInitiationProtocolCarModelVersionDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO}
	 *
	 * @param aStudyInitiationProtocolCarModelVersionDataTO TO to fill
	 * @param aProtocolRequestCarModelVersionEO protocol request car model version EO
	 * @param aProtocolCarModelOptionDataList protocol car model option data list
	 * @param aProtocolBonusDataList protocol bonus data list
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO fillStudyInitiationCarModelDiscountVersionDataTO(
			BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO aStudyInitiationProtocolCarModelVersionDataTO,
			BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO,
			List<BCiCarModelEquipmentBasicData> aProtocolCarModelOptionDataList,
			List<BCiProtocolBonusData> aProtocolBonusDataList) {

		fillStudyInitiationCarModelDiscountVersionDataTO(
				aStudyInitiationProtocolCarModelVersionDataTO,
				aProtocolRequestCarModelVersionEO.getCarModelVersion(),
				aProtocolRequestCarModelVersionEO.getSelected(),
				aProtocolRequestCarModelVersionEO.getCarCount(),
				aProtocolCarModelOptionDataList,
				aProtocolBonusDataList);

		return aStudyInitiationProtocolCarModelVersionDataTO;
	}

	/**
	 * Fills {@link BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO}
	 *
	 * @param aStudyInitiationProtocolCarModelVersionDataTO TO to fill
	 * @param aCarModelVersionEO car model version EO
	 * @param aProtocolCarModelOptionDataList protocol car model option data list
	 * @param aProtocolBonusDataList protocol bonus data list
	 * @return filled TO
	 */
	public BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO fillStudyInitiationCarModelDiscountVersionDataTO(
			BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO aStudyInitiationProtocolCarModelVersionDataTO,
			BCcCarModelVersionEO aCarModelVersionEO,
			List<BCiCarModelEquipmentBasicData> aProtocolCarModelOptionDataList,
			List<BCiProtocolBonusData> aProtocolBonusDataList) {

		fillStudyInitiationCarModelDiscountVersionDataTO(
				aStudyInitiationProtocolCarModelVersionDataTO,
				aCarModelVersionEO,
				false,
				null,
				aProtocolCarModelOptionDataList,
				aProtocolBonusDataList);

		return aStudyInitiationProtocolCarModelVersionDataTO;
	}

	private BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO fillStudyInitiationCarModelDiscountVersionDataTO(
			BCigdPpasStudyCommonCarModelDiscountVersionDetailDataTO aStudyInitiationProtocolCarModelVersionDataTO,
			BCcCarModelVersionEO aCarModelVersionEO,
			boolean aIsSelected,
			Integer aCarCount,
			List<BCiCarModelEquipmentBasicData> aProtocolCarModelOptionDataList,
			List<BCiProtocolBonusData> aProtocolBonusDataList) {

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();

		aStudyInitiationProtocolCarModelVersionDataTO.setLcdv16Code(externalCarModelVersionEO.getCarModelVersionCode());
		aStudyInitiationProtocolCarModelVersionDataTO.setSelectedForStudy(aIsSelected);
		aStudyInitiationProtocolCarModelVersionDataTO.setVersionEstimatedPotentialAnnualCarVolume(
				aCarCount == null ? null : BigInteger.valueOf(aCarCount));

		aStudyInitiationProtocolCarModelVersionDataTO.setOptionalEquipments(
				aProtocolCarModelOptionDataList == null ? Collections.emptyList() : aProtocolCarModelOptionDataList);
		aStudyInitiationProtocolCarModelVersionDataTO.setBonuses(
				aProtocolBonusDataList == null ? Collections.emptyList() : aProtocolBonusDataList);

		return aStudyInitiationProtocolCarModelVersionDataTO;
	}

	/**
	 * Fills {@link BCiProtocolBonusData}
	 *
	 * @param aProtocolBonusData TO to fill
	 * @param aProtocolBonusIdentification protocol bonus identification
	 * @param aBonusAmount bonus amount
	 * @param aCurrencyEO currency EO
	 * @param aBonusPercent bonus in percent
	 * @return filled TO
	 */
	public BCigdProtocolBonusData fillProtocolBonusData(
			BCigdProtocolBonusData aProtocolBonusData,
			BCiProtocolBonusIdentification aProtocolBonusIdentification,
			BigDecimal aBonusAmount,
			BCcCurrencyEO aCurrencyEO,
			BigDecimal aBonusPercent) {

		aProtocolBonusData.setBonusId(aProtocolBonusIdentification);
		aProtocolBonusData.setBonusAmount(createMoneyAmount(aBonusAmount, aCurrencyEO));
		aProtocolBonusData.setBonusPercent(aBonusPercent);

		return aProtocolBonusData;
	}

	/**
	 * Fills {@link BCiProtocolBonusIdentification}
	 *
	 * @param aProtocolBonusIdentification TO to fill
	 * @param aBonusLevel bonus level
	 * @param aBonusRecipient bonus recipient
	 * @param aBonusType bonus type
	 * @return filled TO
	 */
	public BCigdProtocolBonusIdentification fillProtocolBonusIdentification(
			BCigdProtocolBonusIdentification aProtocolBonusIdentification,
			BCnProtocolBonusLevel aBonusLevel,
			BCnProtocolBonusRecipient aBonusRecipient,
			BCnProtocolBonusType aBonusType) {

		aProtocolBonusIdentification.setBonusLevel(aBonusLevel);
		aProtocolBonusIdentification.setBonusRecipient(aBonusRecipient);
		aProtocolBonusIdentification.setBonusType(aBonusType);

		return aProtocolBonusIdentification;
	}

	/**
	 * fills {@link BCiCarModelEquipmentBasicData}
	 *
	 * @param aCarModelEquipmentBasicData TO to fill
	 * @param aCode car model option code
	 * @param aName car model option name
	 * @return filled TO
	 */
	public BCigdCarModelEquipmentBasicData fillCarModelEquipmentBasicData(
			BCigdCarModelEquipmentBasicData aCarModelEquipmentBasicData,
			String aCode,
			String aName) {

		aCarModelEquipmentBasicData.setCode(aCode);
		aCarModelEquipmentBasicData.setName(aName);

		return aCarModelEquipmentBasicData;
	}

	/**
	 * Fills {@link BCiPpasStudyIdentificationTO}
	 *
	 * @param aStudyIdentificationTO TO to fill
	 * @param aProfitabilityStudyEO profitability study EO
	 * @return filled TO
	 */
	public BCigdPpasStudyIdentificationTO fillStudyIdentificationTO(
			BCigdPpasStudyIdentificationTO aStudyIdentificationTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO) {

		aStudyIdentificationTO.setStudyId(aProfitabilityStudyEO.getProfitabilityStudyCode());
		aStudyIdentificationTO.setProtocolId(aProfitabilityStudyEO.getProtocol().getProtocolCode());

		return aStudyIdentificationTO;
	}

	/**
	 * Fills {@link BCiPpasStudyDeleteRequestTO}
	 *
	 * @param aStudyDeleteRequestTO TO to fill
	 * @param aStudyIdentificationList study identification list
	 * @return filled TO
	 */
	public BCigdPpasStudyDeleteRequestTO fillStudyDeleteRequestTO(
			BCigdPpasStudyDeleteRequestTO aStudyDeleteRequestTO,
			List<BCiPpasStudyIdentificationTO> aStudyIdentificationList) {

		aStudyDeleteRequestTO.setIdentificationsOfStudiesForDelete(aStudyIdentificationList);

		return aStudyDeleteRequestTO;
	}

	/**
	 * Fills {@link BCiPpasGetProfitabilityStudyDealSheetDataRequestTO}
	 *
	 * @param aGetProfitabilityStudyDealSheetDataRequestTO TO to fill
	 * @param aStudyIdentificationList study identification list
	 * @return filled TO
	 */
	public BCigdPpasGetProfitabilityStudyDealSheetDataRequestTO fillGetProfitabilityStudyDealSheetDataRequestTO(
			BCigdPpasGetProfitabilityStudyDealSheetDataRequestTO aGetProfitabilityStudyDealSheetDataRequestTO,
			List<BCiPpasStudyIdentificationTO> aStudyIdentificationList) {

		aGetProfitabilityStudyDealSheetDataRequestTO.setStudyIdentificationsOfRequestedDealSheets(aStudyIdentificationList);

		return aGetProfitabilityStudyDealSheetDataRequestTO;
	}
}

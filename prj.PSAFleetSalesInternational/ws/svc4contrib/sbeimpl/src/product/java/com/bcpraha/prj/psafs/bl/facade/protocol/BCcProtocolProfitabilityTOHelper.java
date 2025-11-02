package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorCode;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCiLcdv16ItemTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCnContribLcdvType;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudyCarModelDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudyCarModelProductDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyCarModelDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdProfitabilityStudyCarModelDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdProfitabilityStudyCarModelProductDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdQueryProfitabilityStudyCarModelDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdQueryProfitabilityStudyProtocolDataResponseTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityTOHelper}
 * </p>
 * <p>
 * Description: Protocol profitability TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.07.2021 12:35
 */
@Service
public class BCcProtocolProfitabilityTOHelper extends BCcCommonTOHelper {

	private static final Map<String, String> CUSTOMER_BUSINESS_TYPE_MAP = Map.ofEntries(
			Map.entry("Local Account", "LOCAL ACCOUNT"),
			Map.entry("Local Prescriber", "LOCAL PRESCRIBER"),
			Map.entry("Key Account", "KEY ACCOUNT"),
			Map.entry("Prescriber", "KEY ACCOUNT"),
			Map.entry("Partner", "KEY ACCOUNT"),
			Map.entry("Local Long Term Rental", "LOCAL LONG TERM RENTAL"),
			Map.entry("Long Term Rental", "KEY ACCOUNT"),
			Map.entry("Short Term Rental", "KEY ACCOUNT"),
			Map.entry("Local Short Term Rental", "LOCAL ACCOUNT"),
			Map.entry("Small B2B", "LOCAL ACCOUNT"),
			Map.entry("Self-employed", "LOCAL ACCOUNT"));

	/**
	 * Fills {@link BCigdPsaErrorTO}
	 *
	 * @param <T> The error parameter
	 * @param aSolicitationSubmissionErrorTO TO to fill
	 * @param aSolicitationSubmissionErrorCode error code
	 * @param aMessageCollection message collection
	 * @return Filled TO
	 */
	public <T extends BCiPsaErrorCode> BCigdPsaErrorTO<T> fillPsaErrorTO(
			BCigdPsaErrorTO<T> aSolicitationSubmissionErrorTO,
			T aSolicitationSubmissionErrorCode,
			Collection<String> aMessageCollection) {

		String msg = null;
		if (aMessageCollection != null && !aMessageCollection.isEmpty()) {

			if (aMessageCollection.size() == 1) {
				msg = String.join("", aMessageCollection);
			}
			else {
				AtomicInteger counter = new AtomicInteger(1);
				msg = "See following problems :" + aMessageCollection.stream().sorted()
						.map(e -> counter.getAndIncrement() + ". " + e)
						.collect(Collectors.joining(";"));
			}
		}

		aSolicitationSubmissionErrorTO.setErrorCode(aSolicitationSubmissionErrorCode);
		aSolicitationSubmissionErrorTO.setDetailMessage(msg);

		return aSolicitationSubmissionErrorTO;
	}

	/**
	 * Fill {@link com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyProtocolDataResponseTO}
	 *
	 * @param aQueryProfitabilityStudyProtocolDataResponseTO the query profitability study protocol data response TO
	 * @param aProtocolEO protocol EO
	 * @param aCustomerEO customer EO
	 * @return Filled TO
	 */
	public BCigdQueryProfitabilityStudyProtocolDataResponseTO fillQueryProfitabilityStudyProtocolDataResponseTO(
			BCigdQueryProfitabilityStudyProtocolDataResponseTO aQueryProfitabilityStudyProtocolDataResponseTO,
			BCcProtocolEO aProtocolEO,
			BCcCustomerEO aCustomerEO) {

		String iso2CountryCode = aCustomerEO.getMarket().getMarketCountryCollection().stream()
				.map(e -> e.getCountry().getIso2Code())
				.filter(Objects::nonNull)
				.findAny()
				.orElse(null);

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();
		String customerBusinessTypeCode;
		if (customerBusinessTypeEO != null) {
			customerBusinessTypeCode = CUSTOMER_BUSINESS_TYPE_MAP.getOrDefault(
					customerBusinessTypeEO.getCustomerBusinessTypeCode(),
					customerBusinessTypeEO.getExternalCustomerBusinessTypeCode());
		}
		else {
			customerBusinessTypeCode = null;
		}

		String profitabilityStudyCode = null;
		if (aProtocolEO.getCurrentProfitabilityStudy() != null) {
			profitabilityStudyCode = aProtocolEO.getCurrentProfitabilityStudy().getProfitabilityStudyCode();
		}

		aQueryProfitabilityStudyProtocolDataResponseTO.setCustomerType(customerBusinessTypeCode);
		aQueryProfitabilityStudyProtocolDataResponseTO.setProtocolCountryIso2Code(iso2CountryCode);
		aQueryProfitabilityStudyProtocolDataResponseTO.setProtocolOriginCode(null);
		aQueryProfitabilityStudyProtocolDataResponseTO.setRentabilityStudyOriginCode(profitabilityStudyCode);
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		aQueryProfitabilityStudyProtocolDataResponseTO.setCustomerNationalId(aCustomerEO.getCustomerNationalIdent());
		aQueryProfitabilityStudyProtocolDataResponseTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aQueryProfitabilityStudyProtocolDataResponseTO.setProtocolValidSince(convertDateToZonedDateTime(aProtocolEO.getValidSince()));
		aQueryProfitabilityStudyProtocolDataResponseTO.setProtocolValidUntil(convertDateToZonedDateTime(aProtocolEO.getValidUntil()));
		aQueryProfitabilityStudyProtocolDataResponseTO.setProtocolParentCode(null);
		aQueryProfitabilityStudyProtocolDataResponseTO.setInvoicing(BCsCommonDaoUtils.resolveInvoiceCode(protocolTypeEO));

		return aQueryProfitabilityStudyProtocolDataResponseTO;
	}

	private ZonedDateTime convertDateToZonedDateTime(Date aDate) {
		ZonedDateTime zonedDateTime = ZonedDateTime.ofInstant(aDate.toInstant(), BCsLocaleContextHolder.getTimeZone().toZoneId());
		return zonedDateTime;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyCarModelProductDataDetailTO}
	 *
	 * @param aProfitabilityStudyCarModelProductDataDetailTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aProtocolEO protocol EO
	 * @param aContribLcdvType contrib lcdv type
	 * @param aCountryIso2Code country iso 2 code
	 * @param aSortOrder sort order
	 * @return filled TO
	 */
	public BCigdProfitabilityStudyCarModelProductDataDetailTO fillProfitabilityStudyCarModelProductDataDetailTO(
			BCigdProfitabilityStudyCarModelProductDataDetailTO aProfitabilityStudyCarModelProductDataDetailTO,
			BCcCarModelEO aCarModelEO,
			BCcProtocolEO aProtocolEO,
			BCnContribLcdvType aContribLcdvType,
			String aCountryIso2Code, Integer aSortOrder) {

		boolean isCarModelAvailable = resolveIsCarModelAvailable(aCarModelEO);

		BCnCarModelType carModelType = aCarModelEO.getCarModelType();

		String carModelName;
		if (BCnCarModelType.CUSTOM.equals(carModelType)) {
			carModelName = "TEN_";
		}
		else {
			carModelName = "";
		}

		if (aProtocolEO != null) {
			BCcCustomerEO customerEO = aProtocolEO.getCustomer();
			carModelName = carModelName + customerEO.getCustomerLegalName() + "_";
		}
		else {
			carModelName = aCarModelEO.getCarModelCode() + "_";
		}
		carModelName = carModelName + aCarModelEO.getCarModelName();

		aProfitabilityStudyCarModelProductDataDetailTO.setCarModelFamilyCode(aCarModelEO.getCarModelCode());
		aProfitabilityStudyCarModelProductDataDetailTO.setCarModelFamilyName(carModelName);
		aProfitabilityStudyCarModelProductDataDetailTO.setCarModelFamilyLongName(aCarModelEO.getCarModelName());
		aProfitabilityStudyCarModelProductDataDetailTO.setCarModelFamilyCountryIso2Code(aCountryIso2Code);
		aProfitabilityStudyCarModelProductDataDetailTO.setStatus(aCarModelEO.isActive() ? "Active" : "Not active");
		aProfitabilityStudyCarModelProductDataDetailTO.setDefinedBy(aContribLcdvType);
		aProfitabilityStudyCarModelProductDataDetailTO.setOrderableStatus(isCarModelAvailable ? "1" : "0");
		aProfitabilityStudyCarModelProductDataDetailTO.setDisplayOrder(aSortOrder);
		aProfitabilityStudyCarModelProductDataDetailTO.setVisible(true);

		return aProfitabilityStudyCarModelProductDataDetailTO;
	}

	/* HPTASK simon.kohout 28.07.2021 12:11 duplicity BCcExternalIfdbCommonExportProvider */
	private boolean resolveIsCarModelAvailable(BCcCarModelEO aCarModelEO) {
		if (aCarModelEO.isSpecificCarModel()) {
			return BCnCarModelAttributeState.OPEN.equals(aCarModelEO.getState())
					|| BCnCarModelAttributeState.DEPRECATED.equals(aCarModelEO.getState());
		}
		else {
			return aCarModelEO.isActive();
		}
	}

	/**
	 * Fills {@link BCiProfitabilityStudyCarModelDataDetailTO}
	 *
	 * @param aProfitabilityStudyCarModelDataDetailTO TO to fill
	 * @param aLcdv16ItemTO lcdv 16 item TO
	 * @param aProductDetails product details
	 * @param aErrors errors
	 * @return filled TO
	 */
	public BCigdProfitabilityStudyCarModelDataDetailTO fillProfitabilityStudyCarModelDataDetailTO(
			BCigdProfitabilityStudyCarModelDataDetailTO aProfitabilityStudyCarModelDataDetailTO,
			BCiLcdv16ItemTO aLcdv16ItemTO,
			List<BCiProfitabilityStudyCarModelProductDataDetailTO> aProductDetails,
			@SuppressWarnings("rawtypes") List<BCiPsaErrorTO> aErrors) {

		aProfitabilityStudyCarModelDataDetailTO.setLcdv16Item(aLcdv16ItemTO);
		aProfitabilityStudyCarModelDataDetailTO.setProductDetails(aProductDetails);
		aProfitabilityStudyCarModelDataDetailTO.setErrors(aErrors);

		return aProfitabilityStudyCarModelDataDetailTO;
	}

	/**
	 * Fills {@link BCiQueryProfitabilityStudyCarModelDataRequestTO}
	 *
	 * @param aQueryProfitabilityStudyCarModelDataResponseTO TO to fill
	 * @param aPsaBrand psa brand
	 * @param aCountryIso2Code country code
	 * @param aProfitabilityStudyCarModelDataDetailList detail list
	 * @return filled TO
	 */
	public BCigdQueryProfitabilityStudyCarModelDataResponseTO fillQueryProfitabilityStudyCarModelDataResponseTO(
			BCigdQueryProfitabilityStudyCarModelDataResponseTO aQueryProfitabilityStudyCarModelDataResponseTO,
			BCnPsaBrand aPsaBrand,
			String aCountryIso2Code,
			List<BCiProfitabilityStudyCarModelDataDetailTO> aProfitabilityStudyCarModelDataDetailList) {

		aQueryProfitabilityStudyCarModelDataResponseTO.setBrand(aPsaBrand);
		aQueryProfitabilityStudyCarModelDataResponseTO.setCountryIso2Code(aCountryIso2Code);
		aQueryProfitabilityStudyCarModelDataResponseTO.setDetails(aProfitabilityStudyCarModelDataDetailList);
		return aQueryProfitabilityStudyCarModelDataResponseTO;
	}
}

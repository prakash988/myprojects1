package com.bcpraha.prj.psafs.ws.svc4omni;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcBrandCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcCarFamilyDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcClientRequestDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcClientResponseDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcCommonClientDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcDealerDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcDiscountTypeCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcErrorCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcLeadTimeTypeLocalizationCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcModelSelectorCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcOptionDiscountCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProcessDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcPromoCodeCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolConditionsForVersionsRequestCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolConditionsForVersionsResponseCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolLeaserCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcSubSubChannelCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcVersionDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcWebServiceResultsCO;

/**
 * <p>
 * Title: {@link BCcOmniProtocolConditionCOTOHelper}
 * </p>
 * <p>
 * Description: OMNI Protocol Condition CO TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.12.2022 10:15
 */
@Component
public class BCcOmniProtocolConditionCOTOHelper {

	/**
	 * @param aCo co
	 * @return BCiProtocolConditionsForVersionsRequestTO
	 */
	public BCiOmniProtocolConditionsForVersionsRequestTO toTO(BCcProtocolConditionsForVersionsRequestCO aCo) {
		BCigdOmniProtocolConditionsForVersionsRequestTO to = new BCcgdOmniProtocolConditionsForVersionsRequestTO();
		return fillProtocolConditionsForVersionsRequestTO(to, aCo);
	}

	private BCigdOmniProtocolConditionsForVersionsRequestTO fillProtocolConditionsForVersionsRequestTO(
			BCigdOmniProtocolConditionsForVersionsRequestTO aTo,
			BCcProtocolConditionsForVersionsRequestCO aCo) {

		aTo.setRequestData(toTO(aCo.getProcessData()));
		aTo.setDealerData(toTO(aCo.getDealerData()));
		aTo.setCustomerData(toTO(aCo.getClientData()));
		aTo.setCarModelSelector(toTO(aCo.getModelSelector()));
		aTo.setResultOption(toTO(aCo.getWebServiceResults()));
		aTo.setLanguageCode(aCo.getLanguageCode());
		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcProtocolConditionsForVersionsResponseCO
	 */
	public BCcProtocolConditionsForVersionsResponseCO toCO(BCiOmniProtocolConditionsForVersionsResponseTO aTo) {
		BCcProtocolConditionsForVersionsResponseCO co = new BCcProtocolConditionsForVersionsResponseCO();
		return fillProtocolConditionsForVersionsResponseCO(co, aTo);
	}

	private BCcProtocolConditionsForVersionsResponseCO fillProtocolConditionsForVersionsResponseCO(
			BCcProtocolConditionsForVersionsResponseCO aCo,
			BCiOmniProtocolConditionsForVersionsResponseTO aTo) {

		aCo.setProcessData(toCO(aTo.getRequestData()));
		aCo.setDealerData(toCO(aTo.getDealerData()));
		aCo.setClientData(toCO(aTo.getCustomerData()));
		aCo.setCarFamiliesUnderProtocols(aTo.getCarLineDataList() == null
				? null
				: aTo.getCarLineDataList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setVersionsUnderProtocols(aTo.getProtocolCarModelVersionDataList() == null
				? null
				: aTo.getProtocolCarModelVersionDataList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setProtocols(aTo.getProtocolDataList() == null
				? null
				: aTo.getProtocolDataList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setErrors(aTo.getErrorList() == null
				? null
				: aTo.getErrorList().stream().map(this::toCO).collect(Collectors.toList()));
		return aCo;
	}

	/**
	 * @param aCo co
	 * @return BCiProcessDataTO
	 */
	public BCiOmniRequestDataTO toTO(BCcProcessDataCO aCo) {
		BCigdOmniRequestDataTO to = new BCcgdOmniRequestDataTO();
		return fillRequestDataTO(to, aCo);
	}

	private BCigdOmniRequestDataTO fillRequestDataTO(
			BCigdOmniRequestDataTO aTo,
			BCcProcessDataCO aCo) {

		aTo.setRequestDate(aCo.getTimestamp());
		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcProcessDataCO
	 */
	public BCcProcessDataCO toCO(BCiOmniRequestDataTO aTo) {
		if (aTo == null) {
			return null;
		}

		BCcProcessDataCO co = new BCcProcessDataCO();
		return fillRequestDataCO(co, aTo);
	}

	private BCcProcessDataCO fillRequestDataCO(
			BCcProcessDataCO aCo,
			BCiOmniRequestDataTO aTo) {

		aCo.setTimestamp(aTo.getRequestDate());
		return aCo;
	}

	private BCigdCommonOmniCustomerDataTO fillCommonCustomerDataTO(
			BCigdCommonOmniCustomerDataTO aTo,
			BCcCommonClientDataCO aCo) {

		aTo.setExternalC1stCustomerIdent(aCo.getAccountId());
		aTo.setCustomerNationalIdent(aCo.getNationalIdentifier());
		aTo.setCountryIso2Code(aCo.getCountry());
		aTo.setBrand(toTO(aCo.getBrand()));
		return aTo;
	}

	private BCcCommonClientDataCO fillCommonCustomerDataCO(
			BCcCommonClientDataCO aCo,
			BCiCommonOmniCustomerDataTO aTo) {

		aCo.setAccountId(aTo.getExternalC1stCustomerIdent());
		aCo.setNationalIdentifier(aTo.getCustomerNationalIdent());
		aCo.setCountry(aTo.getCountryIso2Code());
		aCo.setBrand(toCO(aTo.getBrand()));
		return aCo;
	}

	/**
	 * @param aCo co
	 * @return BCiCustomerDataTO
	 */
	public BCiOmniRequestCustomerDataTO toTO(BCcClientRequestDataCO aCo) {
		BCigdOmniRequestCustomerDataTO to = new BCcgdOmniRequestCustomerDataTO();
		return fillCustomerRequestDataTO(to, aCo);
	}

	private BCigdOmniRequestCustomerDataTO fillCustomerRequestDataTO(
			BCigdOmniRequestCustomerDataTO aTo,
			BCcClientRequestDataCO aCo) {

		fillCommonCustomerDataTO(aTo, aCo);

		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcClientDataCO
	 */
	public BCcClientRequestDataCO toCO(BCiOmniRequestCustomerDataTO aTo) {
		BCcClientRequestDataCO co = new BCcClientRequestDataCO();
		return fillCustomerRequestDataCO(co, aTo);
	}

	private BCcClientRequestDataCO fillCustomerRequestDataCO(
			BCcClientRequestDataCO aCo,
			BCiOmniRequestCustomerDataTO aTo) {

		fillCommonCustomerDataCO(aCo, aTo);

		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcClientDataCO
	 */
	public BCcClientResponseDataCO toCO(BCiOmniResponseCustomerDataTO aTo) {
		if (aTo == null) {
			return null;
		}

		BCcClientResponseDataCO co = new BCcClientResponseDataCO();
		return fillCustomerResponseDataCO(co, aTo);
	}

	private BCcClientResponseDataCO fillCustomerResponseDataCO(
			BCcClientResponseDataCO aCo,
			BCiOmniResponseCustomerDataTO aTo) {

		fillCommonCustomerDataCO(aCo, aTo);

		aCo.setClientName(aTo.getCustomerLegalName());
		aCo.setVatId(aTo.getCustomerVatIdent());
		aCo.setLeadTimeTypeCode(aTo.getLeadTimeTypeCode());
		aCo.setLeadTimeTypeLocalizations(aTo.getLeadTimeTypeLocalizationList() == null
				? null
				: aTo.getLeadTimeTypeLocalizationList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setLeadTimeCode(aTo.getLeadTimeCode());
		aCo.setLeadTime(aTo.getLeadTimeInDays());

		return aCo;
	}

	/**
	 * @param aCo co
	 * @return BCiDealerDataTO
	 */
	public BCiOmniDealerDataTO toTO(BCcDealerDataCO aCo) {
		BCigdOmniDealerDataTO to = new BCcgdOmniDealerDataTO();
		return fillDealerDataTO(to, aCo);
	}

	private BCigdOmniDealerDataTO fillDealerDataTO(
			BCigdOmniDealerDataTO aTo,
			BCcDealerDataCO aCo) {

		aTo.setExternalDealerCode(aCo.getDealerId());
		aTo.setWebDacOic(aCo.getOic());
		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcDealerDataCO
	 */
	public BCcDealerDataCO toCO(BCiOmniDealerDataTO aTo) {
		if (aTo == null) {
			return null;
		}

		BCcDealerDataCO co = new BCcDealerDataCO();
		return fillDealerDataCO(co, aTo);
	}

	private BCcDealerDataCO fillDealerDataCO(
			BCcDealerDataCO aCo,
			BCiOmniDealerDataTO aTo) {

		aCo.setDealerId(aTo.getExternalDealerCode());
		aCo.setOic(aTo.getWebDacOic());
		return aCo;
	}

	/**
	 * @param aCo co
	 * @return BCiModelSelectorTO
	 */
	public BCiOmniCarModelSelectorTO toTO(BCcModelSelectorCO aCo) {
		BCigdOmniCarModelSelectorTO to = new BCcgdOmniCarModelSelectorTO();
		return fillCarModelSelectorTO(to, aCo);
	}

	private BCigdOmniCarModelSelectorTO fillCarModelSelectorTO(
			BCigdOmniCarModelSelectorTO aTo,
			BCcModelSelectorCO aCo) {

		aTo.setCarModelVersionCode(aCo.getVersion());
		aTo.setCarLineCode(aCo.getCarFamily());
		return aTo;
	}

	/**
	 * @param aCo co
	 * @return BCiWebServiceResultsTO
	 */
	public BCiOmniResultOptionTO toTO(BCcWebServiceResultsCO aCo) {
		BCigdOmniResultOptionTO to = new BCcgdOmniResultOptionTO();
		return fillResultOptionTO(to, aCo);
	}

	private BCigdOmniResultOptionTO fillResultOptionTO(
			BCigdOmniResultOptionTO aTo,
			BCcWebServiceResultsCO aCo) {

		aTo.setCarModelOptionsIncluded(aCo.isSendDiscountOnOptions());
		aTo.setProtocolLeasersIncluded(aCo.isSendLeasersOfProtocol());
		aTo.setOnlyCarLinesRequired(aCo.isSendOnlyCarFamilies());
		aTo.setLeaserNationalIdent(aCo.getLeaserNationalId());
		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcCarFamilyDataCO
	 */
	public BCcCarFamilyDataCO toCO(BCiOmniCarLineDataTO aTo) {
		BCcCarFamilyDataCO co = new BCcCarFamilyDataCO();
		return fillCarFamilyDataCO(co, aTo);
	}

	private BCcCarFamilyDataCO fillCarFamilyDataCO(
			BCcCarFamilyDataCO aCo,
			BCiOmniCarLineDataTO aTo) {

		aCo.setCarFamilyName(aTo.getCarLineName());
		aCo.setCarFamilyId(aTo.getCarLineCode());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcVersionDataCO
	 */
	public BCcVersionDataCO toCO(BCiOmniProtocolCarModelVersionDataTO aTo) {
		BCcVersionDataCO co = new BCcVersionDataCO();
		return fillVersionDataCO(co, aTo);
	}

	private BCcVersionDataCO fillVersionDataCO(
			BCcVersionDataCO aCo,
			BCiOmniProtocolCarModelVersionDataTO aTo) {

		aCo.setVersion(aTo.getCarModelVersionCode());
		aCo.setFleetSalesModelId(aTo.getCarModelCode());
		aCo.setFleetSalesModelName(aTo.getCarModelName());
		aCo.setCarFamilyName(aTo.getCarLineName());
		aCo.setCarFamilyId(aTo.getCarLineCode());
		aCo.setVersionName(aTo.getCarModelVersionName());
		aCo.setValidStartDate(aTo.getValidSince());
		aCo.setValidEndDate(aTo.getValidUntil());
		aCo.setCurrency(aTo.getCurrencyIso3Code());
		aCo.setDiscountType(BCcDiscountTypeCO.fromValue(aTo.getCarModelDiscountType().value()));
		aCo.setDiscount(aTo.getDiscount());
		aCo.setDiscountAmount(aTo.getDiscountAmount());
		aCo.setOptionsDiscounts(aTo.getProtocolCarModelOptionDataList() == null
				? null
				: aTo.getProtocolCarModelOptionDataList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setFleetSalesProtocolId(aTo.getProtocolCode());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcOptionDiscountCO
	 */
	public BCcOptionDiscountCO toCO(BCiOmniProtocolCarModelOptionDataTO aTo) {
		BCcOptionDiscountCO co = new BCcOptionDiscountCO();
		return fillOptionDiscountCO(co, aTo);
	}

	private BCcOptionDiscountCO fillOptionDiscountCO(
			BCcOptionDiscountCO aCo,
			BCiOmniProtocolCarModelOptionDataTO aTo) {

		aCo.setOptionId(aTo.getCarModelOptionCode());
		aCo.setOptionCode(aTo.getOptionCode());
		aCo.setOptionValidStartDate(aTo.getValidSince());
		aCo.setOptionValidEndDate(aTo.getValidUntil());
		aCo.setOptionDiscount(aTo.getDiscount());
		aCo.setOptionDiscountAmount(aTo.getDiscountAmount());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcProtocolDataCO
	 */
	public BCcProtocolDataCO toCO(BCiOmniProtocolDataTO aTo) {
		BCcProtocolDataCO co = new BCcProtocolDataCO();
		return fillProtocolDataCO(co, aTo);
	}

	private BCcProtocolDataCO fillProtocolDataCO(
			BCcProtocolDataCO aCo,
			BCiOmniProtocolDataTO aTo) {

		aCo.setFleetSalesProtocolId(aTo.getProtocolCode());
		aCo.setNationalIdProtocolHolder(aTo.getCustomerNationalIdent());
		aCo.setProtocolType(aTo.getProtocolTypeName());
		aCo.setTco(aTo.getTco());
		aCo.setCcb(aTo.getCcb());
		aCo.setPromoCodes(aTo.getPromoCodeDataList() == null
				? null
				: aTo.getPromoCodeDataList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setValidStartDate(aTo.getValidSince());
		aCo.setValidEndDate(aTo.getValidUntil());
		aCo.setProtocolLeasers(aTo.getProtocolLeaserDataList() == null
				? null
				: aTo.getProtocolLeaserDataList().stream().map(this::toCO).collect(Collectors.toList()));
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcPromoCodeCO
	 */
	public BCcPromoCodeCO toCO(BCiOmniPromoCodeDataTO aTo) {
		BCcPromoCodeCO co = new BCcPromoCodeCO();
		return fillPromoCodeCO(co, aTo);
	}

	private BCcPromoCodeCO fillPromoCodeCO(
			BCcPromoCodeCO aCo,
			BCiOmniPromoCodeDataTO aTo) {

		aCo.setPromoCode(aTo.getPromoCode());
		aCo.setSubSubChannels(
				aTo.getSubSubChannelList() == null ? null : aTo.getSubSubChannelList().stream().map(this::toCO).collect(Collectors.toList()));
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcSubSubChannelCO
	 */
	public BCcSubSubChannelCO toCO(BCiOmniSubSubChannelTO aTo) {
		BCcSubSubChannelCO co = new BCcSubSubChannelCO();
		return fillSubSubChannelCO(co, aTo);
	}

	private BCcSubSubChannelCO fillSubSubChannelCO(
			BCcSubSubChannelCO aCo,
			BCiOmniSubSubChannelTO aTo) {

		aCo.setSsc(aTo.getSubSubChannelName());
		aCo.setOpe(aTo.getOpe());
		aCo.setEotp(aTo.getEotp());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcProtocolLeaserCO
	 */
	public BCcProtocolLeaserCO toCO(BCiOmniProtocolLeaserDataTO aTo) {
		BCcProtocolLeaserCO co = new BCcProtocolLeaserCO();
		return fillProtocolLeaserCO(co, aTo);
	}

	private BCcProtocolLeaserCO fillProtocolLeaserCO(
			BCcProtocolLeaserCO aCo,
			BCiOmniProtocolLeaserDataTO aTo) {

		aCo.setLeaserId(aTo.getCustomerCode());
		aCo.setLeaserName(aTo.getCustomerLegalName());
		aCo.setLeaserNationalId(aTo.getCustomerNationalIdent());
		aCo.setVatId(aTo.getCustomerVatIdent());
		aCo.setTco(aTo.getTco());
		aCo.setCcb(aTo.getCcb());
		aCo.setLeaserValidStartDate(aTo.getValidSince());
		aCo.setLeaserValidEndDate(aTo.getValidUntil());
		aCo.setLeadTimeTypeCode(aTo.getLeadTimeTypeCode());
		aCo.setLeadTimeTypeLocalizations(aTo.getLeadTimeTypeLocalizationList() == null
				? null
				: aTo.getLeadTimeTypeLocalizationList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setLeadTimeCode(aTo.getLeadTimeCode());
		aCo.setLeadTime(aTo.getLeadTimeInDays());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcLeadTimeTypeLocalizationCO
	 */
	public BCcLeadTimeTypeLocalizationCO toCO(BCiOmniLeadTimeTypeLocalizationTO aTo) {
		BCcLeadTimeTypeLocalizationCO co = new BCcLeadTimeTypeLocalizationCO();
		return fillLeadTimeTypeLocalizationCO(co, aTo);
	}

	private BCcLeadTimeTypeLocalizationCO fillLeadTimeTypeLocalizationCO(
			BCcLeadTimeTypeLocalizationCO aCo,
			BCiOmniLeadTimeTypeLocalizationTO aTo) {

		aCo.setLeadTimeType(aTo.getLeadTimeType());
		aCo.setLanguageCode(aTo.getLanguageCode());
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcErrorCO
	 */
	public BCcErrorCO toCO(BCiOmniErrorTO aTo) {
		BCcErrorCO co = new BCcErrorCO();
		return fillErrorCO(co, aTo);
	}

	private BCcErrorCO fillErrorCO(
			BCcErrorCO aCo,
			BCiOmniErrorTO aTo) {

		aCo.setErrorCode(aTo.getErrorCode());
		aCo.setErrorDescription(aTo.getErrorDescription());
		return aCo;
	}

	/**
	 * @param aStellantisBrand stellantis brand
	 * @return brand
	 */
	public BCcBrandCO toCO(BCnStellantisBrand aStellantisBrand) {
		switch (aStellantisBrand) {
		case PEUGEOT:
			return BCcBrandCO.AP;
		case CITROEN:
			return BCcBrandCO.AC;
		case OPEL_VAUXHALL:
		case OPEL:
		case VAUXHALL:
			return BCcBrandCO.OV;
		case DS:
			return BCcBrandCO.DS;
		case FIAT:
			return BCcBrandCO.FT;
		case ABARTH:
			return BCcBrandCO.AH;
		case JEEP:
			return BCcBrandCO.JE;
		case ALFA_ROMEO:
			return BCcBrandCO.AR;
		case LANCIA:
			return BCcBrandCO.LA;
		case FIAT_PROFESSIONAL:
			return BCcBrandCO.FO;
		default:
			throw new IllegalStateException("Unexpected value: " + aStellantisBrand);
		}
	}

	/**
	 * @param aBrand brand
	 * @return stellantis brand
	 */
	public BCnStellantisBrand toTO(BCcBrandCO aBrand) {
		switch (aBrand) {
		case AP:
			return BCnStellantisBrand.PEUGEOT;
		case AC:
			return BCnStellantisBrand.CITROEN;
		case DS:
			return BCnStellantisBrand.DS;
		case OV:
			return BCnStellantisBrand.OPEL_VAUXHALL;
		case FT:
			return BCnStellantisBrand.FIAT;
		case AH:
			return BCnStellantisBrand.ABARTH;
		case JE:
			return BCnStellantisBrand.JEEP;
		case AR:
			return BCnStellantisBrand.ALFA_ROMEO;
		case LA:
			return BCnStellantisBrand.LANCIA;
		case FO:
			return BCnStellantisBrand.FIAT_PROFESSIONAL;
		default:
			throw new IllegalStateException("Unexpected value: " + aBrand);
		}
	}

}

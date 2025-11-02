package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniLeadTimeTypeLocalizationTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniResponseCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniCarLineDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniDealerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniErrorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniLeadTimeTypeLocalizationTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniPromoCodeDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolCarModelOptionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolCarModelVersionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionsForVersionsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolLeaserDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniRequestDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniResponseCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniSubSubChannelTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniCarLineDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniErrorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniLeadTimeTypeLocalizationTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniPromoCodeDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolCarModelOptionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolCarModelVersionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolConditionsForVersionsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniProtocolLeaserDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniResponseCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniSubSubChannelTO;

/**
 * <p>
 * Title: {@link BCcOmniProtocolConditionTOHelper}
 * </p>
 * <p>
 * Description: OMNI Protocol Condition TO Helper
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
public class BCcOmniProtocolConditionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiOmniProtocolConditionsForVersionsResponseTO}
	 *
	 * @param aProtocolConditionsForVersionsResponseTO TO to fill
	 * @param aRequestDataTO request data to
	 * @param aDealerDataTO dealer data to
	 * @param aCustomerDataTO customer data to
	 * @param aCarModelLineDataList car model line list
	 * @param aProtocolCarModelVersionDataList protocol car model version data list
	 * @param aProtocolDataList protocol data list
	 * @param aErrorList error list
	 * @return filled TO
	 */
	public BCigdOmniProtocolConditionsForVersionsResponseTO fillProtocolConditionsForVersionsResponseTO(
			BCigdOmniProtocolConditionsForVersionsResponseTO aProtocolConditionsForVersionsResponseTO,
			BCiOmniRequestDataTO aRequestDataTO,
			BCiOmniDealerDataTO aDealerDataTO,
			BCiOmniResponseCustomerDataTO aCustomerDataTO,
			List<BCiOmniCarLineDataTO> aCarModelLineDataList,
			List<BCiOmniProtocolCarModelVersionDataTO> aProtocolCarModelVersionDataList,
			List<BCiOmniProtocolDataTO> aProtocolDataList,
			List<BCiOmniErrorTO> aErrorList) {

		aProtocolConditionsForVersionsResponseTO.setRequestData(aRequestDataTO);
		aProtocolConditionsForVersionsResponseTO.setDealerData(aDealerDataTO);
		aProtocolConditionsForVersionsResponseTO.setCustomerData(aCustomerDataTO);
		aProtocolConditionsForVersionsResponseTO.setCarLineDataList(aCarModelLineDataList);
		aProtocolConditionsForVersionsResponseTO.setProtocolCarModelVersionDataList(aProtocolCarModelVersionDataList);
		aProtocolConditionsForVersionsResponseTO.setProtocolDataList(aProtocolDataList);
		aProtocolConditionsForVersionsResponseTO.setErrorList(aErrorList);

		return aProtocolConditionsForVersionsResponseTO;
	}

	/**
	 * Fills {@link BCiOmniCarLineDataTO}
	 *
	 * @param aCarLineDataTO TO to fill
	 * @param aCarLineCode car line code
	 * @param aCarLineName car line name
	 * @return filled TO
	 */
	public BCigdOmniCarLineDataTO fillCarModelDataTO(BCigdOmniCarLineDataTO aCarLineDataTO, String aCarLineCode, String aCarLineName) {
		aCarLineDataTO.setCarLineCode(aCarLineCode);
		aCarLineDataTO.setCarLineName(aCarLineName);
		return aCarLineDataTO;
	}

	/**
	 * Fills {@link BCiOmniProtocolCarModelVersionDataTO}
	 *
	 * @param aProtocolCarModelVersionDataTO TO to fill
	 * @param aCarModelVersionEO car model version EO
	 * @param aProtocolCarModelEO protocol car model EO
	 * @param aCarLineName car line name
	 * @param aCarLineCode car line code
	 * @param aProtocolCarModelOptionDataList protocol car model option data list
	 * @return filled TO
	 */
	public BCigdOmniProtocolCarModelVersionDataTO fillProtocolCarModelVersionDataTO(
			BCigdOmniProtocolCarModelVersionDataTO aProtocolCarModelVersionDataTO,
			BCcCarModelVersionEO aCarModelVersionEO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			String aCarLineName,
			String aCarLineCode,
			List<BCiOmniProtocolCarModelOptionDataTO> aProtocolCarModelOptionDataList) {

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();
		BCcProtocolEO protocolEO = aProtocolCarModelEO.getProtocol();
		BCcMarketEO marketEO = protocolEO.getMarket();
		BCcCurrencyEO currencyEO = marketEO.getCurrency();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel();
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

		aProtocolCarModelVersionDataTO.setCarModelVersionCode(externalCarModelVersionEO.getCarModelVersionCode());
		aProtocolCarModelVersionDataTO.setCarModelVersionName(externalCarModelVersionEO.getCarModelVersionName());
		aProtocolCarModelVersionDataTO.setCarModelCode(carModelEO.getCarModelCode());
		aProtocolCarModelVersionDataTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolCarModelVersionDataTO.setCarLineName(aCarLineName);
		aProtocolCarModelVersionDataTO.setCarLineCode(aCarLineCode);
		aProtocolCarModelVersionDataTO.setCurrencyIso3Code(currencyEO.getIso3Code());
		aProtocolCarModelVersionDataTO.setDiscount(aProtocolCarModelEO.getDiscount());
		aProtocolCarModelVersionDataTO.setDiscountAmount(null);
		aProtocolCarModelVersionDataTO.setCarModelDiscountType(resolveCarModelDiscountType(aProtocolCarModelEO.getDiscountType()));
		aProtocolCarModelVersionDataTO.setProtocolCode(protocolEO.getProtocolCode());
		aProtocolCarModelVersionDataTO.setValidSince(aProtocolCarModelEO.getValidSince());
		aProtocolCarModelVersionDataTO.setValidUntil(aProtocolCarModelEO.getValidUntil());

		aProtocolCarModelVersionDataTO.setProtocolCarModelOptionDataList(aProtocolCarModelOptionDataList);

		return aProtocolCarModelVersionDataTO;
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
	 * Fills {@link BCiOmniResponseCustomerDataTO}
	 *
	 * @param aResponseCustomerDataTO response customer data to
	 * @param aCustomerEO customer eo
	 * @param aCurrentCustomerPaymentTermEO the current customer payment term EO
	 * @param aBrand brand
	 * @param aPreferredLocale the preferred locale
	 * @return filled TO
	 */
	public BCigdOmniResponseCustomerDataTO fillResponseCustomerDataTO(
			BCcgdOmniResponseCustomerDataTO aResponseCustomerDataTO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPaymentTermEO aCurrentCustomerPaymentTermEO,
			BCnStellantisBrand aBrand,
			Locale aPreferredLocale) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = resolvePaymentTermLeadTimeTypeEO(aCurrentCustomerPaymentTermEO);
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = resolvePaymentTermLeadTimeEO(aCurrentCustomerPaymentTermEO);

		aResponseCustomerDataTO.setExternalC1stCustomerIdent(aCustomerEO.getCustomerNationalIdent());
		aResponseCustomerDataTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aResponseCustomerDataTO.setBrand(aBrand);
		aResponseCustomerDataTO.setCountryIso2Code(marketEO.getMarketCode());

		aResponseCustomerDataTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aResponseCustomerDataTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());

		aResponseCustomerDataTO.setLeadTimeTypeCode(paymentTermLeadTimeTypeEO == null
				? null
				: paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode());
		aResponseCustomerDataTO.setLeadTimeTypeLocalizationList(paymentTermLeadTimeTypeEO == null
				? null
				: resolveOmniLeadTimeTypeLocalizationList(paymentTermLeadTimeTypeEO, aPreferredLocale));
		aResponseCustomerDataTO.setLeadTimeInDays(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getLeadTimeInDays());
		aResponseCustomerDataTO.setLeadTimeCode(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getPaymentTermLeadTimeCode());

		return aResponseCustomerDataTO;
	}

	private List<BCiOmniLeadTimeTypeLocalizationTO> resolveOmniLeadTimeTypeLocalizationList(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO, Locale aPreferredLocale) {

		List<BCiOmniLeadTimeTypeLocalizationTO> omniLeadTimeTypeLocalizationList = BCsCommonConsts.SUPPORTED_LOCALE_SET.stream()
				.filter(e -> aPreferredLocale == null || e.equals(aPreferredLocale))
				.map(e -> {
					BCigdOmniLeadTimeTypeLocalizationTO omniLeadTimeTypeLocalizationTO = fillLeadTimeTypeLocalizationTO(
							new BCcgdOmniLeadTimeTypeLocalizationTO(),
							BCsLocalizator.getText(aPaymentTermLeadTimeTypeEO.getDatabaseResourceKey(), e),
							e.getLanguage());
					return omniLeadTimeTypeLocalizationTO;
				}).collect(Collectors.toList());

		return omniLeadTimeTypeLocalizationList;
	}

	/**
	 * Fills {@link BCiOmniProtocolCarModelOptionDataTO}
	 *
	 * @param aProtocolCarModelOptionDataTO TO to fill
	 * @param aProtocolCarModelOptionEO protocol car model option eo
	 * @return filled TO
	 */
	public BCigdOmniProtocolCarModelOptionDataTO fillProtocolCarModelOptionDataTO(
			BCigdOmniProtocolCarModelOptionDataTO aProtocolCarModelOptionDataTO,
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {

		BCcCarModelOptionEO carModelOptionEO = aProtocolCarModelOptionEO.getCarModelOption();
		BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelOptionEO.getExternalCarModelOption();

		aProtocolCarModelOptionDataTO.setOptionCode(externalCarModelOptionEO.getCarModelOptionCode());
		aProtocolCarModelOptionDataTO.setCarModelOptionCode(externalCarModelOptionEO.getCarModelOptionCode());
		aProtocolCarModelOptionDataTO.setValidSince(carModelOptionEO.getValidSince());
		aProtocolCarModelOptionDataTO.setValidUntil(carModelOptionEO.getValidUntil());
		aProtocolCarModelOptionDataTO.setDiscount(aProtocolCarModelOptionEO.getDiscount());
		aProtocolCarModelOptionDataTO.setDiscountAmount(aProtocolCarModelOptionEO.getDiscountAmount());
		return aProtocolCarModelOptionDataTO;
	}

	/**
	 * Fills {@link BCiOmniProtocolDataTO}
	 *
	 * @param aProtocolDataTO TO to fill
	 * @param aProtocolEO protocol eo
	 * @param aPromoCodeDataList promo code data list
	 * @param aProtocolLeaserDataList protocol leaser data list
	 * @return filled TO
	 */
	public BCigdOmniProtocolDataTO fillProtocolDataTO(
			BCigdOmniProtocolDataTO aProtocolDataTO,
			BCcProtocolEO aProtocolEO,
			List<BCiOmniPromoCodeDataTO> aPromoCodeDataList,
			List<BCiOmniProtocolLeaserDataTO> aProtocolLeaserDataList) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcCustomerEO customerEO = aProtocolEO.getCustomer();

		BCnMandantType mandantType = aProtocolEO.getMandant().getMandant().getMandantType();

		aProtocolDataTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolDataTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolDataTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aProtocolDataTO.setTco(BCnMandantType.FCA.equals(mandantType) ? aProtocolEO.getTcoCode() : null);
		aProtocolDataTO.setCcb(BCnMandantType.FCA.equals(mandantType) ? aProtocolEO.getCashCcbCode() : null);
		aProtocolDataTO.setValidSince(aProtocolEO.getValidSince());
		aProtocolDataTO.setValidUntil(aProtocolEO.getValidUntil());

		aProtocolDataTO.setPromoCodeDataList(aPromoCodeDataList);
		aProtocolDataTO.setProtocolLeaserDataList(aProtocolLeaserDataList);

		return aProtocolDataTO;
	}

	/**
	 * Fills {@link BCiOmniProtocolLeaserDataTO}
	 *
	 * @param aProtocolLeaserDataTO TO to fill
	 * @param aProtocolLeaserEO protocol leaser eo
	 * @param aCurrentCustomerPaymentTermEO the current customer payment term EO
	 * @param aTcoCode tco code
	 * @param aPreferredLocale the preferred locale
	 * @return filled TO
	 */
	public BCigdOmniProtocolLeaserDataTO fillProtocolLeaserDataTO(
			BCigdOmniProtocolLeaserDataTO aProtocolLeaserDataTO,
			BCcProtocolLeaserEO aProtocolLeaserEO,
			BCcCustomerPaymentTermEO aCurrentCustomerPaymentTermEO,
			String aTcoCode,
			Locale aPreferredLocale) {

		BCcProtocolEO protocolEO = aProtocolLeaserEO.getProtocol();
		BCcCustomerLeaserEO customerLeaserEO = aProtocolLeaserEO.getCustomerLeaser();
		BCcCustomerEO leaserCustomerEO = customerLeaserEO.getLeaserCustomer();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = resolvePaymentTermLeadTimeTypeEO(aCurrentCustomerPaymentTermEO);
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = resolvePaymentTermLeadTimeEO(aCurrentCustomerPaymentTermEO);

		BCnMandantType mandantType = protocolEO.getMandant().getMandant().getMandantType();

		aProtocolLeaserDataTO.setCustomerCode(leaserCustomerEO.getCustomerNationalIdent());
		aProtocolLeaserDataTO.setValidSince(aProtocolLeaserEO.getEffectiveValidSince());
		aProtocolLeaserDataTO.setValidUntil(aProtocolLeaserEO.getEffectiveValidUntil());

		aProtocolLeaserDataTO.setCustomerLegalName(leaserCustomerEO.getCustomerLegalName());
		aProtocolLeaserDataTO.setCustomerNationalIdent(leaserCustomerEO.getCustomerNationalIdent());
		aProtocolLeaserDataTO.setCustomerVatIdent(leaserCustomerEO.getCustomerVatIdent());

		aProtocolLeaserDataTO.setTco(aTcoCode);
		aProtocolLeaserDataTO.setCcb(BCnMandantType.FCA.equals(mandantType) ? protocolEO.getLeaserCcbCode() : null);

		aProtocolLeaserDataTO.setLeadTimeTypeCode(paymentTermLeadTimeTypeEO == null
				? null
				: paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode());
		aProtocolLeaserDataTO.setLeadTimeTypeLocalizationList(paymentTermLeadTimeTypeEO == null
				? null
				: resolveOmniLeadTimeTypeLocalizationList(paymentTermLeadTimeTypeEO, aPreferredLocale));
		aProtocolLeaserDataTO.setLeadTimeInDays(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getLeadTimeInDays());
		aProtocolLeaserDataTO.setLeadTimeCode(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getPaymentTermLeadTimeCode());
		return aProtocolLeaserDataTO;
	}

	private BCcPaymentTermLeadTimeTypeEO resolvePaymentTermLeadTimeTypeEO(BCcCustomerPaymentTermEO aCurrentCustomerPaymentTermEO) {

		if (aCurrentCustomerPaymentTermEO == null) {
			return null;
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aCurrentCustomerPaymentTermEO.getPaymentTermLeadTimeType();
		if (paymentTermLeadTimeTypeEO.isDefault()) {
			return null;
		}
		return paymentTermLeadTimeTypeEO;
	}

	private BCcPaymentTermLeadTimeEO resolvePaymentTermLeadTimeEO(BCcCustomerPaymentTermEO aCurrentCustomerPaymentTermEO) {

		if (aCurrentCustomerPaymentTermEO == null) {
			return null;
		}

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = aCurrentCustomerPaymentTermEO.getPaymentTermLeadTime();
		return paymentTermLeadTimeEO;
	}

	/**
	 * Fills {@link BCiOmniLeadTimeTypeLocalizationTO}
	 *
	 * @param aLeadTimeTypeLocalizationTO TO to fill
	 * @param aLeadTimeType the lead time type localization
	 * @param aLanguageCode the language code
	 * @return filled TO
	 */
	public BCigdOmniLeadTimeTypeLocalizationTO fillLeadTimeTypeLocalizationTO(
			BCigdOmniLeadTimeTypeLocalizationTO aLeadTimeTypeLocalizationTO,
			String aLeadTimeType,
			String aLanguageCode) {

		aLeadTimeTypeLocalizationTO.setLeadTimeType(aLeadTimeType);
		aLeadTimeTypeLocalizationTO.setLanguageCode(aLanguageCode);

		return aLeadTimeTypeLocalizationTO;
	}

	/**
	 * Fills {@link BCiOmniPromoCodeDataTO}
	 *
	 * @param aSubSubChannelTO TO to fill
	 * @param aProtocolAccountingDefinitionEO protocol accounting definition EO
	 * @return filled TO
	 */
	public BCigdOmniSubSubChannelTO fillSubSubChannelTO(
			BCigdOmniSubSubChannelTO aSubSubChannelTO,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO) {

		BCcSubSubChannelEO subSubChannelEO = aProtocolAccountingDefinitionEO.getSubSubChannel();

		aSubSubChannelTO.setSubSubChannelName(subSubChannelEO.getSubSubChannelName());
		aSubSubChannelTO.setOpe(aProtocolAccountingDefinitionEO.getOpeCode());
		aSubSubChannelTO.setEotp(aProtocolAccountingDefinitionEO.getEotpCode());
		return aSubSubChannelTO;
	}

	/**
	 * Fills {@link BCiOmniPromoCodeDataTO}
	 *
	 * @param aPromoCodeDataTO TO to fill
	 * @param aPromoCodeEO promo code eo
	 * @param aSubSubChannelList the sub sub channel list
	 * @return filled TO
	 */
	public BCigdOmniPromoCodeDataTO fillPromoCodeTO(
			BCigdOmniPromoCodeDataTO aPromoCodeDataTO,
			BCcPromoCodeEO aPromoCodeEO,
			List<BCiOmniSubSubChannelTO> aSubSubChannelList) {

		aPromoCodeDataTO.setPromoCode(aPromoCodeEO.getPromoCode());
		aPromoCodeDataTO.setSubSubChannelList(aSubSubChannelList);
		return aPromoCodeDataTO;
	}

	/**
	 * Fills {@link BCiOmniErrorTO}
	 *
	 * @param aErrorTO TO to fill
	 * @param aErrorCode error code
	 * @param aErrorDescription error description
	 * @return filled TO
	 */
	public BCigdOmniErrorTO fillErrorTO(BCigdOmniErrorTO aErrorTO, String aErrorCode, String aErrorDescription) {
		aErrorTO.setErrorCode(aErrorCode);
		aErrorTO.setErrorDescription(aErrorDescription);
		return aErrorTO;
	}

}

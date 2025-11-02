package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.lib.customer.psa.ws.BCnPmsKind;
import com.bcpraha.lib.customer.psa.ws.common.BCcPercentOrMoneyAmountData;
import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCnGeosStatus;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCiAddress;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCustomerRrdiIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCiPmsCustomerIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCiPmsSystemSpecificStringInformation;
import com.bcpraha.lib.customer.psa.ws.pms.BCiPmsUserId;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdAddress;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCustomerRrdiIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdPmsCustomerIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdPmsSystemSpecificStringInformation;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdPmsUserId;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolInvoicingLevel;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolLevel;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCiPmsProtocolChangesOfCustomerForDealerResponseTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCigdPmsProtocolChangesOfCustomerForDealerResponseTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsCustomerBusinessDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsCustomerCommonDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsCustomerHierarchyDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsLeadTimeTypeLocalizationTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolChangeDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsCustomerBusinessDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsCustomerCommonDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsCustomerHierarchyDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsProtocolCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCigdPmsProtocolChangeDataTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerBusinessActivityType;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerHierarchyType;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerInternationalPerimeterType;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerNationalPerimeterType;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCnPmsCustomerStateType;
import com.bcpraha.lib.ws.soap.BCsWsSoapUtils;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.lib.ws.to.common.BCcgdLocalizedTextTO;
import com.bcpraha.lib.ws.to.common.BCcgdTextLocalizationTO;
import com.bcpraha.lib.ws.to.common.BCiLocalizedTextTO;
import com.bcpraha.lib.ws.to.common.BCigdTextLocalizationTO;
import com.bcpraha.lib.ws.to.common.BCnIso3CurrencyCode;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.xmldefs.common.common.v1.Iso3CurrencyCode;

/**
 * <p>
 * Title: {@link BCcPmsProtocolManagementTOHelper}
 * </p>
 * <p>
 * Description: Protocol Solicitation Query TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.12.2020 14:54
 */
@Component
public class BCcPmsProtocolManagementTOHelper {

	/* HPTASK simon.kohout 13.01.2022 11:15 some transformations are shared with ifdb export. We should share the same implementation... */

	/**
	 * Fills {@link BCiPmsProtocolChangesOfCustomerForDealerResponseTO}
	 *
	 * @param aPmsProtocolChangesOfCustomerForDealerResponseTO TO to fill
	 * @param aProtocolChangesFromTimestamp protocol changes from timestamp
	 * @param aCustomerBusinessDataTO customer business data TO
	 * @param aCustomerHierarchyDataTO customer hierarchy data TO
	 * @param aProtocolChangeDataList protocol change data list
	 * @return filled TO
	 */
	public BCigdPmsProtocolChangesOfCustomerForDealerResponseTO fillPmsProtocolChangesOfCustomerForDealerResponseTO(
			BCigdPmsProtocolChangesOfCustomerForDealerResponseTO aPmsProtocolChangesOfCustomerForDealerResponseTO,
			ZonedDateTime aProtocolChangesFromTimestamp,
			BCiPmsCustomerBusinessDataTO aCustomerBusinessDataTO,
			BCiPmsCustomerHierarchyDataTO aCustomerHierarchyDataTO,
			List<BCiPmsProtocolChangeDataTO> aProtocolChangeDataList) {

		aPmsProtocolChangesOfCustomerForDealerResponseTO.setProtocolChangesFromTimestamp(aProtocolChangesFromTimestamp);
		aPmsProtocolChangesOfCustomerForDealerResponseTO.setCustomerBusinessData(aCustomerBusinessDataTO);
		aPmsProtocolChangesOfCustomerForDealerResponseTO.setCustomerHierarchyData(aCustomerHierarchyDataTO);
		aPmsProtocolChangesOfCustomerForDealerResponseTO.setProtocolChangeDataList(aProtocolChangeDataList);

		return aPmsProtocolChangesOfCustomerForDealerResponseTO;
	}

	/**
	 * Fills {@link BCiPmsCustomerBusinessDataTO}
	 *
	 * @param aCustomerBusinessDataTO To to fill
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO market mandant EO
	 * @param aCurrentCustomerPaymentTermEO the current customer payment term EO
	 * @param aCustomerIdentificationTO customer identification TO
	 * @param aParentCustomerIdentificationTO parent customer identification TO
	 * @param aOwnerUserIdList owner user ID list
	 * @param aAddressTO address TO
	 * @return filled TO
	 */
	public BCigdPmsCustomerBusinessDataTO fillPmsCustomerBusinessDataTO(
			BCigdPmsCustomerBusinessDataTO aCustomerBusinessDataTO,
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcCustomerPaymentTermEO aCurrentCustomerPaymentTermEO,
			BCiPmsCustomerIdentification aCustomerIdentificationTO,
			BCiPmsCustomerIdentification aParentCustomerIdentificationTO,
			List<BCiPmsUserId> aOwnerUserIdList,
			BCiAddress aAddressTO) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCcCustomerBusinessClassificationEO customerBusinessClassificationEO = aCustomerEO.getCustomerBusinessClassification();
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();

		BCcCustomerCategoryEO customerCategoryEO = aCustomerEO.getCustomerCategory();
		BCcCustomerOriginEO customerOriginEO = aCustomerEO.getCustomerOrigin();
		BCcCustomerClassificationEO customerClassificationEO = aCustomerEO.getCustomerClassification();
		BCcCustomerTrafficLightEO customerTrafficLightEO = aCustomerEO.getCustomerTrafficLight();
		BCcProtocolTypeEO protocolTypeEO = resolveProtocolType(aCustomerEO, aMarketMandantEO.getMarketMandantId());

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aCurrentCustomerPaymentTermEO == null
				? null
				: aCurrentCustomerPaymentTermEO.getPaymentTermLeadTimeType();
		if (paymentTermLeadTimeTypeEO != null && paymentTermLeadTimeTypeEO.isDefault()) {
			paymentTermLeadTimeTypeEO = null;
		}
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = aCurrentCustomerPaymentTermEO == null
				? null
				: aCurrentCustomerPaymentTermEO.getPaymentTermLeadTime();

		fillPmsCustomerCommonDataTO(
				aCustomerBusinessDataTO,
				aCustomerEO,
				aCustomerIdentificationTO,
				aParentCustomerIdentificationTO,
				aOwnerUserIdList,
				aAddressTO);

		BCnPmsCustomerBusinessActivityType customerBusinessActivityType = resolveCustomerBusinessActivityType(aCustomerEO);
		String customerBusinessActivityCode = resolveCustomerBusinessActivityCode(customerBusinessActivityType);

		aCustomerBusinessDataTO.setCustomerBusinessTypeCode(
				customerBusinessTypeEO != null ? customerBusinessTypeEO.getExternalItemCodeOrDefault() : null);
		aCustomerBusinessDataTO.setCustomerBusinessClassificationCode(
				customerBusinessClassificationEO != null ? customerBusinessClassificationEO.getExternalItemCodeOrDefault() : null);
		aCustomerBusinessDataTO.setCustomerCategoryCode(customerCategoryEO != null ? customerCategoryEO.getExternalItemCodeOrDefault() : null);
		aCustomerBusinessDataTO.setCustomerBusinessActivityType(customerBusinessActivityType);
		aCustomerBusinessDataTO.setCustomerActivityCode(customerBusinessActivityCode);
		aCustomerBusinessDataTO.setFirstContactDate(
				aCustomerEO.getFirstContactDate() == null ? null : BCsWsSoapUtils.createSoapCompatibleDateTime(aCustomerEO.getFirstContactDate()));

		aCustomerBusinessDataTO.setCustomerInternationalPerimeterType(resolveCustomerInternationalPerimeterType(marketEO));
		aCustomerBusinessDataTO.setCustomerInternationalStateType(resolveMarketTypeDependentValue(
				aCustomerEO,
				this::resolveCustomerStateType,
				true,
				marketEO));

		aCustomerBusinessDataTO.setInternationalPriorityClassificationCode(resolveMarketTypeDependentValue(
				customerClassificationEO,
				BCcCustomerClassificationEO::getExternalItemCodeOrDefault,
				true,
				marketEO));
		aCustomerBusinessDataTO.setInternationalTrafficLightCode(resolveMarketTypeDependentValue(
				customerTrafficLightEO,
				BCcCustomerTrafficLightEO::getExternalItemCodeOrDefault,
				true,
				marketEO));

		aCustomerBusinessDataTO.setCustomerNationalPerimeterType(resolveCustomerNationalPerimeterType(aCustomerEO));
		aCustomerBusinessDataTO.setCustomerNationalStateType(resolveMarketTypeDependentValue(
				aCustomerEO,
				this::resolveCustomerStateType,
				false,
				marketEO));

		aCustomerBusinessDataTO.setNationalPriorityClassificationCode(resolveMarketTypeDependentValue(
				customerClassificationEO,
				BCcCustomerClassificationEO::getExternalItemCodeOrDefault,
				false,
				marketEO));
		aCustomerBusinessDataTO.setNationalTrafficLightCode(resolveMarketTypeDependentValue(
				customerTrafficLightEO,
				BCcCustomerTrafficLightEO::getExternalItemCodeOrDefault,
				false,
				marketEO));

		aCustomerBusinessDataTO.setCustomerSourceOrOriginCode(
				customerOriginEO != null ? customerOriginEO.getExternalItemCodeOrDefault() : null);
		aCustomerBusinessDataTO.setInvoicingLevel(resolveProtocolInvoicingLevel(protocolTypeEO));

		aCustomerBusinessDataTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		aCustomerBusinessDataTO.setLeadTimeTypeCode(paymentTermLeadTimeTypeEO == null
				? null
				: paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode());
		aCustomerBusinessDataTO.setLeadTimeTypeLocalization(
				paymentTermLeadTimeTypeEO == null
						? null
						: fillPmsLeadTimeTypeLocalizationTO(
								new BCcgdTextLocalizationTO(),
								paymentTermLeadTimeTypeEO));
		aCustomerBusinessDataTO.setLeadTimeCode(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getPaymentTermLeadTimeCode());
		aCustomerBusinessDataTO.setLeadTimeInDays(paymentTermLeadTimeEO == null
				? null
				: paymentTermLeadTimeEO.getLeadTimeInDays());

		return aCustomerBusinessDataTO;
	}

	/**
	 * Fills {@link BCiPmsLeadTimeTypeLocalizationTO}
	 *
	 * @param aLeadTimeTypeLocalizationTO TO to fill
	 * @param aPaymentTermLeadTimeTypeEO payment term lead time type EO
	 * @return filled TO
	 */
	public BCigdTextLocalizationTO fillPmsLeadTimeTypeLocalizationTO(
			BCigdTextLocalizationTO aLeadTimeTypeLocalizationTO,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO) {

		Map<Locale, BCiLocalizedTextTO> locLocalizedValueMap = BCsCommonConsts.SUPPORTED_LOCALE_SET.stream()
				.map(e -> {
					String text = BCsLocalizator.getText(aPaymentTermLeadTimeTypeEO.getDatabaseResourceKey(), e);
					BCcgdLocalizedTextTO locLocalizedText = new BCcgdLocalizedTextTO();
					locLocalizedText.setLocalizedText(text);
					locLocalizedText.setLocale(e);
					return locLocalizedText;
				}).collect(Collectors.toMap(BCcgdLocalizedTextTO::getLocale, e -> e));

		aLeadTimeTypeLocalizationTO.setLocalizedValues(locLocalizedValueMap);
		return aLeadTimeTypeLocalizationTO;
	}

	/**
	 * Fills {@link BCiPmsCustomerCommonDataTO}
	 *
	 * @param aCustomerCommonDataTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerIdentificationTO customer identification TO
	 * @param aParentCustomerIdentificationTO parent customer identification TO
	 * @param aOwnerUserIdList owner user ID list
	 * @param aAddressTO address TO
	 * @return filled TO
	 */
	public BCigdPmsCustomerCommonDataTO fillPmsCustomerCommonDataTO(
			BCigdPmsCustomerCommonDataTO aCustomerCommonDataTO,
			BCcCustomerEO aCustomerEO,
			BCiPmsCustomerIdentification aCustomerIdentificationTO,
			BCiPmsCustomerIdentification aParentCustomerIdentificationTO,
			List<BCiPmsUserId> aOwnerUserIdList,
			BCiAddress aAddressTO) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCcCustomerBusinessClassificationEO customerBusinessClassificationEO = aCustomerEO.getCustomerBusinessClassification();
		BCcCustomerBranchEO customerBranchEO = aCustomerEO.getCustomerBranch();
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();

		aCustomerCommonDataTO.setCustomerIdentification(aCustomerIdentificationTO);
		aCustomerCommonDataTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerCommonDataTO.setCustomerBusinessType(
				customerBusinessTypeEO != null ? customerBusinessTypeEO.getExternalItemCodeOrDefault() : null);
		aCustomerCommonDataTO.setCustomerBusinessClassification(
				customerBusinessClassificationEO != null ? customerBusinessClassificationEO.getExternalItemCodeOrDefault() : null);
		aCustomerCommonDataTO.setCustomerCurrencyCode(Iso3CurrencyCode.fromValue(marketEO.getCurrency().getExternalItemCodeOrDefault()));
		aCustomerCommonDataTO.setCustomerParentIdentification(aParentCustomerIdentificationTO);
		aCustomerCommonDataTO.setOwnerUserIdList(aOwnerUserIdList);
		aCustomerCommonDataTO.setCustomerIndustryBranch(customerBranchEO != null ? customerBranchEO.getExternalItemCodeOrDefault() : null);
		aCustomerCommonDataTO.setCustomerAddress(aAddressTO);
		aCustomerCommonDataTO.setCustomerTelephone(aCustomerEO.getPhone());
		aCustomerCommonDataTO.setCustomerEmail(aCustomerEO.getEmail());
		aCustomerCommonDataTO.setCustomerWeb(aCustomerEO.getWww());

		return aCustomerCommonDataTO;
	}

	private BCnPmsCustomerInternationalPerimeterType resolveCustomerInternationalPerimeterType(BCcMarketEO aMarketEO) {
		if (aMarketEO.isInternationalMarket()) {
			return BCnPmsCustomerInternationalPerimeterType.INTERNATIONAL;
		}
		else {
			return BCnPmsCustomerInternationalPerimeterType.NATIONAL;
		}

	}

	private BCnPmsCustomerNationalPerimeterType resolveCustomerNationalPerimeterType(BCcCustomerEO aCustomerEO) {
		if (aCustomerEO.isLeaser()) {
			return BCnPmsCustomerNationalPerimeterType.LEASER_LEVEL;
		}

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		switch (customerCareType) {
		case KEY_ACCOUNT_MANAGER:
			return BCnPmsCustomerNationalPerimeterType.NATIONAL;
		case DEALER:
			return BCnPmsCustomerNationalPerimeterType.DEALER_LEVEL;
		default:
			return BCnPmsCustomerNationalPerimeterType.NOT_QUALIFIED;
		}
	}

	private BCnPmsCustomerStateType resolveCustomerStateType(BCcCustomerEO aCustomerEO) {
		switch (aCustomerEO.getCustomerType()) {
		case CUSTOMER:
			return BCnPmsCustomerStateType.CUSTOMER;
		case PROSPECTIVE_CUSTOMER:
			return BCnPmsCustomerStateType.PROSPECT;
		default:
			return null;
		}
	}

	private BCnPmsCustomerBusinessActivityType resolveCustomerBusinessActivityType(BCcCustomerEO aCustomerEO) {
		switch (aCustomerEO.getCustomerType()) {
		case CUSTOMER:
		case PROSPECTIVE_CUSTOMER:
			return BCnPmsCustomerBusinessActivityType.ACTIVE;
		case FORMER_CUSTOMER:
		case FORMER_PROSPECTIVE_CUSTOMER:
			return BCnPmsCustomerBusinessActivityType.INACTIVE;
		default:
			throw new IllegalStateException("Unexpected value: " + aCustomerEO.getCustomerType());
		}
	}

	private String resolveCustomerBusinessActivityCode(BCnPmsCustomerBusinessActivityType aCustomerBusinessActivityType) {

		switch (aCustomerBusinessActivityType) {
		case ACTIVE:
			return "Active";
		case INACTIVE:
			return "Inactive";
		default:
			throw new IllegalStateException("Unexpected value: " + aCustomerBusinessActivityType);
		}
	}

	private BCnProtocolInvoicingLevel resolveProtocolInvoicingLevel(BCcProtocolTypeEO aProtocolTypeEO) {

		if (aProtocolTypeEO == null) {
			return null;
		}

		switch (aProtocolTypeEO.getProtocolSalesType()) {
		case DIRECT:
			return BCnProtocolInvoicingLevel.BRAND;
		case INDIRECT:
		case CENTRALIZED:
			return BCnProtocolInvoicingLevel.DEALER;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolTypeEO.getProtocolSalesType());
		}
	}

	private BCnProtocolInvoicingLevel resolveProtocolInvoicingLevel(BCcProtocolEO aProtocolEO) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		BCnProtocolInvoicingLevel protocolInvoicingLevel = resolveProtocolInvoicingLevel(protocolTypeEO);
		return protocolInvoicingLevel;
	}

	protected final BCcProtocolTypeEO resolveProtocolType(BCcCustomerEO aCustomerEO, BCcDataId aMarketMandantId) {
		List<BCcProtocolTypeEO> protocolTypeList = aCustomerEO.getProtocolCollection().stream()
				.filter(e -> !BCnProtocolState.CANCELED.equals(e.getProtocolState()) && !BCnProtocolState.REFUSED.equals(e.getProtocolState()))
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getProtocolBaseCondition().getProtocolType().getMarketMandant().getMarketMandantId(),
						aMarketMandantId))
				.map(e -> e.getProtocolBaseCondition().getProtocolType())
				.distinct()
				.limit(2)
				.collect(Collectors.toList());

		if (protocolTypeList.size() != 1) {
			return null;
		}
		return protocolTypeList.get(0);
	}

	private <T, S> S resolveMarketTypeDependentValue(
			T aSource,
			Function<T, S> aValueExtractor,
			boolean aIsInternationalValue,
			BCcMarketEO aMarketEO) {

		if (aSource == null) {
			return null;
		}

		if (aIsInternationalValue != aMarketEO.isInternationalMarket()) {
			return null;
		}

		S value = aValueExtractor.apply(aSource);
		return value;

	}

	/**
	 * Fills {@link BCiPmsCustomerHierarchyDataTO}
	 *
	 * @param aCustomerHierarchyDataTO TO to fill
	 * @param aCustomerHierarchyType customer hierarchy type
	 * @param aCustomerBusinessDataTO customer business data TO
	 * @return filled TO
	 */
	public BCigdPmsCustomerHierarchyDataTO fillPmsCustomerHierarchyDataTO(
			BCigdPmsCustomerHierarchyDataTO aCustomerHierarchyDataTO,
			BCnPmsCustomerHierarchyType aCustomerHierarchyType,
			BCiPmsCustomerBusinessDataTO aCustomerBusinessDataTO) {

		aCustomerHierarchyDataTO.setCustomerHierarchyType(aCustomerHierarchyType);
		aCustomerHierarchyDataTO.setCustomerParentBusinessData(aCustomerBusinessDataTO);

		return aCustomerHierarchyDataTO;
	}

	/**
	 * Fills {@link BCigdPmsUserId}
	 *
	 * @param aPmsUserIdTO TO to fill
	 * @param aUserEO user EO
	 * @return filled TO
	 */
	public BCigdPmsUserId fillPmsUserIdTO(BCigdPmsUserId aPmsUserIdTO, BCcUserEO aUserEO) {

		fillPmsSystemSpecificStringInformation(
				aPmsUserIdTO,
				BCnPmsKind.FLEETSALES,
				null,
				aUserEO.getUserCode());

		return aPmsUserIdTO;
	}

	/**
	 * Fills {@link BCiPmsSystemSpecificStringInformation}
	 *
	 * @param aPmsSystemSpecificStringInformationTO TO to fill
	 * @param aPmsKind pms kind
	 * @param aPmsReference pms reference
	 * @param aValue value
	 * @return filled TO
	 */
	public BCigdPmsSystemSpecificStringInformation fillPmsSystemSpecificStringInformation(
			BCigdPmsSystemSpecificStringInformation aPmsSystemSpecificStringInformationTO,
			BCnPmsKind aPmsKind,
			String aPmsReference,
			String aValue) {

		aPmsSystemSpecificStringInformationTO.setPmsKind(aPmsKind);
		aPmsSystemSpecificStringInformationTO.setPmsReference(aPmsReference);
		aPmsSystemSpecificStringInformationTO.setValue(aValue);

		return aPmsSystemSpecificStringInformationTO;
	}

	/**
	 * Fills {@link BCiAddress}
	 *
	 * @param aAddressTO TO to fill
	 * @param aCustomerEO customer EO
	 * @return filled TO
	 */
	public BCigdAddress fillAddressTO(BCigdAddress aAddressTO, BCcCustomerEO aCustomerEO) {

		aAddressTO.setStreetName(aCustomerEO.getStreet());
		aAddressTO.setStreetHouseNumber(aCustomerEO.getStreetNumber());
		aAddressTO.setAddressComplement1(aCustomerEO.getCustomerAddress1());
		aAddressTO.setAddressComplement2(aCustomerEO.getCustomerAddress2());
		aAddressTO.setCity(aCustomerEO.getCity());
		aAddressTO.setCountry(aCustomerEO.getCountry().getExternalItemCodeOrDefault());
		aAddressTO.setProvince(aCustomerEO.getProvince());
		aAddressTO.setZIP(aCustomerEO.getZip());

		return aAddressTO;
	}

	/**
	 * Fills {@link BCiPmsCustomerIdentification}
	 *
	 * @param aPmsCustomerIdentificationTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerNationalIdType national type
	 * @param aCustomerRrdiIdTypeList rrdi list
	 * @return filled TO
	 */
	public BCigdPmsCustomerIdentification fillPmsCustomerIdentificationTO(
			BCigdPmsCustomerIdentification aPmsCustomerIdentificationTO,
			BCcCustomerEO aCustomerEO,
			BCiCustomerNationalIdType aCustomerNationalIdType,
			List<BCiCustomerRrdiIdType> aCustomerRrdiIdTypeList) {

		aPmsCustomerIdentificationTO.setFleetSalesCustomerCode(aCustomerEO.getCustomerCode());
		aPmsCustomerIdentificationTO.setCustomerNationalIdType(aCustomerNationalIdType);
		aPmsCustomerIdentificationTO.setRrdiIdList(aCustomerRrdiIdTypeList);

		return aPmsCustomerIdentificationTO;
	}

	/**
	 * Fills {@link BCiCustomerNationalIdType}
	 *
	 * @param aCustomerNationalIdType TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCountry country
	 * @return filled TO
	 */
	public BCiCustomerNationalIdType fillCustomerNationalIdType(
			BCigdCustomerNationalIdType aCustomerNationalIdType,
			BCcCustomerEO aCustomerEO,
			String aCountry) {
		aCustomerNationalIdType.setCustomerNationalId(aCustomerEO.getCustomerNationalIdent());
		aCustomerNationalIdType.setCountryCode(aCountry);

		return aCustomerNationalIdType;
	}

	/**
	 * Fills {@link BCigdCustomerRrdiIdType}
	 *
	 * @param aCustomerRrdiIdType TO to fill
	 * @param aRrdiNumber rrdi number
	 * @param aStellantisBrand brand
	 * @return filled TO
	 */
	public BCigdCustomerRrdiIdType fillCustomerRrdiIdType(
			BCigdCustomerRrdiIdType aCustomerRrdiIdType,
			String aRrdiNumber,
			BCnStellantisBrand aStellantisBrand) {
		aCustomerRrdiIdType.setRrdiNumber(aRrdiNumber);
		aCustomerRrdiIdType.setBrandCode(aStellantisBrand != null ? aStellantisBrand.getCode() : null);

		return aCustomerRrdiIdType;
	}

	/**
	 * Fills {@link BCiPmsProtocolChangeDataTO}
	 *
	 * @param aPmsProtocolChangeDataTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aProtocolLevel the protocol level
	 * @param aCurrencyCode currency code
	 * @param aPmsCustomerIdentification pms customer identification
	 * @param aProtocolCarModelDiscountDataList protocol car model discount data list
	 * @return filled TO
	 */
	public BCigdPmsProtocolChangeDataTO fillPmsProtocolChangeDataTO(
			BCigdPmsProtocolChangeDataTO aPmsProtocolChangeDataTO,
			BCcProtocolEO aProtocolEO,
			BCnProtocolLevel aProtocolLevel,
			BCnIso3CurrencyCode aCurrencyCode,
			BCiPmsCustomerIdentification aPmsCustomerIdentification,
			List<BCiPmsProtocolCarModelDataTO> aProtocolCarModelDiscountDataList) {

		BCnProtocolInvoicingLevel protocolInvoicingLevel = resolveProtocolInvoicingLevel(aProtocolEO);

		aPmsProtocolChangeDataTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aPmsProtocolChangeDataTO.setCustomerIdentification(aPmsCustomerIdentification);
		aPmsProtocolChangeDataTO.setProtocolLevel(aProtocolLevel);
		aPmsProtocolChangeDataTO.setValidSince(BCsWsSoapUtils.createSoapCompatibleDateTime(aProtocolEO.getValidSince()).toLocalDate());
		aPmsProtocolChangeDataTO.setValidUntil(BCsWsSoapUtils.createSoapCompatibleDateTime(aProtocolEO.getValidUntil()).toLocalDate());
		aPmsProtocolChangeDataTO.setProtocolCurrency(aCurrencyCode);
		aPmsProtocolChangeDataTO.setProtocolInvoicing(protocolInvoicingLevel);
		aPmsProtocolChangeDataTO.setProtocolCarModelDiscountDataList(aProtocolCarModelDiscountDataList);

		return aPmsProtocolChangeDataTO;
	}

	/**
	 * Fills {@link BCiPmsProtocolCarModelDataTO}
	 *
	 * @param aPmsProtocolCarModelDataTO TO to fill
	 * @param aProtocolCarModelEO protocol car model EO
	 * @param aExternalCarLineEO external car line EO
	 * @param aProtocolCarFamilyModelVersionList protocol car family model version list
	 * @param aOptionalEquipmentDiscountList optional equipment discount list
	 * @return filled TO
	 */
	public BCigdPmsProtocolCarModelDataTO fillPmsProtocolCarModelDataTO(
			BCigdPmsProtocolCarModelDataTO aPmsProtocolCarModelDataTO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcExternalCarLineEO aExternalCarLineEO,
			List<BCiPmsProtocolCarModelDiscountVersionDataTO> aProtocolCarFamilyModelVersionList,
			List<BCiCarModelOptionalEquipmentDiscount> aOptionalEquipmentDiscountList) {

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel();
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		BCcPercentOrMoneyAmountData discount = new BCcPercentOrMoneyAmountData(aProtocolCarModelEO.getDiscount());
		String discountDetailComment = resolveDiscountDetailComment(aProtocolCarModelEO);

		aPmsProtocolCarModelDataTO.setCarModelDiscountCode(aProtocolCarModelEO.getProtocolCarModelCode());
		aPmsProtocolCarModelDataTO.setCarModelCode(carModelEO.getCarModelCode());
		aPmsProtocolCarModelDataTO.setCarModelFamilyName(aExternalCarLineEO == null ? null : aExternalCarLineEO.getCarLineName());
		aPmsProtocolCarModelDataTO.setCarModelName(carModelEO.getCarModelName());
		aPmsProtocolCarModelDataTO.setCarModelRange(aExternalCarLineEO == null ? null : aExternalCarLineEO.getCarLineCode());
		aPmsProtocolCarModelDataTO.setValidSince(BCsWsSoapUtils.createSoapCompatibleDateTime(aProtocolCarModelEO.getValidSince()).toLocalDate());
		aPmsProtocolCarModelDataTO.setValidUntil(BCsWsSoapUtils.createSoapCompatibleDateTime(aProtocolCarModelEO.getValidUntil()).toLocalDate());
		aPmsProtocolCarModelDataTO.setDiscountType(resolveDiscountTypeCode(aProtocolCarModelEO));
		aPmsProtocolCarModelDataTO.setDiscount(discount);
		aPmsProtocolCarModelDataTO.setDiscountDetailComment(discountDetailComment);
		aPmsProtocolCarModelDataTO.setRestMargin(null); /* HPTASK vojtech.foret 10.01.2022 13:36  */
		aPmsProtocolCarModelDataTO.setFreeToMoveMargin(null); /* HPTASK vojtech.foret 10.01.2022 13:36  */
		aPmsProtocolCarModelDataTO.setCarFamilyModelVersions(aProtocolCarFamilyModelVersionList);
		aPmsProtocolCarModelDataTO.setOptionalEquipmentDiscounts(aOptionalEquipmentDiscountList);

		return aPmsProtocolCarModelDataTO;
	}

	private String resolveDiscountDetailComment(BCcProtocolCarModelEO aProtocolCarModelEO) {
		String comment = Stream.of(
						aProtocolCarModelEO.getCarModelComment(),
						aProtocolCarModelEO.getPremiumComment())
				.filter(StringUtils::isNotEmpty)
				.collect(Collectors.joining(" "));
		return comment;
	}

	private BCnCarModelDiscountType resolveDiscountTypeCode(BCcProtocolCarModelEO aProtocolCarModelEO) {

		BCnDiscountType discountType = aProtocolCarModelEO.getDiscountType();
		if (BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS.equals(discountType)) {
			return BCnCarModelDiscountType.PRICE_LIST_WITHOUT_OPTION;
		}
		else if (BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(discountType)) {
			return BCnCarModelDiscountType.PRICE_LIST_WITH_OPTION;
		}
		return null;
	}

	/**
	 * Fills {@link BCiPmsProtocolCarModelDiscountVersionDataTO}
	 *
	 * @param aPmsProtocolCarModelDiscountVersionDataTO TO to fill
	 * @param aCarModelVersionEO protocol car model version EO
	 * @return filled TO
	 */
	public BCigdPmsProtocolCarModelDiscountVersionDataTO fillPmsProtocolCarModelDiscountVersionDataTO(
			BCigdPmsProtocolCarModelDiscountVersionDataTO aPmsProtocolCarModelDiscountVersionDataTO,
			BCcCarModelVersionEO aCarModelVersionEO) {

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();

		aPmsProtocolCarModelDiscountVersionDataTO.setLcdv16Code(externalCarModelVersionEO.getCarModelVersionCode());
		aPmsProtocolCarModelDiscountVersionDataTO.setCarModelFamilyLongVersionName(externalCarModelVersionEO.getCarModelVersionName());
		aPmsProtocolCarModelDiscountVersionDataTO.setStatus(resolveGeosStatus(externalCarModelVersionEO.getState()));
		aPmsProtocolCarModelDiscountVersionDataTO.setOrderable(externalCarModelVersionEO.getSortOrder() != null);
		aPmsProtocolCarModelDiscountVersionDataTO.setDisplayOrder(externalCarModelVersionEO.getSortOrder());

		return aPmsProtocolCarModelDiscountVersionDataTO;
	}

	private BCnGeosStatus resolveGeosStatus(BCnCarModelAttributeState aCarModelAttributeState) {
		switch (aCarModelAttributeState) {
		case NEVER_OPENED:
			return BCnGeosStatus.FUTURE;
		case OPEN:
			return BCnGeosStatus.OPEN;
		case DEPRECATED:
			return BCnGeosStatus.CLOSEDWITHSTOCK;
		case CLOSED:
			return BCnGeosStatus.CLOSED;
		default:
			throw new IllegalStateException("Unknown car model attribute state: " + aCarModelAttributeState);
		}
	}

	/**
	 * Fills {@link BCiCarModelOptionalEquipmentDiscount}
	 *
	 * @param aCarModelOptionalEquipmentDiscount TO to fill
	 * @param aProtocolCarModelOptionEO protocol car model option EO
	 * @param aCurrencyCode currency code
	 * @return filled TO
	 */
	public BCigdCarModelOptionalEquipmentDiscount fillCarModelOptionalEquipmentDiscount(
			BCigdCarModelOptionalEquipmentDiscount aCarModelOptionalEquipmentDiscount,
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO,
			BCnIso3CurrencyCode aCurrencyCode) {

		BCcCarModelOptionEO carModelOptionEO = aProtocolCarModelOptionEO.getCarModelOption();
		BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelOptionEO.getExternalCarModelOption();

		BCcPercentOrMoneyAmountData discount = null;
		if (aProtocolCarModelOptionEO.getDiscount() != null) {
			discount = new BCcPercentOrMoneyAmountData(aProtocolCarModelOptionEO.getDiscount());
		}
		else if (aProtocolCarModelOptionEO.getDiscountAmount() != null) {
			discount = new BCcPercentOrMoneyAmountData(new BCcMoneyAmount(aProtocolCarModelOptionEO.getDiscountAmount(), aCurrencyCode));
		}

		aCarModelOptionalEquipmentDiscount.setCode(externalCarModelOptionEO.getCarModelOptionCode());
		aCarModelOptionalEquipmentDiscount.setName(externalCarModelOptionEO.getCarModelOptionName());
		aCarModelOptionalEquipmentDiscount.setDiscount(discount);
		aCarModelOptionalEquipmentDiscount.setValidSince(carModelOptionEO.getValidSince() == null
				? null
				: BCsWsSoapUtils.createSoapCompatibleDateTime(carModelOptionEO.getValidSince()).toLocalDate());
		aCarModelOptionalEquipmentDiscount.setValidUntil(carModelOptionEO.getValidUntil() == null
				? null
				: BCsWsSoapUtils.createSoapCompatibleDateTime(carModelOptionEO.getValidUntil()).toLocalDate());

		return aCarModelOptionalEquipmentDiscount;
	}

	/**
	 * Fills {@link BCigdPsaErrorTO}
	 *
	 * @param aPmsProtocolManagementErrorTO the pms protocol management error to
	 * @param aErrorCode the error code
	 * @return Filled TO
	 */
	public BCigdPsaErrorTO<BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode> fillPmsProtocolManagementErrorTO(
			BCigdPsaErrorTO<BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode> aPmsProtocolManagementErrorTO,
			BCnPmsQueryChangesOfCustomerProtocolForDealerExceptionErrorCode aErrorCode) {
		aPmsProtocolManagementErrorTO.setErrorCode(aErrorCode);
		aPmsProtocolManagementErrorTO.setDetailMessage(aErrorCode.getDefaultMessage());
		return aPmsProtocolManagementErrorTO;
	}
}

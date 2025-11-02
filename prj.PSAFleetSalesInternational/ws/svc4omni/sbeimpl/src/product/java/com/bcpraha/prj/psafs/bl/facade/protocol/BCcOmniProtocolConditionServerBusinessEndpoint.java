package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.Valid;

import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcBcDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountProtocolSalesTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniCarLineDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniErrorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniPromoCodeDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolCarModelOptionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolCarModelVersionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolConditionsForVersionsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniProtocolLeaserDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniResponseCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCcgdOmniSubSubChannelTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniCarLineDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniCarModelSelectorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniDealerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniErrorTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniPromoCodeDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolCarModelOptionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolCarModelVersionDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionServerBusinessEndpoint;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionsForVersionsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolConditionsForVersionsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniProtocolLeaserDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniRequestCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniResponseCustomerDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniResultOptionTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCiOmniSubSubChannelTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCigdOmniPromoCodeDataTO;
import com.bcpraha.prj.psafs.ws.svc4omni.BCnOmniErrorType;

/**
 * <p>
 * Title: {@link BCcOmniProtocolConditionServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: OMNI Protocol Condition Server Business Endpoint
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.12.2022 13:12
 */
@Service
@Validated
public class BCcOmniProtocolConditionServerBusinessEndpoint extends BCcBcDefServerBusinessEndpoint implements
		BCiOmniProtocolConditionServerBusinessEndpoint {

	@Autowired
	private BCcOmniProtocolConditionTOHelper omniProtocolConditionTOHelper;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_CAR_MODEL_VERSION_LIST)
	public BCiOmniProtocolConditionsForVersionsResponseTO getProtocolConditionsForVersions(BCiOmniProtocolConditionsForVersionsRequestTO aRequestTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCiOmniRequestCustomerDataTO customerRequestDataTO = aRequestTO.getCustomerData();
		BCiOmniResultOptionTO webServiceResultsTO = aRequestTO.getResultOption();
		BCnStellantisBrand brand = customerRequestDataTO.getBrand();
		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(customerRequestDataTO.getCountryIso2Code(), brand);

		List<BCiOmniErrorTO> errorList = new ArrayList<>();

		Locale preferredLocale = resolvePreferredLocale(aRequestTO.getLanguageCode(), errorList);

		BCcCustomerEO customerEO = null;
		if (customerRequestDataTO.getExternalC1stCustomerIdent() != null) {
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.C1ST.getItemCode());

			BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(
					externalSystemEO.getExternalSystemId(),
					marketMandantEO.getMarketId(),
					marketMandantEO.getMarketMandantId(),
					customerRequestDataTO.getExternalC1stCustomerIdent());

			if (externalCustomerEO == null) {
				appendError(
						errorList,
						BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE,
						"Customer not found for account ID: " + customerRequestDataTO.getExternalC1stCustomerIdent());
			}
			else {
				customerEO = externalCustomerEO.getCustomer();
			}
		}
		else if (customerRequestDataTO.getCustomerNationalIdent() != null) {
			customerEO = customerDAO.findCustomerByNationalIdent(marketMandantEO.getMarketId(), customerRequestDataTO.getCustomerNationalIdent());

			if (customerEO == null) {
				appendError(
						errorList,
						BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE,
						"Customer not found for national ID: " + customerRequestDataTO.getCustomerNationalIdent());
			}
		}
		else {
			appendError(
					errorList,
					BCnOmniErrorType.INSUFFICIENT_DATA,
					"At least one customer identifier has to be provided");
		}

		BCcDataId dealerId = null;
		String dealerCode = null;
		BCcCentralAccountEO centralAccountEO = null;
		BCiOmniDealerDataTO dealerData = aRequestTO.getDealerData();
		if (dealerData != null && dealerData.getExternalDealerCode() != null) {
			BCcDataId marketMandantId = marketMandantEO.getMarketMandantId();
			dealerCode = dealerData.getExternalDealerCode();
			dealerId = dealerCoreService.findDealer(marketMandantId, dealerCode, dealerData.getWebDacOic(), true);
			if (dealerId == null) {
				centralAccountEO = findCentralAccount(marketMandantId, dealerCode);
				if (centralAccountEO == null) {
					appendError(
							errorList,
							BCnOmniErrorType.UNKNOWN_DEALER_CODE,
							"No active dealer/central account found for dealer ID: " + dealerCode);
				}
			}
		}

		BCiOmniResponseCustomerDataTO customerResponseDataTO;
		if (customerEO == null) {
			customerResponseDataTO = null;
		}
		else {
			BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = resolveCurrentCustomerPaymentTerm(customerEO);
			customerResponseDataTO = omniProtocolConditionTOHelper.fillResponseCustomerDataTO(
					new BCcgdOmniResponseCustomerDataTO(),
					customerEO,
					currentCustomerPaymentTermEO,
					brand,
					preferredLocale);
		}

		BCcCustomerEO leaserCustomerFilter;
		if (webServiceResultsTO.getLeaserNationalIdent() != null) {
			leaserCustomerFilter = customerDAO.findCustomerByNationalIdent(
					marketMandantEO.getMarketId(),
					webServiceResultsTO.getLeaserNationalIdent());

			if (leaserCustomerFilter == null) {
				appendError(
						errorList,
						BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE,
						"Leaser not found for national ID: " + webServiceResultsTO.getLeaserNationalIdent());
			}
			/* the customer could be leaser in the past... */
//			else if (!leaserCustomerFilter.isLeaser()) {
//				appendError(
//						errorList,
//						BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE,
//						"No valid Leaser-National-ID: " + webServiceResultsTO.getLeaserNationalIdent());
//			}

		}
		else {
			leaserCustomerFilter = null;
		}

		if (!errorList.isEmpty()) {
			return omniProtocolConditionTOHelper.fillProtocolConditionsForVersionsResponseTO(
					new BCcgdOmniProtocolConditionsForVersionsResponseTO(),
					aRequestTO.getRequestData(),
					dealerData,
					customerResponseDataTO,
					null,
					null,
					null,
					errorList);
		}

		if (customerEO == null) {
			throw new IllegalStateException("Customer has to be known");
		}

		BCiOmniCarModelSelectorTO modelSelectorTO = aRequestTO.getCarModelSelector();
		String carModelVersionCodeFilter = modelSelectorTO.getCarModelVersionCode();
		String carLineCodeFilter = modelSelectorTO.getCarLineCode();

		List<BCiOmniProtocolCarModelVersionDataTO> protocolCarModelVersionDataList = new ArrayList<>();
		List<BCiOmniCarLineDataTO> carModelDataList = null;
		Set<BCcProtocolEO> protocolSet = new HashSet<>();
		Map<String, String> carLineCodeNameMap = new HashMap<>();

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				marketMandantEO.getMarketMandantId(),
				null,
				customerEO.getCustomerId(),
				null,
				true,
				leaserCustomerFilter != null ? leaserCustomerFilter.getCustomerId() : null,
				null,
				dealerId == null ? null : List.of(dealerId),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.ACTIVE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Collection<BCnProtocolSalesType> protocolSalesTypeCollection = resolveProtocolSalesTypeCollection(centralAccountEO);

		boolean noValidProtocols = true;
		for (BCcProtocolEO protocolEO : protocolList) {

			if (!validateProtocolType(protocolEO.getProtocolBaseCondition().getProtocolType(), protocolSalesTypeCollection)) {
				continue;
			}
			noValidProtocols = false;

			for (BCcProtocolCarModelEO protocolCarModelEO : protocolEO.getProtocolCarModelCollection()) {

				if (protocolCarModelEO.isDeleted()) {
					continue;
				}

				BCcDateRange validityRange = BCcDateRange.of(protocolCarModelEO.getValidSince(), protocolCarModelEO.getValidUntil());
				if (!BCsCommonUtils.resolveIsInDateRange(validityRange, currentDate)) {
					continue;
				}

				BCcCarModelEO carModelEO = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

				String carLineCode = carModelEO.getCarModelAttributeCollection()
						.stream()
						.filter(e -> BCnCarModelAttributeType.CAR_LINE.equals(e.getAttributeType()))
						.findAny()
						.map(BCcCarModelAttributeEO::getValue)
						.orElseThrow(() -> new IllegalStateException(
								"Carline code not found for protocolCarModel with id: " + protocolCarModelEO.getProtocolCarModelId()));

				if (carLineCodeFilter != null && !carLineCodeFilter.equals(carLineCode)) {
					continue;
				}

				if (webServiceResultsTO.isOnlyCarLinesRequired()) {

					if (carModelVersionCodeFilter != null) {

						boolean hasCorrectLcdvCode = carModelEO.getCarModelVersionCollection()
								.stream()
								.map(BCcCarModelVersionEO::getExternalCarModelVersion)
								.anyMatch(e -> carModelVersionCodeFilter.equals(e.getCarModelVersionCode()));

						if (!hasCorrectLcdvCode) {
							continue;
						}
					}

					carLineCodeNameMap.put(carLineCode, resolveCarLineName(carLineCode, marketMandantEO));
					protocolSet.add(protocolEO);

				}
				else {
					List<BCiOmniProtocolCarModelOptionDataTO> protocolCarModelOptionDataList = null;

					for (BCcCarModelVersionEO carModelVersionEO : carModelEO.getCarModelVersionCollection()) {

						BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();

						if (carModelVersionCodeFilter != null) {
							if (!carModelVersionCodeFilter.equals(externalCarModelVersionEO.getCarModelVersionCode())) {
								continue;
							}
						}

						if (webServiceResultsTO.isCarModelOptionsIncluded() && protocolCarModelOptionDataList == null) {

							protocolCarModelOptionDataList = new ArrayList<>();
							for (BCcProtocolCarModelOptionEO protocolCarModelOptionEO : protocolCarModelEO.getProtocolCarModelOptionCollection()) {
								if (!protocolCarModelOptionEO.getSelected()) {
									continue;
								}

								BCiOmniProtocolCarModelOptionDataTO protocolCarModelOptionDataTO = omniProtocolConditionTOHelper.fillProtocolCarModelOptionDataTO(
										new BCcgdOmniProtocolCarModelOptionDataTO(),
										protocolCarModelOptionEO);

								protocolCarModelOptionDataList.add(protocolCarModelOptionDataTO);
							}

						}

						String currentCarLineCode = externalCarModelVersionEO.getCarLineCode();

						BCiOmniProtocolCarModelVersionDataTO protocolCarModelVersionDataTO = omniProtocolConditionTOHelper.fillProtocolCarModelVersionDataTO(
								new BCcgdOmniProtocolCarModelVersionDataTO(),
								carModelVersionEO,
								protocolCarModelEO,
								resolveCarLineName(currentCarLineCode, marketMandantEO),
								currentCarLineCode,
								protocolCarModelOptionDataList);

						protocolCarModelVersionDataList.add(protocolCarModelVersionDataTO);
						protocolSet.add(protocolEO);
					}
				}
			}
		}

		if (noValidProtocols && dealerCode != null) {
			appendError(
					errorList,
					BCnOmniErrorType.NO_ACCESSIBLE_PROTOCOL_FOR_DEALER,
					"There are no protocols accessible for dealer ID: " + dealerCode);
			return omniProtocolConditionTOHelper.fillProtocolConditionsForVersionsResponseTO(
					new BCcgdOmniProtocolConditionsForVersionsResponseTO(),
					aRequestTO.getRequestData(),
					dealerData,
					customerResponseDataTO,
					null,
					null,
					null,
					errorList);
		}

		if (webServiceResultsTO.isOnlyCarLinesRequired()) {
			carModelDataList = carLineCodeNameMap.entrySet().stream()
					.map(e -> omniProtocolConditionTOHelper.fillCarModelDataTO(new BCcgdOmniCarLineDataTO(), e.getKey(), e.getValue()))
					.collect(Collectors.toList());
			protocolCarModelVersionDataList = null;
		}

		List<BCiOmniProtocolDataTO> protocolDataList = new ArrayList<>(protocolSet.size());
		for (BCcProtocolEO protocolEO : protocolSet) {

			List<BCiOmniPromoCodeDataTO> promoCodeList = new ArrayList<>();
			for (BCcProtocolPromoCodeEO protocolPromoCodeEO : protocolEO.getProtocolPromoCodeCollection()) {
				BCcPromoCodeEO promoCodeEO = protocolPromoCodeEO.getPromoCode();
				List<BCcProtocolAccountingDefinitionEO> protocolAccountingDefinitionList = protocolDAO.getProtocolAccountingDefinitionList(
						promoCodeEO.getPromoCodeId(),
						null,
						BCcDateRange.of(null, currentDate),
						BCcDateRange.of(currentDate, null));

				List<BCiOmniSubSubChannelTO> subSubChannelList = protocolAccountingDefinitionList.stream()
						.map(e -> omniProtocolConditionTOHelper.fillSubSubChannelTO(new BCcgdOmniSubSubChannelTO(), e))
						.collect(Collectors.toList());

				BCigdOmniPromoCodeDataTO promoCodeTO = omniProtocolConditionTOHelper.fillPromoCodeTO(
						new BCcgdOmniPromoCodeDataTO(),
						promoCodeEO,
						subSubChannelList);

				promoCodeList.add(promoCodeTO);
			}

			List<BCiOmniProtocolLeaserDataTO> protocolLeaserDataList = null;
			if (webServiceResultsTO.isProtocolLeasersIncluded()) {

				protocolLeaserDataList = new ArrayList<>();

				for (BCcProtocolLeaserEO protocolLeaserEO : protocolEO.getProtocolLeaserCollection()) {

					BCcCustomerLeaserEO customerLeaserEO = protocolLeaserEO.getCustomerLeaser();
					BCcCustomerEO leaserEO = customerLeaserEO.getLeaserCustomer();

					if (leaserCustomerFilter != null && !leaserEO.equals(leaserCustomerFilter)) {
						continue;
					}

					BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = resolveCurrentCustomerPaymentTerm(leaserEO);
					String tcoCode = protocolCoreService.resolveProtocolLeaserTcoCode(
							protocolEO.getProtocolId(),
							leaserEO.getCustomerId());
					BCiOmniProtocolLeaserDataTO protocolLeaserDataTO = omniProtocolConditionTOHelper.fillProtocolLeaserDataTO(
							new BCcgdOmniProtocolLeaserDataTO(),
							protocolLeaserEO,
							currentCustomerPaymentTermEO,
							tcoCode,
							preferredLocale);
					protocolLeaserDataList.add(protocolLeaserDataTO);
				}

			}

			BCiOmniProtocolDataTO protocolDataTO = omniProtocolConditionTOHelper.fillProtocolDataTO(
					new BCcgdOmniProtocolDataTO(),
					protocolEO,
					promoCodeList,
					protocolLeaserDataList);

			protocolDataList.add(protocolDataTO);
		}

		return omniProtocolConditionTOHelper.fillProtocolConditionsForVersionsResponseTO(
				new BCcgdOmniProtocolConditionsForVersionsResponseTO(),
				aRequestTO.getRequestData(),
				dealerData,
				customerResponseDataTO,
				carModelDataList,
				protocolCarModelVersionDataList,
				protocolDataList,
				errorList);

	}

	private Locale resolvePreferredLocale(String aLanguageCode, List<BCiOmniErrorTO> aErrorList) {

		if (StringUtils.isEmpty(aLanguageCode)) {
			return null;
		}

		Locale locale;
		try {
			locale = LocaleUtils.toLocale(aLanguageCode);
		}
		catch (Exception ex) {
			appendError(aErrorList, BCnOmniErrorType.UNSUPPORTED_LANGUAGE, ex.getMessage());
			return null;
		}

		if (!BCsCommonConsts.SUPPORTED_LOCALE_SET.contains(locale)) {
			String supportedLanguages = StringUtils.join(BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET, ", ");

			appendError(
					aErrorList,
					BCnOmniErrorType.UNSUPPORTED_LANGUAGE,
					"Unsupported language [" + aLanguageCode + "]. Supported languages are: " + supportedLanguages);
			return null;
		}

		return locale;
	}

	private BCcCustomerPaymentTermEO resolveCurrentCustomerPaymentTerm(BCcCustomerEO aCustomerEO) {
		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = customerTOResolver.resolveCurrentCustomerPaymentTerm(aCustomerEO);
		if (currentCustomerPaymentTermEO == null) {
			return null;
		}
		return BCnCustomerPaymentTermState.HOLD.equals(currentCustomerPaymentTermEO.getState()) ? null : currentCustomerPaymentTermEO;
	}

	private boolean validateProtocolType(
			BCcProtocolTypeEO aProtocolTypeEO,
			Collection<BCnProtocolSalesType> aProtocolSalesTypeCollectionFilter) {
		if (BCnProtocolLevel.NATIONAL.equals(aProtocolTypeEO.getProtocolLevel())) {
			if (!BCnProtocolSalesType.INDIRECT.equals(aProtocolTypeEO.getProtocolSalesType()) && !BCnProtocolSalesType.CENTRALIZED.equals(
					aProtocolTypeEO.getProtocolSalesType())) {
				return false;
			}
		}
		else if (BCnProtocolLevel.LOCAL.equals(aProtocolTypeEO.getProtocolLevel())) {
			if (!BCnProtocolSalesType.INDIRECT.equals(aProtocolTypeEO.getProtocolSalesType())) {
				return false;
			}
		}

		if (aProtocolSalesTypeCollectionFilter != null) {
			if (!aProtocolSalesTypeCollectionFilter.contains(aProtocolTypeEO.getProtocolSalesType())) {
				return false;
			}
		}

		return true;
	}

	private String resolveCarLineName(String aCarLineCode, BCcMarketMandantEO aMarketMandantEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarLineEO externalCarLineEO = carModelDAO.findExternalCarLine(aMarketMandantEO.getMarketMandantId(), aCarLineCode);
		return externalCarLineEO == null ? aCarLineCode : externalCarLineEO.getCarLineName();
	}

	private void appendError(List<BCiOmniErrorTO> aErrorList, BCnOmniErrorType aErrorType, String aDescription) {
		aErrorList.add(omniProtocolConditionTOHelper.fillErrorTO(
				new BCcgdOmniErrorTO(),
				aErrorType.value(),
				aDescription));
	}

	private BCcCentralAccountEO findCentralAccount(BCcDataId aMarketMandantId, String aDealerCode) {

		if (StringUtils.isEmpty(aDealerCode)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Stream<BiFunction<BCcDataId, String, BCcCentralAccountEO>> centralAccountSearchFunctionStream = Stream.of(
				systemDAO::findCentralAccountByRrdiNumber,
				systemDAO::findCentralAccountByWebDacNumber);

		BCcCentralAccountEO centralAccountEO = centralAccountSearchFunctionStream
				.map(e -> e.apply(aMarketMandantId, aDealerCode))
				.filter(Objects::nonNull)
				.findFirst()
				.orElse(null);
		return centralAccountEO;
	}

	private Collection<BCnProtocolSalesType> resolveProtocolSalesTypeCollection(BCcCentralAccountEO aCentralAccountEO) {

		if (aCentralAccountEO == null) {
			return null;
		}

		Collection<BCcCentralAccountProtocolSalesTypeEO> centralAccountProtocolSalesTypeCollection = aCentralAccountEO.getCentralAccountProtocolSalesTypeCollection();

		Collection<BCnProtocolSalesType> protocolSalesTypeCollection = centralAccountProtocolSalesTypeCollection.stream()
				.map(BCcCentralAccountProtocolSalesTypeEO::getProtocolSalesType)
				.collect(Collectors.toList());

		return protocolSalesTypeCollection;
	}

}

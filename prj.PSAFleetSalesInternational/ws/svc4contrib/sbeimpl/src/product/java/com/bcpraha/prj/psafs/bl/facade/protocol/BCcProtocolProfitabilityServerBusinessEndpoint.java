package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiProtocolIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorCode;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCiLcdv16ItemTO;
import com.bcpraha.lib.customer.psa.ws.contrib.common.BCnContribLcdvType;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiProfitabilityServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCxServerProfitabilityStudyCarModelDataQueryException;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCxServerProfitabilityStudyProtocolDataQueryException;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCxServerProfitabilityStudySubmissionException;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdProfitabilityStudyCarModelDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdProfitabilityStudyCarModelProductDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdQueryProfitabilityStudyCarModelDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCcgdQueryProfitabilityStudyProtocolDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityPerCarModelFamilyTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudyCarModelDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudyCarModelProductDataDetailTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudyMainDataTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiProfitabilityStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyCarModelDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyCarModelDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyProtocolDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCiQueryProfitabilityStudyProtocolDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCigdQueryProfitabilityStudyCarModelDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyCarModelDataQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyProtocolDataQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;
import com.bcpraha.lib.ws.BCnWsFaultCategory;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcPsaDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: Implements the protocol profitability integration with CONTRIB system.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 05.12.20 15:39
 */
@Service
@Validated
public class BCcProtocolProfitabilityServerBusinessEndpoint extends BCcPsaDefServerBusinessEndpoint implements
		BCiProfitabilityServerBusinessEndpoint {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCcProtocolProfitabilityTOHelper protocolProfitabilityTOHelper;

	/* HPTASK simon.kohout 30.07.2021 14:44 store it in db */
	private static final int CAR_MODEL_OPEN_REQUEST_HOUR = 6;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROFITABILITY_STUDY)
	public void submitProfitabilityStudy(
			BCiProfitabilityStudySubmissionRequestTO aProfitabilityStudySubmissionRequestTO)
			throws BCxServerProfitabilityStudySubmissionException {

		BCiProtocolIdentificationTO protocolIdentificationTO = aProfitabilityStudySubmissionRequestTO.getProtocolIdentification();

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(
				aProfitabilityStudySubmissionRequestTO.getCountryIso2Code(),
				protocolIdentificationTO.getProtocolId(),
				protocolIdentificationTO.getPsaBrand());

		Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> errorCodeMap = new HashMap<>();
		BCcDataId profitabilityStudyId = resolveProfitabilityStudy(
				marketMandantEO,
				protocolIdentificationTO,
				errorCodeMap);

		if (profitabilityStudyId == null) {
			throw createProfitabilityStudySubmissionException(
					protocolIdentificationTO,
					null,
					aProfitabilityStudySubmissionRequestTO.getProfitabilityStudyCode(),
					marketMandantEO,
					errorCodeMap);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(profitabilityStudyId, LockMode.PESSIMISTIC_WRITE);

		deleteProfitabilityStudyMessages(profitabilityStudyEO);

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();
		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();

		BCiProfitabilityStudyMainDataTO profitabilityStudyMainDataOTO = aProfitabilityStudySubmissionRequestTO.getProfitabilityStudyMainData();

		BCcCurrencyEO currencyEO = null;
		if (profitabilityStudyMainDataOTO.getCurrency() != null) {
			currencyEO = systemDAO.findCurrencyByIso3Code(profitabilityStudyMainDataOTO.getCurrency());
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		profitabilityStudyEO.setProfitabilityStudyCode(aProfitabilityStudySubmissionRequestTO.getProfitabilityStudyCode());
		profitabilityStudyEO.setState(BCnProfitabilityStudyState.VALIDATED);
		profitabilityStudyEO.setCurrency(currencyEO);

		Date validSince = protocolRequestEO != null ? protocolRequestEO.getValidSince() : BCsDateTimeUtils.createCurrentDate();
		Date validUntil = protocolRequestEO != null ? protocolRequestEO.getEffectiveProtocolValidUntil() : protocolEO.getValidUntil();

		profitabilityStudyEO.setValidSince(normalizeValidSince(validSince));
		profitabilityStudyEO.setValidUntil(normalizeValidUntil(validUntil));
		profitabilityStudyEO.setAnnualPotentialCarCount(profitabilityStudyMainDataOTO.getAnnualPotentialVolume() != null
				? profitabilityStudyMainDataOTO.getAnnualPotentialVolume().intValue()
				: null);
		profitabilityStudyEO.setEstimatedRbcvPercentage(profitabilityStudyMainDataOTO.getEstimatedRBCVPercent());
		profitabilityStudyEO.setEstimatedRbcvPerCarAmount(profitabilityStudyMainDataOTO.getEstimatedRBCVPerUnit());
		profitabilityStudyEO.setExchangeRate(profitabilityStudyMainDataOTO.getExchangeRate());
		profitabilityStudyEO.setVolumeBonusConsidered(convertConsideredFlag(profitabilityStudyMainDataOTO.getFlagClientBonusForVolume()));
		profitabilityStudyEO.setRangeBonusConsidered(convertConsideredFlag(profitabilityStudyMainDataOTO.getFlagClientBonusForClientLevel()));
		profitabilityStudyEO.setSpecialBonusConsidered(convertConsideredFlag(profitabilityStudyMainDataOTO.getFlagClientBonusOther()));
		profitabilityStudyEO.setExpiredAt(null);

		profitabilityStudyEO.setChangedBy(userEO);
		profitabilityStudyEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());

		List<BCcProfitabilityStudyCarModelEO> profitabilityStudyCarModelList = new ArrayList<>(profitabilityStudyEO.getProfitabilityStudyCarModelCollection());
		profitabilityStudyCarModelList.forEach(protocolDAO::deleteProfitabilityStudyCarModel);
		protocolDAO.flush();

		BCcCustomerEO customerEO = protocolEO.getCustomer();
		if (protocolRequestEO == null) {
			updateProtocolCarModels(
					profitabilityStudyEO,
					protocolEO,
					aProfitabilityStudySubmissionRequestTO.getProfitabilitiesPerCarModelFamilies(),
					errorCodeMap);

		}
		else {
			updateProtocolRequestCarModels(
					profitabilityStudyEO,
					protocolRequestEO,
					aProfitabilityStudySubmissionRequestTO.getProfitabilitiesPerCarModelFamilies(),
					errorCodeMap);
		}

		if (!errorCodeMap.isEmpty()) {
			throw createProfitabilityStudySubmissionException(
					protocolIdentificationTO,
					profitabilityStudyEO.getProfitabilityStudyId(),
					aProfitabilityStudySubmissionRequestTO.getProfitabilityStudyCode(),
					marketMandantEO,
					errorCodeMap);
		}

		BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
		BCnMandant mandant = contribProvider.resolveExternalMandant(marketMandantEO.getMandant().getMandant());

		scheduleProfitabilityStudyStatusUpdate(
				mandant,
				customerEO.getCustomerCode(),
				protocolEO.getProtocolCode(),
				profitabilityStudyEO.getProfitabilityStudyId(),
				profitabilityStudyEO.getProfitabilityStudyCode(),
				true, null,
				errorCodeMap);
	}

	private BCcDataId resolveProfitabilityStudy(
			BCcMarketMandantEO aMarketMandantEO,
			BCiProtocolIdentificationTO aProtocolIdentificationTO,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		if (aProtocolIdentificationTO == null) {
			appendError(aErrorCodeMap, BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA, "Protocol not found!");
			return null;
		}

		if (aMarketMandantEO == null) {
			appendError(aErrorCodeMap, BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA, "Protocol not found!");
			return null;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.findProtocol(
				aMarketMandantEO.getMarketMandantId(),
				aProtocolIdentificationTO.getProtocolId());
		if (protocolEO == null) {
			BCcCustomerEO customerEO = customerDAO.findCustomer(aMarketMandantEO.getMarketId(), aProtocolIdentificationTO.getCustomerId());
			if (customerEO == null) {
				appendError(aErrorCodeMap, BCnProfitabilityStudySubmissionErrorCode.UNKNOWN_CUSTOMER_CODE, "Customer not found!");
			}
			appendError(aErrorCodeMap, BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA, "Protocol not found!");
			return null;
		}

		if (!BCsObjectUtils.objectsEqual(protocolEO.getCustomer().getCustomerCode(), aProtocolIdentificationTO.getCustomerId())) {
			appendError(aErrorCodeMap, BCnProfitabilityStudySubmissionErrorCode.CUSTOMER_CODE_INCONSISTENT_WITH_PROTOCOL_CODE,
					"Protocol belongs to other customer [" + protocolEO.getCustomer().getCustomerCode() + "]!");
			return null;
		}

		BCnProtocolState protocolState = protocolEO.getProtocolState();
		if (!protocolState.isOpen()) {
			appendError(
					aErrorCodeMap,
					BCnProfitabilityStudySubmissionErrorCode.PROTOCOL_CODE_UNKNOWN_OR_PROTOCOL_CLOSED,
					"Protocol is not in valid state [" + protocolState + "]!");
			return null;
		}

		/* The protocol requests need to be analysed first (before the protocol) */

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				protocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				List.of(BCnProtocolRequestState.CREATED, BCnProtocolRequestState.WAITING),
				null,
				null,
				null,
				null);

		if (!protocolRequestList.isEmpty()) {

			if (protocolRequestList.size() > 1) {
				appendError(
						aErrorCodeMap,
						BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
						"Multiple open change requests");
				return null;
			}

			BCcProtocolRequestEO protocolRequestEO = protocolRequestList.get(0);
			BCcProfitabilityStudyEO profitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
			boolean isValidProfitabilityStudyState = validateProfitabilityStudyState(profitabilityStudyEO);
			if (!isValidProfitabilityStudyState) {
				appendError(
						aErrorCodeMap,
						BCnProfitabilityStudySubmissionErrorCode.STUDY_ALREADY_LINKED_TO_PROTOCOL,
						"Protocol has no valid study!");
				return null;
			}
			else {
				return profitabilityStudyEO.getProfitabilityStudyId();
			}
		}

		if (BCnProtocolState.CREATING.equals(protocolState) || BCnProtocolState.IN_PROCESS.equals(protocolState)
				|| BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState)
				|| BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolState)
				|| BCnProtocolState.DENIED_BY_FINANCE.equals(protocolState)) {

			BCcProfitabilityStudyEO profitabilityStudyEO = protocolEO.getCurrentProfitabilityStudy();
			boolean isValidProfitabilityStudyState = validateProfitabilityStudyState(profitabilityStudyEO);
			if (!isValidProfitabilityStudyState) {
				appendError(
						aErrorCodeMap,
						BCnProfitabilityStudySubmissionErrorCode.STUDY_ALREADY_LINKED_TO_PROTOCOL,
						"Protocol has no valid study!");
				return null;
			}

			return profitabilityStudyEO.getProfitabilityStudyId();
		}
		else {
			appendError(
					aErrorCodeMap,
					BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
					"No open change request or protocol in process!");
			return null;
		}
	}

	private boolean validateProfitabilityStudyState(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		if (aProfitabilityStudyEO == null || (!BCnProfitabilityStudyState.CREATED.equals(aProfitabilityStudyEO.getState())
				&& !BCnProfitabilityStudyState.IN_PROCESS.equals(aProfitabilityStudyEO.getState()))) {
			return false;
		}
		return true;
	}

	private boolean convertConsideredFlag(BigInteger aValue) {
		if (aValue == null) {
			return false;
		}

		if (aValue.compareTo(BigInteger.ONE) < 0) {
			return false;
		}
		return true;
	}

	private BCnDiscountType convertDiscountType(
			String aValue,
			BigDecimal aDiscountValue,
			BCnDiscountType aCurrentValue) {

		BCnDiscountType discountType;
		if (StringUtils.equalsIgnoreCase("PriceListwithoutOption", aValue)) {
			discountType = BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS;
		}
		else if (StringUtils.equalsIgnoreCase("PriceListwithOption", aValue)) {
			discountType = BCnDiscountType.DISCOUNT_WITH_OPTIONS;
		}
		else {
			discountType = aCurrentValue == null ? BCsCommonConsts.DEFAULT_DISCOUNT_TYPE : aCurrentValue;
		}

		return discountType;
	}

	private void updateProtocolCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolEO aProtocolEO,
			List<BCiProfitabilityPerCarModelFamilyTO> aProfitabilityPerCarModelFamilyList,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(aProtocolEO.getProtocolId(), null, false);
		Map<BCcDataId, BCcProtocolCarModelEO> protocolCarModelMap = protocolCarModelList.stream().collect(
				Collectors.toMap(
						e -> e.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
						e -> e));

		for (BCiProfitabilityPerCarModelFamilyTO profitabilityPerCarModelFamilyTO : aProfitabilityPerCarModelFamilyList) {

			BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					profitabilityPerCarModelFamilyTO.getCarModelFamilyCode(),
					aProtocolEO.getProtocolId());

			if (protocolBaseConditionCarModelId == null) {
				appendCarModelNotExistError(profitabilityPerCarModelFamilyTO, aErrorCodeMap);
				continue;
			}
			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelMap.remove(protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

			Integer carCount = profitabilityPerCarModelFamilyTO.getFamilyPotentialVolume() != null
					? profitabilityPerCarModelFamilyTO.getFamilyPotentialVolume().intValue()
					: null;

			if (protocolCarModelEO == null) {
				String protocolCarModelCode = protocolCoreService.generateProtocolCarModelCode(aProtocolEO.getProtocolId());

				protocolCarModelEO = new BCcProtocolCarModelEO();
				protocolCarModelEO.setProtocol(aProtocolEO);
				protocolCarModelEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
				protocolCarModelEO.setProtocolCarModelCode(protocolCarModelCode);
				protocolCarModelEO.setFleetSalesInconsistency(false);
				protocolCarModelEO.setProfleetsInconsistency(false);
				protocolCarModelEO.setDeleted(false);
				protocolCarModelEO.setDeletedInProtocolRequest(null);
				protocolCarModelEO.setProtocolBaseConditionReferenceDate(aProtocolEO.getValidSince());
				protocolCarModelEO.setValidSince(aProtocolEO.getValidSince());
				protocolCarModelEO.setValidUntil(aProtocolEO.getValidUntil());
				protocolCarModelEO.setDealerRestMargin(null);
				protocolCarModelEO.setDealerRestMarginAmount(null);
				protocolCarModelEO.setCarModelComment(null);
				protocolCarModelEO.setPremiumComment(null);
			}

			protocolCarModelEO.setCarCount(carCount);
			protocolCarModelEO.setDiscount(profitabilityPerCarModelFamilyTO.getDiscountPercent());
			protocolCarModelEO.setDiscountType(convertDiscountType(
					profitabilityPerCarModelFamilyTO.getDiscountType(),
					profitabilityPerCarModelFamilyTO.getDiscountPercent(),
					protocolCarModelEO.getDiscountType()));

			if (protocolCarModelEO.getProtocolCarModelId() == null) {
				protocolDAO.insertProtocolCarModel(protocolCarModelEO);
			}

			BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = createProfitabilityStudyCarModel(
					profitabilityPerCarModelFamilyTO,
					aProfitabilityStudyEO,
					protocolBaseConditionCarModelEO.getCarModel());
			protocolCarModelEO.setProfitabilityStudyCarModel(profitabilityStudyCarModelEO);
		}

		if (!protocolCarModelMap.isEmpty()) {

			String carModels = protocolCarModelMap.values().stream()
					.map(aProtocolCarModelEO -> aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel())
					.map(aCarModelEO -> aCarModelEO.getCarModelCode() + " " + aCarModelEO.getCarModelName())
					.collect(Collectors.joining(","));

			appendMissingCarModelError("Missing car models!", carModels, aErrorCodeMap);
		}

		protocolDAO.flush();

		try {
			protocolCoreService.validateProtocolCarModels(aProtocolEO.getProtocolId());
		}
		catch (Throwable aThrowable) {
			appendError(
					aErrorCodeMap,
					BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
					"Protocol is invalid! [" + aThrowable.getMessage() + "]",
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_PROTOCOLISINVALID,
					Collections.singletonList(aThrowable.getMessage()));
		}

	}

	private void appendCarModelNotExistError(
			BCiProfitabilityPerCarModelFamilyTO aProfitabilityPerCarModelFamilyTO,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {
		appendError(
				aErrorCodeMap,
				BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
				"Valid car model does not exist [" + aProfitabilityPerCarModelFamilyTO.getCarModelFamilyCode() + " for given protocol]",
				BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_CARMODELNOTEXIST,
				Collections.singletonList(
						aProfitabilityPerCarModelFamilyTO.getCarModelFamilyCode() + " " + aProfitabilityPerCarModelFamilyTO.getCarModelFamilyName()));
	}

	private void appendMissingCarModelError(
			String aMessage,
			String aCarModels,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {
		appendError(
				aErrorCodeMap,
				BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
				aMessage,
				BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ALLCARMODELSMISSING,
				Collections.singletonList(aCarModels));
	}

	private void updateProtocolRequestCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiProfitabilityPerCarModelFamilyTO> aProfitabilityPerCarModelFamilyList,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<BCcDataId, BCiProfitabilityPerCarModelFamilyTO> profitabilityPerCarModelFamilyTOMap = new HashMap<>();
		for (BCiProfitabilityPerCarModelFamilyTO profitabilityPerCarModelFamilyTO : aProfitabilityPerCarModelFamilyList) {
			BCcDataId protocolRequestCarModelId = protocolCoreService.findProtocolRequestCarModel(
					aProtocolRequestEO.getProtocolRequestId(),
					profitabilityPerCarModelFamilyTO.getCarModelFamilyCode());

			if (protocolRequestCarModelId == null) {
				BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
						aProtocolRequestEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
						profitabilityPerCarModelFamilyTO.getCarModelFamilyCode(),
						aProtocolRequestEO.getProtocol().getProtocolId());

				if (protocolBaseConditionCarModelId == null) {
					appendCarModelNotExistError(profitabilityPerCarModelFamilyTO, aErrorCodeMap);
					continue;
				}
				protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
						aProtocolRequestEO.getProtocolRequestId(),
						protocolBaseConditionCarModelId);
			}

			profitabilityPerCarModelFamilyTOMap.put(protocolRequestCarModelId, profitabilityPerCarModelFamilyTO);

		}

		protocolCoreService.updateProtocolRequestCarModels(
				aProtocolRequestEO.getProtocolRequestId(),
				aProtocolRequestCarModelRequestedData -> {

					BCiProfitabilityPerCarModelFamilyTO profitabilityPerCarModelFamilyTO = profitabilityPerCarModelFamilyTOMap.get(
							aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId());
					if (profitabilityPerCarModelFamilyTO == null) {
						BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(
								aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId());
						BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

						appendMissingCarModelError(
								"Missing car models! [" + aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId() + "]",
								carModelEO.getCarModelCode(),
								aErrorCodeMap);
						return;
					}
					BigDecimal discountPercent = profitabilityPerCarModelFamilyTO.getDiscountPercent();
					Integer carCount = profitabilityPerCarModelFamilyTO.getFamilyPotentialVolume() != null
							? profitabilityPerCarModelFamilyTO.getFamilyPotentialVolume().intValue()
							: null;

					aProtocolRequestCarModelRequestedData.setRequestedCarCount(carCount);
					aProtocolRequestCarModelRequestedData.setRequestedDiscount(discountPercent);
				});

		profitabilityPerCarModelFamilyTOMap.forEach((protocolRequestCarModelId, value) -> {
			BCiProfitabilityPerCarModelFamilyTO profitabilityPerCarModelFamilyTO = profitabilityPerCarModelFamilyTOMap.get(
					protocolRequestCarModelId);

			BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
					protocolRequestCarModelId,
					LockMode.NONE);

			BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());
			BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

			BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = createProfitabilityStudyCarModel(
					profitabilityPerCarModelFamilyTO,
					aProfitabilityStudyEO,
					carModelEO);
			protocolRequestCarModelEO.setProfitabilityStudyCarModel(profitabilityStudyCarModelEO);
		});

		protocolDAO.flush();
		try {
			protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestEO.getProtocolRequestId());
		}
		catch (Throwable aThrowable) {
			appendError(
					aErrorCodeMap,
					BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA,
					"Request is invalid! [" + aThrowable.getMessage() + "]",
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_REQUESTISINVALID,
					Collections.singletonList(aThrowable.getMessage()));
		}

	}

	private BCcProfitabilityStudyCarModelEO createProfitabilityStudyCarModel(
			BCiProfitabilityPerCarModelFamilyTO aProfitabilityPerCarModelFamilyTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcCarModelEO aCarModelEO) {

		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = new BCcProfitabilityStudyCarModelEO();
		profitabilityStudyCarModelEO.setProfitabilityStudy(aProfitabilityStudyEO);
		profitabilityStudyCarModelEO.setCarModel(aCarModelEO);
		profitabilityStudyCarModelEO.setCarCount(aProfitabilityPerCarModelFamilyTO.getFamilyPotentialVolume() != null
				? aProfitabilityPerCarModelFamilyTO.getFamilyPotentialVolume().intValue()
				: null);
		profitabilityStudyCarModelEO.setDiscountType(convertDiscountType(
				aProfitabilityPerCarModelFamilyTO.getDiscountType(),
				aProfitabilityPerCarModelFamilyTO.getDiscountPercent(),
				null));
		profitabilityStudyCarModelEO.setDiscount(aProfitabilityPerCarModelFamilyTO.getDiscountPercent());
		profitabilityStudyCarModelEO.setDiscountAmount(aProfitabilityPerCarModelFamilyTO.getDiscountAmount());
		profitabilityStudyCarModelEO.setEstimatedRbcvPerCarPercentage(aProfitabilityPerCarModelFamilyTO.getFamilyEstimatedRCBVPercent());
		profitabilityStudyCarModelEO.setEstimatedRbcvPerCarAmount(aProfitabilityPerCarModelFamilyTO.getFamilyEstimatedRCBVPerUnit());

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		profitabilityStudyCarModelEO = protocolDAO.insertProfitabilityStudyCarModel(
				profitabilityStudyCarModelEO);

		return profitabilityStudyCarModelEO;
	}

	private void appendError(
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
			BCnProfitabilityStudySubmissionErrorCode aErrorCode,
			String aMessage) {

		Set<BCcProfitabilityErrorMessage> messageSet = aErrorCodeMap.computeIfAbsent(
				aErrorCode,
				aSolicitationSubmissionErrorCode1 -> new HashSet<>());
		if (StringUtils.isNotEmpty(aMessage)) {
			messageSet.add(new BCcProfitabilityErrorMessage(aMessage));
		}
	}

	private void appendError(
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
			BCnProfitabilityStudySubmissionErrorCode aErrorCode,
			String aMessage,
			BCiResourceKey aResourceKey,
			List<Object> aResourceParamList) {

		Set<BCcProfitabilityErrorMessage> messageSet = aErrorCodeMap.computeIfAbsent(
				aErrorCode,
				aSolicitationSubmissionErrorCode1 -> new HashSet<>());
		if (StringUtils.isNotEmpty(aMessage)) {
			messageSet.add(new BCcProfitabilityErrorMessage(aMessage, aResourceKey, aResourceParamList));
		}
	}

	private BCxServerProfitabilityStudySubmissionException createProfitabilityStudySubmissionException(
			BCiProtocolIdentificationTO aProtocolIdentificationTO,
			BCcDataId aProfitabilityStudyId,
			String aProfitabilityStudyCode,
			BCcMarketMandantEO aMarketMandantEO,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		List<BCiPsaErrorTO<BCnProfitabilityStudySubmissionErrorCode>> errorList = aErrorCodeMap.entrySet().stream()
				.map(e -> {

					BCnProfitabilityStudySubmissionErrorCode errorCode = e.getKey();
					Set<String> messageSet = e.getValue().stream().map(BCcProfitabilityErrorMessage::getDefaultMessage).collect(Collectors.toSet());

					logValidationErrors(aProtocolIdentificationTO, errorCode, messageSet);
					return protocolProfitabilityTOHelper.fillPsaErrorTO(
							new BCcgdPsaErrorTO<>(),
							errorCode,
							messageSet);

				}).collect(Collectors.toList());

		BCnProfitabilityStudySubmissionErrorCode errorCode = aErrorCodeMap.keySet().stream().findFirst().orElse(null);

		if (aMarketMandantEO != null) {
			BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
			BCnMandant mandant = contribProvider.resolveExternalMandant(aMarketMandantEO.getMandant().getMandant());

			scheduleProfitabilityStudyStatusUpdate(
					mandant,
					aProtocolIdentificationTO != null ? aProtocolIdentificationTO.getCustomerId() : null,
					aProtocolIdentificationTO != null ? aProtocolIdentificationTO.getProtocolId() : null,
					aProfitabilityStudyId,
					aProfitabilityStudyCode,
					false, errorCode != null ? errorCode.toString() : null,
					aErrorCodeMap);
		}

		return new BCxServerProfitabilityStudySubmissionException(
				"Profitability study submision failed!",
				BCnWsFaultCategory.SERVER_OR_RECEIVER_ERROR,
				errorList);
	}

	/**
	 * Schedules the async process for calling profitability study status update
	 *
	 * @param aMandant mandant
	 * @param aCustomerCode customer code
	 * @param aProtocolCode protocol code
	 * @param aProfitabilityStudyId profitability study id
	 * @param aProfitabilityStudyCode profitability study code
	 * @param aSuccess success
	 * @param aErrorCode error code
	 * @param aErrorCodeMap map of error codes
	 */

	private void scheduleProfitabilityStudyStatusUpdate(
			BCnMandant aMandant,
			String aCustomerCode,
			String aProtocolCode,
			BCcDataId aProfitabilityStudyId,
			String aProfitabilityStudyCode,
			boolean aSuccess,
			String aErrorCode,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> localizedErrorMessageMap;
		if (aProfitabilityStudyId != null) {
			localizedErrorMessageMap = aErrorCodeMap.entrySet().stream()
					.filter(aProfitabilityStudySubmissionErrorCodeSetEntry ->
							!aProfitabilityStudySubmissionErrorCodeSetEntry.getValue().isEmpty()
									&& aProfitabilityStudySubmissionErrorCodeSetEntry.getValue().stream()
									.anyMatch(aProfitabilityErrorMessage -> aProfitabilityErrorMessage.getResourceKey() != null))
					.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		}
		else {
			localizedErrorMessageMap = new HashMap<>();
		}

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCompletion(int aStatus) {

				boolean success = TransactionSynchronization.STATUS_ROLLED_BACK != aStatus && aSuccess;

				getAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> {

							if (aProfitabilityStudyId != null) {

								/* PSAFSI-1356 The update of messages was moved to the new process. The transaction was already closed.
								 * !!! This can be critical for the UNIT TESTS because this process is not under the UNIT TEST control !!!
								 * It's not any problem now because there is no data to be stored */

								getTransactionalConcurrencyMediator().execute(
										() -> saveProfitabilityStudyErrorMessages(aProfitabilityStudyId, localizedErrorMessageMap),
										BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
										"Update of the profitability study error messages.");
							}

							try {
								Thread.sleep(BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 15);
							}
							catch (InterruptedException ex) {
								getLog().warn("Interrupted", ex);
								Thread.currentThread().interrupt();
							}

							BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
							if (success) {
								contribProvider.notifyProfitabilityStudyValidation(aProfitabilityStudyId);
							}
							else {
								contribProvider.notifyProfitabilityStudyError(
										aMandant,
										aCustomerCode,
										aProtocolCode,
										aProfitabilityStudyCode,
										aErrorCode);
							}

						}
				);
			}
		});
	}

	private void saveProfitabilityStudyErrorMessages(
			BCcDataId aProfitabilityStudyId,
			Map<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> aLocalizedErrorMessageMap) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(
				aProfitabilityStudyId,
				LockMode.PESSIMISTIC_WRITE);

		deleteProfitabilityStudyMessages(profitabilityStudyEO);
		if (aLocalizedErrorMessageMap.isEmpty()) {
			return;
		}

		for (Map.Entry<BCnProfitabilityStudySubmissionErrorCode, Set<BCcProfitabilityErrorMessage>> localizedErrorMessageEntry : aLocalizedErrorMessageMap.entrySet()) {

			List<BCcProfitabilityErrorMessage> localizedErrorMessageList = localizedErrorMessageEntry.getValue().stream()
					.filter(aProfitabilityErrorMessage -> aProfitabilityErrorMessage.getResourceKey() != null)
					.collect(Collectors.toList());

			int messageSortOrder = 1;
			for (BCcProfitabilityErrorMessage profitabilityErrorMessage : localizedErrorMessageList) {

				BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO = new BCcProfitabilityStudyMessageEO();
				profitabilityStudyMessageEO.setProfitabilityStudy(profitabilityStudyEO);
				profitabilityStudyMessageEO.setMessageCode(localizedErrorMessageEntry.getKey().value());
				profitabilityStudyMessageEO.setMessageType(BCnMessageType.ERROR);
				profitabilityStudyMessageEO.setDefaultMessage(profitabilityErrorMessage.getDefaultMessage());
				profitabilityStudyMessageEO.setResourceKey(profitabilityErrorMessage.getResourceKey());
				profitabilityStudyMessageEO.setSortOrder(messageSortOrder++);
				protocolDAO.insertProfitabilityStudyMessage(profitabilityStudyMessageEO);

				List<Object> resourceParamList = profitabilityErrorMessage.getResourceParamList();
				if (!resourceParamList.isEmpty()) {
					int parameterSortOrder = 1;

					for (Object param : resourceParamList) {
						BCcProfitabilityStudyMessageParameterEO profitabilityStudyMessageParameterEO = new BCcProfitabilityStudyMessageParameterEO();
						profitabilityStudyMessageParameterEO.setProfitabilityStudyMessage(profitabilityStudyMessageEO);
						profitabilityStudyMessageParameterEO.setSortOrder(parameterSortOrder++);
						if (param.getClass().isAssignableFrom(Date.class)) {
							profitabilityStudyMessageParameterEO.setDateValue((Date) param);
						}
						else if (param.getClass().isAssignableFrom(Integer.class)) {
							profitabilityStudyMessageParameterEO.setIntegerValue((Integer) param);
						}
						else {
							profitabilityStudyMessageParameterEO.setStringValue(param.toString());
						}
						protocolDAO.insertProfitabilityStudyMessageParameter(profitabilityStudyMessageParameterEO);
					}
				}
			}
		}
	}

	private void deleteProfitabilityStudyMessages(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProfitabilityStudyMessageEO> profitabilityStudyMessageList = new ArrayList<>(aProfitabilityStudyEO.getProfitabilityStudyMessageCollection());
		if (!profitabilityStudyMessageList.isEmpty()) {
			for (BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO : profitabilityStudyMessageList) {
				protocolDAO.deleteProfitabilityStudyMessage(profitabilityStudyMessageEO);
			}
			protocolDAO.flush();
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROFITABILITY_STUDY_PROTOCOL_DATA)
	public BCiQueryProfitabilityStudyProtocolDataResponseTO queryProfitabilityStudyProtocolData(
			BCiQueryProfitabilityStudyProtocolDataRequestTO aQueryProfitabilityStudyProtocolDataRequestTO)
			throws BCxServerProfitabilityStudyProtocolDataQueryException {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolIdentificationTO protocolIdentificationTO = aQueryProfitabilityStudyProtocolDataRequestTO.getProtocolIdentification();

		BCcProtocolEO protocolEO = protocolDAO.findProtocol(null, protocolIdentificationTO.getProtocolId());
		BCcCustomerEO customerEO = customerDAO.findCustomer(null, protocolIdentificationTO.getCustomerId());

		validateProtocolIdentificationTO(protocolIdentificationTO, protocolEO, customerEO);

		BCiQueryProfitabilityStudyProtocolDataResponseTO queryProfitabilityStudyProtocolDataResponseTO
				= protocolProfitabilityTOHelper.fillQueryProfitabilityStudyProtocolDataResponseTO(
				new BCcgdQueryProfitabilityStudyProtocolDataResponseTO(),
				protocolEO,
				customerEO);

		return queryProfitabilityStudyProtocolDataResponseTO;
	}

	private void validateProtocolIdentificationTO(
			BCiProtocolIdentificationTO aProtocolIdentificationTO,
			BCcProtocolEO aProtocolEO,
			BCcCustomerEO aCustomerEO) throws BCxServerProfitabilityStudyProtocolDataQueryException {

		if (aProtocolEO == null) {
			throw createProfitabilityStudyProtocolDataQueryException(
					aProtocolIdentificationTO,
					BCnProfitabilityStudyProtocolDataQueryErrorCode.UNKNOWN_PROTOCOL_CODE,
					"Protocol for the given protocol code [" + aProtocolIdentificationTO.getProtocolId() + "] doesn't exist.");
		}

		if (aCustomerEO == null) {
			throw createProfitabilityStudyProtocolDataQueryException(
					aProtocolIdentificationTO,
					BCnProfitabilityStudyProtocolDataQueryErrorCode.UNKNOWN_CUSTOMER_CODE,
					"Customer for the given customer code [" + aProtocolIdentificationTO.getCustomerId() + "] doesn't exist.");
		}
		else if (!aCustomerEO.getCustomerCode().equals(aProtocolEO.getCustomer().getCustomerCode())) {
			throw createProfitabilityStudyProtocolDataQueryException(
					aProtocolIdentificationTO,
					BCnProfitabilityStudyProtocolDataQueryErrorCode.CUSTOMER_CODE_INCONSISTENT_WITH_PROTOCOL_CODE,
					"The given customer code [" + aProtocolIdentificationTO.getCustomerId()
							+ "] doesn't match the customer code related to the given protocol code [" + aProtocolIdentificationTO.getProtocolId()
							+ "].");
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(
				aCustomerEO.getMarket(),
				aProtocolEO,
				aProtocolIdentificationTO.getPsaBrand());

		if (!BCsObjectUtils.objectsEqual(aProtocolEO.getMarketMandant(), marketMandantEO)) {
			throw createProfitabilityStudyProtocolDataQueryException(
					aProtocolIdentificationTO,
					BCnProfitabilityStudyProtocolDataQueryErrorCode.UNKNOWN_COUNTRY_CODE,
					"The market mandant for the given car brand [" + aProtocolIdentificationTO.getPsaBrand()
							+ "] and customer's market [" + aCustomerEO.getMarket()
							+ "] doesn't match the market mandant for the given protocol code [" + aProtocolIdentificationTO.getProtocolId() + "].");
		}
	}

	private BCxServerProfitabilityStudyProtocolDataQueryException createProfitabilityStudyProtocolDataQueryException(
			BCiProtocolIdentificationTO aProtocolIdentificationTO,
			BCnProfitabilityStudyProtocolDataQueryErrorCode aErrorCode,
			String aMessage) {

		Set<String> messageSet = Set.of(aMessage);
		logValidationErrors(aProtocolIdentificationTO, aErrorCode, messageSet);
		BCigdPsaErrorTO<BCnProfitabilityStudyProtocolDataQueryErrorCode> psaErrorOTO = protocolProfitabilityTOHelper.fillPsaErrorTO(
				new BCcgdPsaErrorTO<>(),
				aErrorCode,
				messageSet);
		return new BCxServerProfitabilityStudyProtocolDataQueryException(aMessage, null, List.of(psaErrorOTO));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROFITABILITY_STUDY_CAR_MODEL_DATA)
	public BCiQueryProfitabilityStudyCarModelDataResponseTO queryProfitabilityStudyCarModelData(
			BCiQueryProfitabilityStudyCarModelDataRequestTO aQueryProfitabilityStudyCarModelDataRequestTO)
			throws BCxServerProfitabilityStudyCarModelDataQueryException {

		BCnPsaBrand brand = aQueryProfitabilityStudyCarModelDataRequestTO.getBrand();
		String iso2CountryCode = aQueryProfitabilityStudyCarModelDataRequestTO.getCountryIso2Code();

		List<BCiLcdv16ItemTO> lcdv16Items = aQueryProfitabilityStudyCarModelDataRequestTO.getLcdv16Items();
		List<String> lcdvCodeList = lcdv16Items.stream().map(BCiLcdv16ItemTO::getLcdv16Code).collect(Collectors.toList());

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(iso2CountryCode, lcdvCodeList, brand);
		if (marketMandantEO == null) {
			throw createProfitabilityStudyCarModelDataQueryException(aQueryProfitabilityStudyCarModelDataRequestTO, "Invalid brand/market");
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		int i = calendar.get(Calendar.HOUR_OF_DAY);

		Date expiredAtStartDate;
		if (i == CAR_MODEL_OPEN_REQUEST_HOUR) {
			expiredAtStartDate = null;
		}
		else {
			expiredAtStartDate = currentDate;
		}

		List<BCiProfitabilityStudyCarModelDataDetailTO> details = lcdv16Items.stream()
				.map(aLcdv16ItemTO -> {
					String lcdv16Code = aLcdv16ItemTO.getLcdv16Code();

					BCnContribLcdvType lcdvType;
					if (StringUtils.isEmpty(lcdv16Code)) {
						lcdvType = null;
					}
					else if (lcdv16Code.length() == 14) {
						lcdvType = BCnContribLcdvType.LCDV_14;
					}
					else if (lcdv16Code.length() == 16) {
						lcdvType = BCnContribLcdvType.LCDV_16;
					}
					else {
						lcdvType = null;
					}

					/* HPTASK simon.kohout 29.07.2021 14:04  */
					@SuppressWarnings("rawtypes") List<BCiPsaErrorTO> errorList = new ArrayList<>();
					List<BCiProfitabilityStudyCarModelProductDataDetailTO> carModelProductDetailList;
					if (lcdvType != null) {
						carModelProductDetailList = resolveCarModelProductDetailList(
								marketMandantEO,
								iso2CountryCode,
								lcdv16Code,
								lcdvType,
								expiredAtStartDate);

						if (carModelProductDetailList.isEmpty()) {
							errorList.add(protocolProfitabilityTOHelper.fillPsaErrorTO(
									new BCcgdPsaErrorTO<>(),
									BCnProfitabilityStudyCarModelDataQueryErrorCode.UNKNOWN_LCDV_CODE,
									Set.of("No data")));
						}
					}
					else {
						carModelProductDetailList = new ArrayList<>();
						errorList.add(protocolProfitabilityTOHelper.fillPsaErrorTO(
								new BCcgdPsaErrorTO<>(),
								BCnProfitabilityStudyCarModelDataQueryErrorCode.INVALID_LCDV_CODE_FORMAT,
								Set.of("Invalid lcdv lenght")));
					}

					BCiProfitabilityStudyCarModelDataDetailTO profitabilityStudyCarModelDataDetailTO =
							protocolProfitabilityTOHelper.fillProfitabilityStudyCarModelDataDetailTO(
									new BCcgdProfitabilityStudyCarModelDataDetailTO(),
									aLcdv16ItemTO,
									carModelProductDetailList,
									errorList);

					return profitabilityStudyCarModelDataDetailTO;
				})
				.collect(Collectors.toList());

		BCigdQueryProfitabilityStudyCarModelDataResponseTO queryProfitabilityStudyCarModelDataResponseTO = protocolProfitabilityTOHelper.fillQueryProfitabilityStudyCarModelDataResponseTO(
				new BCcgdQueryProfitabilityStudyCarModelDataResponseTO(),
				brand,
				iso2CountryCode,
				details);

		return queryProfitabilityStudyCarModelDataResponseTO;
	}

	private BCxServerProfitabilityStudyCarModelDataQueryException createProfitabilityStudyCarModelDataQueryException(
			BCiQueryProfitabilityStudyCarModelDataRequestTO aQueryProfitabilityStudyCarModelDataRequestTO, String aMessage) {

		BCnProfitabilityStudyCarModelDataQueryErrorCode errorCode = BCnProfitabilityStudyCarModelDataQueryErrorCode.INVALID_LCDV_CODE_FORMAT;
		Set<String> messageSet = aMessage != null ? Set.of(aMessage) : Collections.emptySet();

		logProfitabilityStudyCarModelValidationErrors(aQueryProfitabilityStudyCarModelDataRequestTO, errorCode, messageSet);
		BCiPsaErrorTO<BCnProfitabilityStudyCarModelDataQueryErrorCode> psaErrorTO = protocolProfitabilityTOHelper.fillPsaErrorTO(
				new BCcgdPsaErrorTO<>(),
				errorCode,
				messageSet);
		return new BCxServerProfitabilityStudyCarModelDataQueryException(
				"Error",
				BCnWsFaultCategory.SERVER_OR_RECEIVER_ERROR,
				List.of(psaErrorTO));
	}

	private void logProfitabilityStudyCarModelValidationErrors(
			BCiQueryProfitabilityStudyCarModelDataRequestTO aQueryProfitabilityStudyCarModelDataRequestTO,
			BCnProfitabilityStudyCarModelDataQueryErrorCode aErrorCode,
			Set<String> aMessageSet) {

		String ident = "";
		BCnPsaBrand psaBrand = aQueryProfitabilityStudyCarModelDataRequestTO.getBrand();
		if (psaBrand != null) {
			ident += "Brand: [" + psaBrand.getCode() + "]";
		}

		String countryCode = aQueryProfitabilityStudyCarModelDataRequestTO.getCountryIso2Code();
		if (StringUtils.isNotEmpty(countryCode)) {
			ident += "Country: [" + countryCode + "]";
		}

		getLog().warn(
				"Invalid request! [" + ident + "], Error code: [" + aErrorCode + "] Messages:" + StringUtils.join(aMessageSet, ","));
	}

	private List<BCiProfitabilityStudyCarModelProductDataDetailTO> resolveCarModelProductDetailList(
			BCcMarketMandantEO aMarketMandantEO,
			String aCountryIso2Code,
			String aLcdv16Code,
			BCnContribLcdvType aLcdvType,
			Date aProfitabilityStudyExpiredAtStartDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Set<BCcDataId> protocolBaseConditionIdSet;
		Set<BCcDataId> protocolIdSet;

		if (aProfitabilityStudyExpiredAtStartDate != null) {

			protocolBaseConditionIdSet = new HashSet<>();
			protocolIdSet = new HashSet<>();

			resolveProfitabilityStudies(
					aMarketMandantEO.getMarketMandantId(),
					protocolBaseConditionIdSet,
					protocolIdSet,
					aProfitabilityStudyExpiredAtStartDate);

			if (protocolBaseConditionIdSet.isEmpty()) {
				return Collections.emptyList();
			}
		}
		else {
			protocolBaseConditionIdSet = null;
			protocolIdSet = null;
		}

		Map<BCnCarModelAttributeType, String> carModelAttributeMap = carCoreService.resolveCarModelAttributeMap(
				aMarketMandantEO.getMarketMandantId(),
				aLcdv16Code);

		Set<BCnCarModelType> carModelTypeSet = new HashSet<>(Set.of(BCnCarModelType.MANUAL, BCnCarModelType.IMPORT));
		if (protocolBaseConditionIdSet != null) {
			carModelTypeSet.add(BCnCarModelType.CUSTOM);
		}

		List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelList = protocolDAO.getProtocolBaseConditionCarModelList(
				aMarketMandantEO.getMarketMandantId(),
				null,
				protocolBaseConditionIdSet,
				null,
				null,
				protocolIdSet,
				null,
				carModelTypeSet,
				null,
				null,
				null,
				null,
				carModelAttributeMap,
				null,
				false,
				null);

		Map<BCcCarModelEO, List<BCcProtocolBaseConditionCarModelEO>> protocolBaseConditionCarModelMap = protocolBaseConditionCarModelList.stream()
				.collect(Collectors.groupingBy(BCcProtocolBaseConditionCarModelEO::getCarModel));

		AtomicInteger counter = new AtomicInteger(0);

		List<BCiProfitabilityStudyCarModelProductDataDetailTO> productDetailList = protocolBaseConditionCarModelMap.entrySet().stream()
				.map(e -> {
					BCcCarModelEO carModelEO = e.getKey();
					BCcProtocolEO protocolEO;

					List<BCcProtocolBaseConditionCarModelEO> groupedProtocolBaseConditionCarModelList = e.getValue();
					if (groupedProtocolBaseConditionCarModelList.size() == 1) {
						protocolEO = groupedProtocolBaseConditionCarModelList.get(0).getProtocol();
					}
					else {
						protocolEO = null;
					}

					BCiProfitabilityStudyCarModelProductDataDetailTO profitabilityStudyCarModelProductDataDetailTO =
							protocolProfitabilityTOHelper.fillProfitabilityStudyCarModelProductDataDetailTO(
									new BCcgdProfitabilityStudyCarModelProductDataDetailTO(),
									carModelEO,
									protocolEO,
									aLcdvType,
									aCountryIso2Code,
									counter.incrementAndGet());
					return profitabilityStudyCarModelProductDataDetailTO;
				})
				.collect(Collectors.toList());

		return productDetailList;
	}

	private void resolveProfitabilityStudies(
			BCcDataId aMarketMandantId,
			Set<BCcDataId> aProtocolBaseConditionIdSet,
			Set<BCcDataId> aProtocolIdSet,
			Date aProfitabilityStudyExpiredAtStartDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProfitabilityStudyEO> profitabilityStudyList = protocolDAO.getProfitabilityStudyList(
				aMarketMandantId,
				List.of(BCnProfitabilityStudyState.CREATED, BCnProfitabilityStudyState.IN_PROCESS),
				aProfitabilityStudyExpiredAtStartDate,
				null);

		for (BCcProfitabilityStudyEO profitabilityStudyEO : profitabilityStudyList) {

			BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
			BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();

			BCcProtocolBaseConditionEO protocolBaseConditionEO =
					protocolRequestEO != null ? protocolRequestEO.getProtocolBaseCondition() : protocolEO.getProtocolBaseCondition();

			aProtocolIdSet.add(protocolEO.getProtocolId());
			aProtocolBaseConditionIdSet.add(protocolBaseConditionEO.getProtocolBaseConditionId());
		}
	}

	private void logValidationErrors(
			BCiProtocolIdentificationTO aProtocolIdentificationTO,
			BCiPsaErrorCode aPsaErrorCode,
			Set<String> aMessageSet) {

		String ident = "";
		BCnPsaBrand psaBrand = aProtocolIdentificationTO.getPsaBrand();
		if (psaBrand != null) {
			ident += "Brand: [" + psaBrand.getCode() + "]";
		}

		String customerCode = aProtocolIdentificationTO.getCustomerId();
		if (StringUtils.isNotEmpty(customerCode)) {
			ident += "Customer: [" + customerCode + "]";
		}

		String protocolCode = aProtocolIdentificationTO.getProtocolId();
		if (StringUtils.isNotEmpty(protocolCode)) {
			ident += "Protocol: [" + protocolCode + "]";
		}

		getLog().warn(
				"Invalid request! [" + ident + "], Error code: [" + aPsaErrorCode + "] Messages:" + StringUtils.join(aMessageSet, ","));
	}

	private BCcMarketMandantEO resolveMarketMandant(String aCountryIs2Code, String aProtocolCode, BCnPsaBrand aPsaBrand) {

		BCnPsaBrand psaBrand;
		if (BCnPsaBrand.CITROEN.equals(aPsaBrand)) {
			if (aProtocolCode == null) {
				throw new IllegalArgumentException("The protocol code is missing!");
			}

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			BCcProtocolEO protocolEO = protocolDAO.findProtocol(null, aProtocolCode);
			if (protocolEO == null) {
				throw new IllegalArgumentException("The protocol [" + aProtocolCode + "] was not found!");
			}
			if (BCnMandant.DS.equals(protocolEO.getMandant().getMandant())) {
				psaBrand = BCnPsaBrand.DSA;
			}
			else {
				psaBrand = aPsaBrand;
			}
		}
		else {
			psaBrand = aPsaBrand;
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(aCountryIs2Code, psaBrand);
		return marketMandantEO;
	}

	private BCcMarketMandantEO resolveMarketMandant(String aCountryIs2Code, List<String> aLcdvCodeList, BCnPsaBrand aPsaBrand) {

		BCnPsaBrand psaBrand;
		if (BCnPsaBrand.CITROEN.equals(aPsaBrand)) {
			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

			BCcMarketEO marketEO = resolveMarket(aCountryIs2Code);
			if (marketEO == null) {
				return null;
			}

			List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
					marketEO.getMarketId(),
					aLcdvCodeList);
			boolean dsLcdvCodeExists = externalCarModelVersionList.stream()
					.map(BCcExternalCarModelVersionEO::getMandant)
					.map(BCcMandantEO::getMandant)
					.anyMatch(BCnMandant.DS::equals);

			if (dsLcdvCodeExists) {
				psaBrand = BCnPsaBrand.DSA;
			}
			else {
				psaBrand = aPsaBrand;
			}

		}
		else {
			psaBrand = aPsaBrand;
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(aCountryIs2Code, psaBrand);
		return marketMandantEO;
	}

	private BCcMarketMandantEO resolveMarketMandant(BCcMarketEO aMarketEO, BCcProtocolEO aProtocolEO, BCnPsaBrand aPsaBrand) {

		if (aProtocolEO == null) {
			return null;
		}

		BCnPsaBrand psaBrand;
		if (BCnPsaBrand.CITROEN.equals(aPsaBrand)) {
			if (BCnMandant.DS.equals(aProtocolEO.getMandant().getMandant())) {
				psaBrand = BCnPsaBrand.DSA;
			}
			else {
				psaBrand = aPsaBrand;
			}

		}
		else {
			psaBrand = aPsaBrand;
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(aMarketEO, psaBrand);
		return marketMandantEO;
	}

	private static final class BCcProfitabilityErrorMessage {
		private final String defaultMessage;
		private final BCiResourceKey resourceKey;
		private final List<Object> resourceParamList;

		private BCcProfitabilityErrorMessage(String aDefaultMessage) {
			defaultMessage = aDefaultMessage;
			resourceKey = null;
			resourceParamList = null;
		}

		private BCcProfitabilityErrorMessage(
				String aDefaultMessage,
				BCiResourceKey aResourceKey,
				List<Object> aResourceParamList) {
			defaultMessage = aDefaultMessage;
			resourceKey = aResourceKey;
			resourceParamList = aResourceParamList;
		}

		public String getDefaultMessage() {
			return defaultMessage;
		}

		public BCiResourceKey getResourceKey() {
			return resourceKey;
		}

		public List<Object> getResourceParamList() {
			return resourceParamList;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcProfitabilityErrorMessage that = (BCcProfitabilityErrorMessage) aO;
			return Objects.equals(defaultMessage, that.defaultMessage) && Objects.equals(resourceKey, that.resourceKey)
					&& Objects.equals(resourceParamList, that.resourceParamList);
		}

		@Override
		public int hashCode() {
			return Objects.hash(defaultMessage, resourceKey, resourceParamList);
		}
	}

}
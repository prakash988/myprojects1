package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidatorResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolMassCreationStrategy}
 * </p>
 * <p>
 * Description: Abstract protocol mass creation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2024 15:27
 */
public abstract class BCcAbstractProtocolMassCreationStrategy extends BCcAbstractProtocolMassOperationStrategy
		implements BCiProtocolMassCreationStrategy {

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	protected BCiDealerCoreService getDealerCoreService() {
		return dealerCoreService;
	}

	@Override
	public boolean recalculateMassOperationDescriptors(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiProtocolMassCreationContext protocolMassCreationContext = resolveProtocolMassCreationContext(aProtocolCreationDescriptorList);
		validateProtocolCreationDescriptorList(protocolMassCreationContext, aProtocolCreationDescriptorList);

		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				protocolMassCreationContext.getProtocolMassOperationId(),
				LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(protocolMassCreationContext.getMarketMandantId());

		Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> protocolCreationDescriptorMap = new HashMap<>();
		Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> followProtocolCreationDescriptorMap = new HashMap<>();
		Set<BCcCustomerEO> customerSet = new HashSet<>();
		boolean dataChanged = false;

		for (BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO : aProtocolCreationDescriptorList) {

			if (!BCnProtocolOperationType.NEW.equals(protocolCreationDescriptorEO.getOperationType())
					&& !BCnProtocolOperationType.NEW_INVALID.equals(protocolCreationDescriptorEO.getOperationType())) {

				protocolCreationDescriptorMap.put(protocolCreationDescriptorEO.getProtocol(), protocolCreationDescriptorEO);
				continue;
			}

			/* Customer */
			BCcCustomerEO customerEO = recalculateCustomer(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					customerEO,
					protocolCreationDescriptorEO.getCustomer(),
					protocolCreationDescriptorEO::setCustomer,
					dataChanged);
			/* Info fields, no need to update "dataChanged" flag */
			updateValue(
					customerEO == null ? null : customerEO.getChangeDate(),
					protocolCreationDescriptorEO.getCustomerChangeDate(),
					protocolCreationDescriptorEO::setCustomerChangeDate,
					dataChanged);

			/* Protocol type */
			BCcProtocolTypeEO protocolTypeEO = recalculateProtocolType(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					protocolTypeEO,
					protocolCreationDescriptorEO.getProtocolType(),
					protocolCreationDescriptorEO::setProtocolType,
					dataChanged);

			/* Valid since */
			Date validSince = recalculateValidSince(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					validSince,
					protocolCreationDescriptorEO.getValidSince(),
					protocolCreationDescriptorEO::setValidSince,
					dataChanged);
			/* Valid until */
			Date validUntil = recalculateValidUntil(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					validUntil,
					protocolCreationDescriptorEO.getValidUntil(),
					protocolCreationDescriptorEO::setValidUntil,
					dataChanged);

			/* Dealer access type */
			BCnProtocolDealerAccessType protocolDealerAccessType = recalculateProtocolDealerAccessType(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					protocolDealerAccessType,
					protocolCreationDescriptorEO.getProtocolDealerAccessType(),
					protocolCreationDescriptorEO::setProtocolDealerAccessType,
					dataChanged);

			/* Owner */
			BCcKamDistrictEO kamDistrictEO = recalculateKamDistrict(protocolCreationDescriptorEO);
			BCcSalesAreaEO salesAreaEO = recalculateSalesArea(protocolCreationDescriptorEO);
			dataChanged = updateValue(
					kamDistrictEO,
					protocolCreationDescriptorEO.getKamDistrict(),
					protocolCreationDescriptorEO::setKamDistrict,
					dataChanged);
			dataChanged = updateValue(
					salesAreaEO,
					protocolCreationDescriptorEO.getSalesArea(),
					protocolCreationDescriptorEO::setSalesArea,
					dataChanged);

			/* Promo codes */
			dataChanged = updateProtocolCreationDescriptorPromoCodeCollection(protocolCreationDescriptorEO) || dataChanged;

			/* Dealers */
			dataChanged = updateProtocolCreationDescriptorDealerCollection(protocolCreationDescriptorEO) || dataChanged;

			/* Leasers */
			dataChanged = updateProtocolCreationDescriptorLeaserCollection(protocolCreationDescriptorEO) || dataChanged;

			/* Accounting fields */
			boolean isProtocolAccountingFieldsSupported = resolveIsProtocolAccountingFieldsSupported(
					marketMandantEO.getMandant().getMandant());
			if (!isProtocolAccountingFieldsSupported) {
				dataChanged = updateValue(
						null,
						protocolCreationDescriptorEO.getTcoCode(),
						protocolCreationDescriptorEO::setTcoCode,
						dataChanged);
				dataChanged = updateValue(
						null,
						protocolCreationDescriptorEO.getCashCcbCode(),
						protocolCreationDescriptorEO::setCashCcbCode,
						dataChanged);
				dataChanged = updateValue(
						null,
						protocolCreationDescriptorEO.getLeaserCcbCode(),
						protocolCreationDescriptorEO::setLeaserCcbCode,
						dataChanged);
			}

			/* Protocol state - must be recalculated last */
			BCnProtocolState protocolState = recalculateProtocolState(aSessionUser, protocolCreationDescriptorEO);
			dataChanged = updateValue(
					protocolState,
					protocolCreationDescriptorEO.getProtocolState(),
					protocolCreationDescriptorEO::setProtocolState,
					dataChanged);

			Map<BCnProtocolOperationDescriptorMessageCodeType, String> messageMap = validateProtocolCreationDescriptor(
					aSessionUser,
					protocolCreationDescriptorEO,
					customerSet,
					followProtocolCreationDescriptorMap);

			BCnProtocolOperationDataConsistencyState dataConsistencyState = resolveProtocolOperationDataConsistencyState(messageMap);
			BCnProtocolOperationType operationType = BCnProtocolOperationDataConsistencyState.ERROR.equals(dataConsistencyState)
					? BCnProtocolOperationType.NEW_INVALID
					: BCnProtocolOperationType.NEW;

			dataChanged = updateValue(
					dataConsistencyState,
					protocolCreationDescriptorEO.getDataConsistencyState(),
					protocolCreationDescriptorEO::setDataConsistencyState,
					dataChanged);

			dataChanged = updateValue(
					operationType,
					protocolCreationDescriptorEO.getOperationType(),
					protocolCreationDescriptorEO::setOperationType,
					dataChanged);

			boolean messagesUpdated = updateProtocolOperationMessages(
					protocolCreationDescriptorEO,
					null,
					messageMap);

			/* Info fields, no need to update "dataChanged" flag */
			updateValue(
					protocolMassOperationEO.getDefinitionChangeDate(),
					protocolCreationDescriptorEO.getProtocolMassOperationDefinitionChangeDate(),
					protocolCreationDescriptorEO::setProtocolMassOperationDefinitionChangeDate,
					dataChanged);

			dataChanged = messagesUpdated || dataChanged;
		}

		dataChanged = updateFollowProtocolCreationDescriptors(
				aModificationContext,
				protocolMassOperationEO,
				followProtocolCreationDescriptorMap,
				protocolCreationDescriptorMap) || dataChanged;

		return dataChanged;

	}

	private boolean updateFollowProtocolCreationDescriptors(
			BCcDataModificationContext aModificationContext,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> aFollowProtocolCreationDescriptorMap,
			Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean dataChanged = false;
		for (Map.Entry<BCcProtocolEO, BCcProtocolCreationDescriptorEO> entry : aFollowProtocolCreationDescriptorMap.entrySet()) {

			BCcProtocolEO protocolEO = entry.getKey();
			BCcProtocolCreationDescriptorEO followUpProtocolCreationDescriptorEO = entry.getValue();

			BCnProtocolState protocolState = protocolEO.getProtocolState();
			BCnProtocolOperationType operationType = protocolState.isReleased()
					? BCnProtocolOperationType.TERMINATED
					: BCnProtocolOperationType.REFUSED;

			Date validUntil;
			if (BCnProtocolOperationType.TERMINATED.equals(operationType)) {
				validUntil = normalizeValidUntil(followUpProtocolCreationDescriptorEO.getValidSince(), -1);
			}
			else {
				validUntil = protocolEO.getValidUntil();
			}

			BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = aProtocolCreationDescriptorMap.remove(protocolEO);
			if (protocolCreationDescriptorEO == null) {

				dataChanged = true;
				protocolCreationDescriptorEO = new BCcProtocolCreationDescriptorEO();

				BCcCustomerEO customerEO = protocolEO.getCustomer();

				protocolCreationDescriptorEO.setProtocolMassOperation(aProtocolMassOperationEO);
				protocolCreationDescriptorEO.setAddedBy(aModificationContext.getModificationUser());
				protocolCreationDescriptorEO.setAddedAt(aModificationContext.getModificationDate());
				protocolCreationDescriptorEO.setExecutionState(BCnProtocolOperationExecutionState.NONE);
				protocolCreationDescriptorEO.setExecutionResult(null);
				protocolCreationDescriptorEO.setOperationType(operationType);
				protocolCreationDescriptorEO.setCustomer(customerEO);
				protocolCreationDescriptorEO.setProtocol(protocolEO);
				protocolCreationDescriptorEO.setProtocolType(protocolEO.getProtocolBaseCondition().getProtocolType());
				protocolCreationDescriptorEO.setValidUntil(validUntil);
				protocolCreationDescriptorEO.setFollowUpProtocolCreationDescriptor(followUpProtocolCreationDescriptorEO);
				protocolCreationDescriptorEO.setDataConsistencyState(BCnProtocolOperationDataConsistencyState.OK);
				protocolCreationDescriptorEO.setCustomerChangeDate(customerEO.getChangeDate());
				protocolCreationDescriptorEO.setProtocolMassOperationDefinitionChangeDate(aProtocolMassOperationEO.getDefinitionChangeDate());

				protocolDAO.insertProtocolCreationDescriptor(protocolCreationDescriptorEO);
			}
			else {
				dataChanged = updateValue(
						followUpProtocolCreationDescriptorEO,
						protocolCreationDescriptorEO.getFollowUpProtocolCreationDescriptor(),
						protocolCreationDescriptorEO::setFollowUpProtocolCreationDescriptor,
						dataChanged);
				dataChanged = updateValue(
						validUntil,
						protocolCreationDescriptorEO.getValidUntil(),
						protocolCreationDescriptorEO::setValidUntil,
						dataChanged);
				dataChanged = updateValue(
						operationType,
						protocolCreationDescriptorEO.getOperationType(),
						protocolCreationDescriptorEO::setOperationType,
						dataChanged);
			}
		}

		if (!aProtocolCreationDescriptorMap.isEmpty()) {
			aProtocolCreationDescriptorMap.values().forEach(protocolDAO::deleteProtocolCreationDescriptor);
			dataChanged = true;
		}

		return dataChanged;
	}

	private void validateFieldMaxLength(String aValue, int aMaxLength, String aFieldName, List<String> aInvalidFieldList) {
		if (StringUtils.isEmpty(aValue)) {
			return;
		}
		if (aValue.length() > aMaxLength) {
			aInvalidFieldList.add(aFieldName);
		}
	}

	private boolean resolveIsProtocolAccountingFieldsSupported(BCnMandant aMandant) {
		BCnMandantType mandantType = aMandant.getMandantType();
		return BCnMandantType.FCA.equals(mandantType);
	}

	protected abstract void validateProtocolCreationDescriptorList(
			BCiProtocolMassCreationContext aProtocolMassCreationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList);

	private Map<BCnProtocolOperationDescriptorMessageCodeType, String> validateProtocolCreationDescriptor(
			BCiSessionUser aSessionUser,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			Set<BCcCustomerEO> aCustomerSet,
			Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> aFollowProtocolCreationDescriptorMap) {

		BCnProtocolMassOperationType expectedProtocolMassOperationType = getProtocolMassOperationType();
		BCnProtocolMassOperationType actualProtocolMassOperationType =
				aProtocolCreationDescriptorEO.getProtocolMassOperation().getOperationType();

		if (expectedProtocolMassOperationType != actualProtocolMassOperationType) {
			throw new IllegalArgumentException(
					"Invalid protocol creation descriptor [" + aProtocolCreationDescriptorEO.getProtocolCreationDescriptorId()
							+ "]. Expected operation type is [" + expectedProtocolMassOperationType + "] but it is ["
							+ actualProtocolMassOperationType + "]");
		}

		BCiProtocolMassCreationContext protocolMassCreationContext = resolveProtocolMassCreationContext(aProtocolCreationDescriptorEO);

		Map<BCnProtocolOperationDescriptorMessageCodeType, String> messageMap = new HashMap<>();
		appendProtocolCreationDescriptorValidationMessages(
				aSessionUser,
				protocolMassCreationContext,
				aProtocolCreationDescriptorEO,
				aCustomerSet,
				messageMap);

		BCnProtocolOperationDataConsistencyState dataConsistencyState = resolveProtocolOperationDataConsistencyState(messageMap);
		if (!BCnProtocolOperationDataConsistencyState.ERROR.equals(dataConsistencyState)) {
			appendProtocolCreationDescriptorOverlappingValidationMessages(
					protocolMassCreationContext,
					aProtocolCreationDescriptorEO,
					aCustomerSet,
					aFollowProtocolCreationDescriptorMap,
					messageMap);
		}

		return messageMap;
	}

	protected void appendProtocolCreationDescriptorOverlappingValidationMessages(
			BCiProtocolMassCreationContext aProtocolMassCreationContext,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			Set<BCcCustomerEO> aCustomerSet,
			Map<BCcProtocolEO, BCcProtocolCreationDescriptorEO> aFollowProtocolCreationDescriptorMap,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aProtocolMassCreationContext.getMarketMandantId());

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();
		Date validSince = aProtocolCreationDescriptorEO.getValidSince();
		Date validUntil = aProtocolCreationDescriptorEO.getValidUntil();

		List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(aProtocolCreationDescriptorEO);

		if (customerEO == null || promoCodeList.isEmpty() || validSince == null) {
			return;
		}

		if (aCustomerSet.add(customerEO)) {
			List<BCcDataId> promoCodeIdList = promoCodeList.stream().map(BCcPromoCodeEO::getPromoCodeId).collect(Collectors.toList());

			List<BCcProtocolEO> protocolList = protocolTOResolver.resolveOverlappedProtocolList(
					customerEO,
					marketMandantEO,
					null,
					validSince,
					validUntil,
					promoCodeIdList);

			if (!protocolList.isEmpty()) {
				boolean isProtocolOverlappingSupported = resolveIsProtocolOverlappingSupported();
				if (isProtocolOverlappingSupported) {
					protocolList.forEach(aProtocolEO -> aFollowProtocolCreationDescriptorMap.put(aProtocolEO, aProtocolCreationDescriptorEO));
					aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.OVERLAPPING_PROTOCOLS, null);
				}
				else {
					/* No followup generation */
					aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.UNSUPPORTED_PROTOCOL_OVERLAPPING, null);
				}
			}
			else if (protocolTypeEO != null) {
				List<BCcProtocolEO> protocolsWithSameProtocolTypeList = protocolDAO.getProtocolList(
						null,
						null,
						null,
						customerEO.getCustomerId(),
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCcDateRange.of(null, validUntil),
						BCcDateRange.of(validSince, null),
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						List.of(protocolTypeEO.getProtocolTypeId()),
						null,
						null,
						null,
						null,
						BCnProtocolState.getValidStates());
				if (!protocolsWithSameProtocolTypeList.isEmpty()) {
					aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.OVERLAPPING_PROTOCOL_TYPES, null);
				}
			}
		}
		else {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.DUPLICATED_CUSTOMER, null);
		}
	}

	protected void appendProtocolCreationDescriptorValidationMessages(
			BCiSessionUser aSessionUser,
			BCiProtocolMassCreationContext aProtocolMassCreationContext,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			Set<BCcCustomerEO> aCustomerSet,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		if (customerEO == null) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.CUSTOMER_NOT_FOUND, null);
		}

		Date validSince = aProtocolCreationDescriptorEO.getValidSince();
		Date validUntil = aProtocolCreationDescriptorEO.getValidUntil();

		if (customerEO != null && validSince != null && validUntil != null) {
			try {
				protocolTOResolver.validateProtocolCustomer(customerEO, null, validSince, validUntil);
			}
			catch (Throwable aException) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.CUSTOMER_IS_SUBSIDIARY, null);
			}
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(aProtocolMassCreationContext);
		if (protocolBaseConditionEO == null) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.NO_PROTOCOL_BASE_CONDITION, null);
		}

		if (protocolBaseConditionEO != null && validSince != null && validUntil != null) {

			BCcDateRange protocolBaseConditionValidityRange = BCcDateRange.of(
					protocolBaseConditionEO.getValidSince(),
					protocolBaseConditionEO.getValidUntil());

			Date minimalValidSince = resolveMinimalValidSince(aProtocolMassCreationContext);

			if (!BCsCommonUtils.resolveIsInDateRange(protocolBaseConditionValidityRange, validSince)) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_START_DATE_OUTSIDE_BASE_CONDITION, null);
			}

			if (!validSince.before(validUntil)) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_PROTOCOL_PERIOD, null);
			}
			if (minimalValidSince != null && minimalValidSince.after(validSince)) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.OUTDATED_PROTOCOL_START_DATE, null);
			}
		}

		BCnProtocolState protocolState = aProtocolCreationDescriptorEO.getProtocolState();
		if (protocolState != null && protocolState.isReleased()) {
			if (customerEO != null) {
				BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus customerMandatoryFieldsStatus =
						customerSecurityResolver.resolveCustomerMandatoryFieldsStatus(
								aSessionUser,
								customerEO.getCustomerId(),
								true);
				if (!customerMandatoryFieldsStatus.isValid()) {
					List<String> protocolCreationProblemList = new ArrayList<>();
					protocolTOResolver.appendProtocolCreationProblems(customerMandatoryFieldsStatus, protocolCreationProblemList);
					aMessageMap.put(
							BCnProtocolOperationDescriptorMessageCodeType.CUSTOMER_MISSING_FIELDS,
							String.join("<br>", protocolCreationProblemList));
				}
			}
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();
		if (protocolTypeEO != null) {
			BCnCustomerCareType customerCareType = BCnCustomerCareType.resolveCustomerCareType(protocolTypeEO.getProtocolLevel());
			BCcKamDistrictEO kamDistrictEO = aProtocolCreationDescriptorEO.getKamDistrict();
			BCcSalesAreaEO salesAreaEO = aProtocolCreationDescriptorEO.getSalesArea();
			if (kamDistrictEO == null && salesAreaEO == null) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.NO_OWNER_AREA, null);
			}
			else {
				BCnProtocolLevel protocolLevel = customerCareType.getProtocolLevel();
				if (!BCsObjectUtils.objectsEqual(protocolLevel, protocolTypeEO.getProtocolLevel())) {
					aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_CARE_TYPE, null);
				}
				else {
					BCcUserEO responsibleUserEO;
					if (kamDistrictEO != null) {
						responsibleUserEO = kamDistrictEO.getResponsibleUser();
					}
					else {
						responsibleUserEO = salesAreaEO.getResponsibleUser();
					}
					if (responsibleUserEO == null) {
						aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.MISSING_RESPONSIBLE_USER, null);
					}

					if (validSince != null && customerEO != null) {
						Set<BCnDataOriginType> compatibleOriginTypeSet = BCsFacadeValidationUtils.getCompatibleOriginTypeSet(
								BCnDataOriginType.APPLICATION,
								true,
								false);
						List<BCcProtocolTypeEO> protocolTypeList = protocolTOResolver.resolveAvailableProtocolTypeList(
								customerEO,
								protocolTypeEO.getMarketMandant(),
								compatibleOriginTypeSet,
								null,
								validSince);
						if (!protocolTypeList.contains(protocolTypeEO)) {
							aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INCOMPATIBLE_PROTOCOL_TYPE, null);
						}
					}
				}
			}
		}

		List<String> invalidPromoCodeValueList = new ArrayList<>();
		List<BCcDataId> validPromoCodeIdList = new ArrayList<>();

		Set<BCcPromoCodeEO> supporetedPromoCodeSet = protocolBaseConditionEO == null
				? Collections.emptySet()
				: protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
						.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
						.collect(Collectors.toSet());
		for (BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO : aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection()) {
			BCcPromoCodeEO promoCodeEO = protocolCreationDescriptorPromoCodeEO.getPromoCode();
			if (promoCodeEO != null) {
				if (supporetedPromoCodeSet.contains(promoCodeEO)) {
					validPromoCodeIdList.add(promoCodeEO.getPromoCodeId());
				}
				else {
					invalidPromoCodeValueList.add(promoCodeEO.getPromoCode());
				}
			}
			else {
				invalidPromoCodeValueList.add(protocolCreationDescriptorPromoCodeEO.getPromoCodeValue());
			}
		}

		if (validPromoCodeIdList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.NO_VALID_PROMO_CODE, null);
		}
		if (!invalidPromoCodeValueList.isEmpty()) {
			aMessageMap.put(
					BCnProtocolOperationDescriptorMessageCodeType.INVALID_PROMO_CODES,
					String.join("<br>", invalidPromoCodeValueList));
		}

		BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolCreationDescriptorEO.getProtocolDealerAccessType();
		if (protocolDealerAccessType != null) {
			List<BCnProtocolDealerAccessType> availableProtocolDealerAccessTypeList = protocolTOResolver.resolveAvailableProtocolDealerAccessTypeList(
					protocolBaseConditionEO,
					null);
			if (!availableProtocolDealerAccessTypeList.contains(protocolDealerAccessType)) {
				aMessageMap.put(
						BCnProtocolOperationDescriptorMessageCodeType.INVALID_DEALERS_ACCESS_TYPE,
						BCsLocalizator.getText(protocolDealerAccessType.getLocalizationKey()));
			}
		}

		List<String> invalidDealerNumberList = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorDealerCollection().stream()
				.filter(e -> e.getDealer() == null)
				.map(BCcProtocolCreationDescriptorDealerEO::getDealerNumber)
				.collect(Collectors.toList());

		if (invalidDealerNumberList.size() == aProtocolCreationDescriptorEO.getProtocolCreationDescriptorDealerCollection().size()
				&& BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.NO_DEALERS_DEFINED, null);
		}
		if (!invalidDealerNumberList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_DEALERS, String.join("<br>", invalidDealerNumberList));
		}

		List<String> invalidLeaserCustomerNationalIdentList =
				aProtocolCreationDescriptorEO.getProtocolCreationDescriptorLeaserCollection().stream()
						.filter(e -> e.getCustomer() == null)
						.map(BCcProtocolCreationDescriptorLeaserEO::getCustomerNationalIdent)
						.collect(Collectors.toList());

		if (!invalidLeaserCustomerNationalIdentList.isEmpty()) {
			aMessageMap.put(
					BCnProtocolOperationDescriptorMessageCodeType.INVALID_LEASERS,
					String.join("<br>", invalidLeaserCustomerNationalIdentList));
		}

		if (protocolBaseConditionEO != null) {

			BCnProtocolBaseConditionCcbUsageType ccbUsageType = protocolBaseConditionEO.getCcbUsageType();
			boolean isProtocolAccountingFieldsSupported = resolveIsProtocolAccountingFieldsSupported(
					protocolBaseConditionEO.getMarketMandant().getMandant().getMandant());

			if (isProtocolAccountingFieldsSupported) {

				List<String> invalidFieldList = new ArrayList<>();
				validateFieldMaxLength(
						aProtocolCreationDescriptorEO.getTcoCode(),
						BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_LENGTH,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_TCOCODE),
						invalidFieldList);
				validateFieldMaxLength(
						aProtocolCreationDescriptorEO.getCashCcbCode(),
						BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_LENGTH,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_CASHCCBCODE),
						invalidFieldList);
				validateFieldMaxLength(
						aProtocolCreationDescriptorEO.getLeaserCcbCode(),
						BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_LENGTH,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_LEASERCCB),
						invalidFieldList);

				if (!invalidFieldList.isEmpty()) {
					aMessageMap.put(
							BCnProtocolOperationDescriptorMessageCodeType.INVALID_FINANCING_FIELDS_LENGTH,
							String.join("<br>", invalidFieldList));
				}

				if (BCnProtocolBaseConditionCcbUsageType.SEPARATED.equals(ccbUsageType)) {
					if (StringUtils.isEmpty(aProtocolCreationDescriptorEO.getLeaserCcbCode())) {
						aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.LEASER_CCB_EXPECTED, null);
					}
					else if (BCsObjectUtils.objectsEqual(
							aProtocolCreationDescriptorEO.getCashCcbCode(),
							aProtocolCreationDescriptorEO.getLeaserCcbCode())) {
						aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.CCB_CODES_SHOULD_NOT_EQUALS, null);
					}
				}
				else if (BCnProtocolBaseConditionCcbUsageType.SHARED.equals(ccbUsageType)) {
					if (!BCsObjectUtils.objectsEqual(
							aProtocolCreationDescriptorEO.getCashCcbCode(),
							aProtocolCreationDescriptorEO.getLeaserCcbCode(),
							true)) {
						aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.CCB_CODES_SHOULD_EQUALS, null);
					}
				}

				if (StringUtils.isNotEmpty(aProtocolCreationDescriptorEO.getTcoCode())) {
					List<String> availableTcoCodes = protocolTOResolver.resolveAvailableTcoCodeList(protocolBaseConditionEO);
					if (!availableTcoCodes.contains(aProtocolCreationDescriptorEO.getTcoCode())) {
						aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.UNSUPPORTED_TCO_CODE, null);
					}
				}
			}
		}

	}

	protected abstract BCcProtocolTypeEO recalculateProtocolType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract Date resolveMinimalValidSince(BCiProtocolMassCreationContext aProtocolMassCreationContext);

	protected abstract BCcCustomerEO recalculateCustomer(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract Date recalculateValidSince(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract Date recalculateValidUntil(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract BCnProtocolState recalculateProtocolState(
			BCiSessionUser aSessionUser,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract BCcKamDistrictEO recalculateKamDistrict(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract BCcSalesAreaEO recalculateSalesArea(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract boolean updateProtocolCreationDescriptorPromoCodeCollection(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract boolean updateProtocolCreationDescriptorDealerCollection(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract BCnProtocolDealerAccessType recalculateProtocolDealerAccessType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract boolean updateProtocolCreationDescriptorLeaserCollection(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	protected abstract boolean resolveIsProtocolOverlappingSupported();

	@Override
	public void executeProtocolCreation(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();

		BCiProtocolMassCreationContext protocolMassCreationContext = resolveProtocolMassCreationContext(aProtocolCreationDescriptorList);

		List<BCcDataId> protocolCreationDescriptorIdList = new ArrayList<>();

		for (BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO : aProtocolCreationDescriptorList) {
			if (!BCnProtocolOperationExecutionState.IN_PROCESS.equals(protocolCreationDescriptorEO.getExecutionState())) {
				continue;
			}

			BCnProtocolOperationType operationType = protocolCreationDescriptorEO.getOperationType();
			if (BCnProtocolOperationType.NEW.equals(operationType)) {
				protocolCreationDescriptorIdList.add(protocolCreationDescriptorEO.getProtocolCreationDescriptorId());
			}
			else if (BCnProtocolOperationType.TERMINATED.equals(operationType) || BCnProtocolOperationType.REFUSED.equals(operationType)) {
				BCcProtocolEO protocolEO = protocolCreationDescriptorEO.getProtocol();
				if (protocolEO.getProtocolState().isReleased()) {
					protocolTOResolver.terminateProtocol(aSessionUser, protocolEO, protocolCreationDescriptorEO.getValidUntil());
				}
				else {
					protocolTOResolver.rejectProtocol(aSessionUser, aModificationContext, protocolEO);
				}
			}
		}
		protocolDAO.flush();

		for (BCcDataId protocolCreationDescriptorId : protocolCreationDescriptorIdList) {
			BCcProtocolCreationDescriptorEO protocolCreationDescriptorEO = protocolDAO.getProtocolCreationDescriptor(
					protocolCreationDescriptorId,
					LockMode.NONE);
			BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(protocolMassCreationContext);
			createProtocol(aSessionUser, protocolBaseConditionEO, protocolCreationDescriptorEO);

			protocolDAO.flush();
			protocolDAO.clear();
		}
	}

	private BCiProtocolMassCreationContext resolveProtocolMassCreationContext(List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {
		List<BCiProtocolMassCreationContext> protocolMassCreationContextList = aProtocolCreationDescriptorList.stream()
				.map(this::resolveProtocolMassCreationContext)
				.distinct()
				.collect(Collectors.toList());

		if (protocolMassCreationContextList.size() != 1) {
			throw new IllegalStateException();
		}

		return protocolMassCreationContextList.get(0);
	}

	protected List<BCcPromoCodeEO> resolveEffectivePromoCodeList(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		List<BCcPromoCodeEO> promoCodeList = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection().stream()
				.map(BCcProtocolCreationDescriptorPromoCodeEO::getPromoCode)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
		return promoCodeList;
	}

	private void createProtocol(
			BCiSessionUser aSessionUser,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnProtocolOperationDataConsistencyState dataConsistencyState = aProtocolCreationDescriptorEO.getDataConsistencyState();
		if (BCnProtocolOperationDataConsistencyState.ERROR.equals(dataConsistencyState)) {
			return;
		}

		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();
		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();
		BCiCustomerCoreService customerCoreService = getCustomerCoreService();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();

		BCcProtocolEO protocolEO = new BCcProtocolEO();
		protocolEO.setOriginType(BCnDataOriginType.APPLICATION);
		protocolEO.setConfidential(false);
		protocolEO.setCustomer(customerEO);
		protocolEO.setCurrentProfitabilityStudy(null);
		protocolEO.setKamDistrict(aProtocolCreationDescriptorEO.getKamDistrict());
		protocolEO.setSalesArea(aProtocolCreationDescriptorEO.getSalesArea());
		protocolEO.setValidSince(aProtocolCreationDescriptorEO.getValidSince());
		protocolEO.setValidUntil(aProtocolCreationDescriptorEO.getValidUntil());
		protocolEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolEO.setProtocolState(BCnProtocolState.IN_PROCESS);
		protocolEO.setResponsibleUserGroup(BCnProtocolResponsibleUserGroup.OWNER);
		protocolEO.setProtocolFinancingType(BCnProtocolFinancingType.CASH_PROTOCOL);
		protocolEO.setTcoCode(aProtocolCreationDescriptorEO.getTcoCode());
		protocolEO.setCashCcbCode(aProtocolCreationDescriptorEO.getCashCcbCode());
		protocolEO.setLeaserCcbCode(aProtocolCreationDescriptorEO.getLeaserCcbCode());

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aProtocolCreationDescriptorEO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		String protocolCode = getBusinessCodeGeneratorProvider().generateProtocolCode(
				aProtocolBaseConditionEO.getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		protocolEO.setProtocolCode(protocolCode);
		protocolEO.setProtocolDealerAccessType(aProtocolCreationDescriptorEO.getProtocolDealerAccessType());
		protocolEO.setLeaserMandatory(false);

		protocolEO.setCreatedBy(modificationContext.getModificationUser());
		protocolEO.setCreatedAt(modificationContext.getModificationDate());
		protocolEO.setChangedBy(modificationContext.getModificationUser());
		protocolEO.setChangedAt(modificationContext.getModificationDate());
		protocolEO.setProtocolStateChangedBy(modificationContext.getModificationUser());
		protocolEO.setProtocolStateChangedAt(modificationContext.getModificationDate());

		protocolEO = protocolDAO.insertProtocol(protocolEO);

		aProtocolCreationDescriptorEO.setProtocol(protocolEO);

		List<BCcDataId> promoCodeIdList = new ArrayList<>();
		List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(aProtocolCreationDescriptorEO);
		for (BCcPromoCodeEO promoCodeEO : promoCodeList) {
			BCcProtocolPromoCodeEO protocolPromoCodeEO = new BCcProtocolPromoCodeEO();
			protocolPromoCodeEO.setProtocol(protocolEO);
			protocolPromoCodeEO.setPromoCode(promoCodeEO);
			protocolDAO.insertProtocolPromoCode(protocolPromoCodeEO);

			promoCodeIdList.add(promoCodeEO.getPromoCodeId());
		}

		protocolCoreService.generateProtocolHistory(protocolEO.getProtocolId());

		protocolTOResolver.validateProtocolDatesAndPromoCodes(
				customerEO,
				aProtocolBaseConditionEO.getMarketMandant(),
				aProtocolBaseConditionEO,
				protocolEO,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil(),
				promoCodeIdList,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				null,
				true,
				false);

		protocolCoreService.generateProtocolLeasers(modificationContext, protocolEO.getProtocolId());

		Collection<BCcProtocolCreationDescriptorLeaserEO> protocolCreationDescriptorLeaserCollection = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorLeaserCollection();
		if (!protocolCreationDescriptorLeaserCollection.isEmpty()) {

			Set<BCcDataId> customerLeaserIdSet = protocolEO.getProtocolLeaserCollection().stream()
					.map(BCcProtocolLeaserEO::getCustomerLeaser)
					.map(BCcCustomerLeaserEO::getCustomerLeaserId)
					.collect(Collectors.toSet());

			for (BCcProtocolCreationDescriptorLeaserEO protocolCreationDescriptorLeaserEO : protocolCreationDescriptorLeaserCollection) {
				BCcCustomerEO leaserCustomerEO = protocolCreationDescriptorLeaserEO.getCustomer();
				if (leaserCustomerEO == null) {
					continue;
				}

				BCcDataId customerLeaserId = customerCoreService.findOrCreateCustomerLeaser(
						customerEO.getCustomerId(),
						leaserCustomerEO.getCustomerId(),
						aProtocolBaseConditionEO.getMarketMandantId(),
						protocolEO.getValidSince(),
						protocolEO.getValidUntil());

				if (customerLeaserIdSet.contains(customerLeaserId)) {
					continue;
				}

				BCcCustomerLeaserEO customerLeaserEO = customerDAO.getCustomerLeaser(customerLeaserId, LockMode.NONE);
				BCcProtocolLeaserEO protocolLeaserEO = new BCcProtocolLeaserEO();
				protocolLeaserEO.setProtocol(protocolEO);
				protocolLeaserEO.setCustomerLeaser(customerLeaserEO);
				protocolLeaserEO.setValidSince(null);
				protocolLeaserEO.setValidUntil(null);
				protocolLeaserEO.setDeleted(false);

				protocolDAO.insertProtocolLeaser(protocolLeaserEO);
				protocolCoreService.generateProtocolLeaserHistory(modificationContext, protocolLeaserEO.getProtocolLeaserId());
			}
		}

		for (BCcProtocolCreationDescriptorDealerEO protocolCreationDescriptorDealerEO : aProtocolCreationDescriptorEO.getProtocolCreationDescriptorDealerCollection()) {
			BCcDealerEO dealerEO = protocolCreationDescriptorDealerEO.getDealer();
			if (dealerEO == null) {
				continue;
			}

			BCcProtocolDealerAccessEO protocolDealerAccessEO = new BCcProtocolDealerAccessEO();
			protocolDealerAccessEO.setProtocol(protocolEO);
			protocolDealerAccessEO.setDealer(dealerEO);
			protocolDealerAccessEO.setValidSince(null);
			protocolDealerAccessEO.setValidUntil(null);
			protocolDealerAccessEO.setParticularDealer(true);
			protocolDealerAccessEO.setDeleted(false);

			protocolDealerAccessEO = protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);
			protocolCoreService.generateProtocolDealerAccessHistory(modificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());

		}

		protocolCoreService.generateProtocolCarModels(modificationContext, protocolEO.getProtocolId());

		boolean additionalDataChanged = false;
		if (aProtocolCreationDescriptorEO.getProtocolState().isReleased()) {
			protocolTOResolver.validateProtocolReleasedState(aSessionUser, protocolEO, aProtocolBaseConditionEO, true, false);

			BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidatorResult = protocolCoreService.validateProtocolBusinessRules(
					aSessionUser,
					protocolEO.getProtocolId(),
					Collections.emptyList());
			if (!protocolBusinessRuleValidatorResult.isValid()) {
				List<String> messageList = protocolBusinessRuleValidatorResult.getInvalidBusinessRuleList().stream().filter(
								BCiProtocolBusinessRuleValidationResult::isSkippable).map(BCiProtocolBusinessRuleValidationResult::getMessage)
						.collect(Collectors.toList());
				if (!messageList.isEmpty()) {
					throw localizableException(
							BCsLocalizator.getText(
									BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_MSG_BUSINESSRULEVALIDATION_PRO,
									protocolEO.getCustomer().getCustomerLegalName(),
									messageList),
							BCnMessageType.ERROR);
				}
			}
			additionalDataChanged = true;
			protocolEO.setProtocolState(BCnProtocolState.RELEASED);
		}

		BCnProtocolFinancingType protocolFinancingType = protocolCoreService.resolveProtocolFinancingType(protocolEO.getProtocolId());
		additionalDataChanged = updateValue(
				protocolFinancingType,
				protocolEO.getProtocolFinancingType(),
				protocolEO::setProtocolFinancingType,
				additionalDataChanged);
		if (additionalDataChanged) {
			protocolCoreService.generateProtocolHistory(protocolEO.getProtocolId());
		}

		protocolCoreService.updateCustomerProtocols(modificationContext, customerEO.getCustomerId(), false);
		customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);

		getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getProtocolId());

	}

	protected abstract BCcProtocolBaseConditionEO resolveProtocolBaseCondition(BCiProtocolMassCreationContext aProtocolMassCreationContext);

	protected abstract static class BCcAbstractProtocolMassCreationContext implements BCiProtocolMassCreationContext {

		private final BCcDataId protocolMassOperationId;
		private final BCcDataId marketMandantId;
		private final BCcDataId customerId;
		private final String customerNationalIdent;
		private final BCcDataId protocolTypeId;

		protected BCcAbstractProtocolMassCreationContext(
				BCcDataId aProtocolMassOperationId,
				BCcDataId aMarketMandantId,
				BCcDataId aCustomerId,
				String aCustomerNationalIdent,
				BCcDataId aProtocolTypeId) {
			protocolMassOperationId = aProtocolMassOperationId;
			marketMandantId = aMarketMandantId;
			customerId = aCustomerId;
			customerNationalIdent = aCustomerNationalIdent;
			protocolTypeId = aProtocolTypeId;
		}

		@Override
		public BCcDataId getCustomerId() {
			return customerId;
		}

		@Override
		public String getCustomerNationalIdent() {
			return customerNationalIdent;
		}

		@Override
		public BCcDataId getProtocolTypeId() {
			return protocolTypeId;
		}

		@Override
		public BCcDataId getProtocolMassOperationId() {
			return protocolMassOperationId;
		}

		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		@Override
		public boolean isValid() {
			return customerId != null && protocolTypeId != null;
		}

	}

}

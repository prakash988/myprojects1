package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.function.TriFunction;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidatorResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.opportunity.BCiOpportunityTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestStateResolver}
 * </p>
 * <p>
 * Description: Protocol request state resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2023 10:59
 */
@Component
public class BCcProtocolRequestStateResolver extends BCcCommonTOResolver {

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiOpportunityTOResolver opportunityTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCcProtocolRequestTOHelper protocolRequestTOHelper;

	private static final String VALIDATION_CODE_SEPARATOR = "|";

	/**
	 * @param <T> result type
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolRequestState protocol request state
	 * @param aOpportunityId opportunity id
	 * @param aResultResolver result resolver
	 * @param aValidateSkippableRules business validation enabled
	 * @param aSkippedValidationList skipped validations
	 * @return result
	 */
	public <T> T modifyProtocolRequestState(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestState aProtocolRequestState,
			BCcDataId aOpportunityId,
			TriFunction<Boolean, BCiMessageOTO, List<BCiSkippableMessageOTO>, T> aResultResolver,
			boolean aValidateSkippableRules,
			List<String> aSkippedValidationList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.PESSIMISTIC_WRITE);

		validateProtocolRequestState(protocolRequestEO, aProtocolRequestState);

		boolean protocolRequestStateChanged = updateValue(
				aProtocolRequestState,
				protocolRequestEO.getProtocolRequestState(),
				protocolRequestEO::setProtocolRequestState,
				false);
		if (protocolRequestStateChanged) {
			protocolRequestEO.setProtocolRequestStateChangedBy(aModificationContext.getModificationUser());
			protocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());

			protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, protocolRequestEO.getProtocolRequestId());
		}

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		if (BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)) {

			if (aValidateSkippableRules) {
				List<BCiSkippableMessageOTO> skippableMessageOTOList = validateUserDependentValidationRules(
						aSessionUser,
						protocolRequestEO,
						aSkippedValidationList);

				if (!skippableMessageOTOList.isEmpty()) {
					T result = aResultResolver.apply(false, null, skippableMessageOTOList);
					return result;
				}
			}

			BCcProfitabilityStudyEO profitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
			if (profitabilityStudyEO != null) {
				if (!BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
					protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
							aSessionUser,
							aModificationContext,
							protocolRequestEO.getProtocolRequestId());
				}
				else {
					getExternalSystemNotifier().notifyExternalSystem(
							BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION,
							profitabilityStudyEO.getProfitabilityStudyId());
				}
			}
			BCcFinancialApprovalEO financialApprovalEO = protocolRequestEO.getCurrentFinancialApproval();
			if (financialApprovalEO != null && financialApprovalEO.getFinancialApprovalState().isOpen()) {
				protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
						aModificationContext,
						protocolRequestEO.getProtocolRequestId(),
						null);
			}

			if (protocolRequestEO.isProtocolDataChanged()) {
				protocolTOResolver.validateProtocolRequestProtocolData(
						aSessionUser,
						protocolRequestEO,
						protocolRequestEO.getProtocolValidSince(),
						protocolRequestEO.getProtocolValidUntil(),
						protocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
								.filter(e -> Boolean.TRUE.equals(e.getSelected()))
								.map(e -> e.getPromoCode().getPromoCodeId())
								.collect(Collectors.toList()));
			}

			terminateProtocolsInScoringGroup(aSessionUser, protocolRequestEO);

			protocolCoreService.transferProtocolRequestData(aSessionUser, aModificationContext, aProtocolRequestId);

			protocolDAO.flush();
			protocolCoreService.validateProtocolCarModels(protocolEO.getProtocolId());

			List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
					null,
					protocolEO.getProtocolId(),
					null,
					null,
					null,
					null,
					BCnProtocolRequestState.getOpenStateSet(),
					null,
					null,
					null,
					null);

			protocolRequestList.forEach(e -> {
				protocolCoreService.updateProtocolRequest(e.getProtocolRequestId(), true);

				if (e.getCurrentProfitabilityStudy() != null) {
					protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
							aSessionUser,
							aModificationContext,
							e.getProtocolRequestId());
				}
				else if (e.getCurrentFinancialApproval() != null) {
					protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(aModificationContext, e.getProtocolRequestId(), null);
				}
			});
		}
		else if (BCnProtocolRequestState.REJECTED.equals(aProtocolRequestState)) {
			BCcProfitabilityStudyEO profitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
			if (profitabilityStudyEO != null && !BCnProfitabilityStudyState.VALIDATED.equals(profitabilityStudyEO.getState())) {
				protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
						aSessionUser,
						aModificationContext,
						protocolRequestEO.getProtocolRequestId());
			}
			BCcFinancialApprovalEO financialApprovalEO = protocolRequestEO.getCurrentFinancialApproval();
			if (financialApprovalEO != null && financialApprovalEO.getFinancialApprovalState().isOpen()) {
				protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(
						aModificationContext,
						protocolRequestEO.getProtocolRequestId(),
						null);
			}
		}

		BCnProtocolState protocolState = resolveNewProtocolState(protocolRequestEO, aProtocolRequestState);
		if (protocolState != null && !BCsObjectUtils.objectsEqual(protocolEO.getProtocolState(), protocolState)) {

			if (BCnProtocolState.RELEASED.equals(protocolState)) {
				protocolTOResolver.validateProtocolReleasedState(aSessionUser, protocolEO, protocolEO.getProtocolBaseCondition(), true, true);
			}
			else if (BCnProtocolState.CANCELED.equals(protocolState)) {
				protocolTOResolver.validateProtocolCancelledState(aSessionUser, protocolEO);
			}

			protocolEO.setProtocolState(protocolState);
			protocolEO.setProtocolStateChangedBy(aModificationContext.getModificationUser());
			protocolEO.setProtocolStateChangedAt(aModificationContext.getModificationDate());

			protocolEO.setChangedBy(aModificationContext.getModificationUser());
			protocolEO.setChangedAt(aModificationContext.getModificationDate());

			protocolCoreService.generateProtocolHistory(protocolEO.getProtocolId());

			getExternalSystemNotifier().notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getProtocolId());
		}

		if (BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)) {
			BCcCustomerEO customerEO = protocolEO.getCustomer();

			protocolCoreService.updateCustomerProtocols(aModificationContext, customerEO.getCustomerId(), false);
			customerCoreService.updateCustomerType(customerEO.getCustomerId(), true, true);

			opportunityTOResolver.updateOpportunityData(aSessionUser, protocolEO, null, aOpportunityId);
		}

		if (protocolRequestStateChanged) {
			protocolEO.setForceDirty(true);
			getExternalSystemNotifier().notifyExternalSystem(
					BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
					protocolRequestEO.getProtocolRequestId());
		}

		T result = aResultResolver.apply(true, null, null);
		return result;

	}

	private void validateProtocolRequestState(BCcProtocolRequestEO aProtocolRequestEO, BCnProtocolRequestState aProtocolRequestState) {
		List<BCnProtocolRequestState> protocolRequestStateList = resolveAvailableProtocolRequestStateList(aProtocolRequestEO);
		if (!protocolRequestStateList.contains(aProtocolRequestState)) {
			throw new IllegalArgumentException("Invalid protocol request state [" + aProtocolRequestState + "]!");
		}
	}

	private List<BCiSkippableMessageOTO> validateUserDependentValidationRules(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<String> aSkippedValidationList) {

		List<BCnProtocolBusinessRuleType> skippedProtocolBusinessRuleValidationList = resolveSkippedValidationList(
				aSkippedValidationList,
				BCnProtocolBusinessRuleType.class);

		BCiProtocolBusinessRuleValidatorResult protocolBusinessRuleValidationResult = protocolCoreService.validateProtocolRequestBusinessRules(
				aSessionUser,
				aProtocolRequestEO.getProtocolRequestId(),
				skippedProtocolBusinessRuleValidationList);

		List<BCiSkippableMessageOTO> skippableMessageList = new ArrayList<>();
		if (protocolBusinessRuleValidationResult != null && !protocolBusinessRuleValidationResult.isValid()) {
			protocolBusinessRuleValidationResult.getInvalidBusinessRuleList()
					.forEach(e -> skippableMessageList.add(protocolRequestTOHelper.fillSkippableMessageOTO(
							new BCcgdSkippableMessageOTO(),
							BCnMessageType.WARNING,
							e.getMessage(),
							e.isSkippable(),
							encodeValidationTypeCode(e.getRuleType()))));
		}

		List<BCnProtocolRequestStateValidationType> skippedValidationList = resolveSkippedValidationList(
				aSkippedValidationList,
				BCnProtocolRequestStateValidationType.class);

		List<BCcProtocolEO> protocolList = resolveOverlappingProtocolsInScoringGroup(aProtocolRequestEO);
		if (!protocolList.isEmpty()) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			if (aProtocolRequestEO.getEffectiveProtocolValidSince().compareTo(currentDate) <= 0) {
				skippableMessageList.add(protocolRequestTOHelper.fillSkippableMessageOTO(
						new BCcgdSkippableMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_SCORINGGROUPOVERLAPPEDPROTOCOLCANNOT),
						false,
						encodeValidationTypeCode(BCnProtocolRequestStateValidationType.SCORING_GROUP_OVERLAPPING_PROTOCOL_CANNOT_BE_TERMINATED)));
			}
			else if (aSkippedValidationList == null
					|| !skippedValidationList.contains(BCnProtocolRequestStateValidationType.SCORING_GROUP_PROTOCOL_OVERLAPPING)) {
				skippableMessageList.add(protocolRequestTOHelper.fillSkippableMessageOTO(
						new BCcgdSkippableMessageOTO(),
						BCnMessageType.WARNING,
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_SCORINGGROUPPROTOCOLSOVERLAPPING),
						true,
						encodeValidationTypeCode(BCnProtocolRequestStateValidationType.SCORING_GROUP_PROTOCOL_OVERLAPPING)));

			}
		}

		return skippableMessageList;
	}

	private void terminateProtocolsInScoringGroup(BCiSessionUser aSessionUser, BCcProtocolRequestEO aProtocolRequestEO) {
		List<BCcProtocolEO> overlappingProtocolList = resolveOverlappingProtocolsInScoringGroup(aProtocolRequestEO);
		if (overlappingProtocolList.isEmpty()) {
			return;
		}

		Date validSince = aProtocolRequestEO.getEffectiveProtocolValidSince();
		Date newValidUntil = BCsCommonUtils.normalizeValidUntil(validSince, -1);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (newValidUntil.before(currentDate)) {
			throw new IllegalStateException("Cant terminate protocol in past!");
		}

		for (BCcProtocolEO protocolEO : overlappingProtocolList) {
			protocolTOResolver.terminateProtocol(aSessionUser, protocolEO, newValidUntil);
		}

	}

	private List<BCcProtocolEO> resolveOverlappingProtocolsInScoringGroup(BCcProtocolRequestEO aProtocolRequestEO) {

		if (!BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestEO.getProtocolRequestType())) {
			return Collections.emptyList();
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolRequestEO.getProtocolBaseCondition();
		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolBaseConditionEO.getScoringGroupProtocolBaseCondition();

		if (scoringGroupProtocolBaseConditionEO == null) {
			return Collections.emptyList();
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup();

		if (!scoringGroupEO.isAutomaticScoringAllowed()) {
			return Collections.emptyList();
		}

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				protocolEO.getMarketMandantId(),
				null,
				protocolEO.getCustomer().getCustomerId(),
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, aProtocolRequestEO.getEffectiveProtocolValidUntil()),
				BCcDateRange.of(aProtocolRequestEO.getEffectiveProtocolValidSince(), null),
				null,
				scoringGroupEO.getScoringGroupId(),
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
				BCnProtocolState.getOpenStates());
		protocolList.remove(protocolEO);

		return protocolList;
	}

	private <T extends Enum<T>> List<T> resolveSkippedValidationList(List<String> aSkippedValidationList, Class<T> aClass) {

		if (aSkippedValidationList == null || aSkippedValidationList.isEmpty()) {
			return Collections.emptyList();
		}

		Iterator<String> iterator = aSkippedValidationList.iterator();

		String simpleName = aClass.getSimpleName();

		List<T> protocolBusinessRuleTypeList = new ArrayList<>();
		while (iterator.hasNext()) {
			String code = iterator.next();

			String[] splitCodes = StringUtils.split(code, VALIDATION_CODE_SEPARATOR);
			if (splitCodes.length != 2) {
				throw new IllegalStateException("Invalid validation type code");
			}
			if (StringUtils.equals(simpleName, splitCodes[0])) {
				T value = Enum.valueOf(aClass, splitCodes[1]);
				iterator.remove();
				protocolBusinessRuleTypeList.add(value);
			}
		}
		return protocolBusinessRuleTypeList;
	}

	private String encodeValidationTypeCode(Enum<?> aEnum) {
		return aEnum.getClass().getSimpleName() + VALIDATION_CODE_SEPARATOR + aEnum.name();
	}

	/**
	 * @param aProtocolRequestEO protocol request EO
	 * @return available protocol request states
	 */
	public List<BCiProtocolRequestStateItemOTO> resolveAvailableProtocolRequestStateOTOList(BCcProtocolRequestEO aProtocolRequestEO) {

		List<BCnProtocolRequestState> protocolRequestStateList = resolveAvailableProtocolRequestStateList(
				aProtocolRequestEO);
		List<BCiProtocolRequestStateItemOTO> protocolRequestStateItemList = protocolRequestStateList.stream().map(e -> {
			BCnProtocolState protocolState = resolveNewProtocolState(aProtocolRequestEO, e);
			String msg = null;
			if (BCnProtocolState.CANCELED.equals(protocolState)) {
				msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_PROTOCOLCANCELLATIONWARNING);
			}
			else if (protocolState != null) {
				String stateText = StringUtils.upperCase(BCsLocalizator.getText(protocolState.getLocalizationKey()));
				msg = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLREQUEST_PROTOCOLSTATEUPDATE, stateText);
			}
			return protocolRequestTOHelper.fillProtocolRequestStateItemOTO(new BCcgdProtocolRequestStateItemOTO(), e, msg);
		}).collect(Collectors.toList());
		return protocolRequestStateItemList;
	}

	private List<BCnProtocolRequestState> resolveAvailableProtocolRequestStateList(BCcProtocolRequestEO aProtocolRequestEO) {

		BCnProtocolRequestState protocolRequestState = aProtocolRequestEO.getProtocolRequestState();

		List<BCnProtocolRequestState> protocolRequestStateList = new ArrayList<>();
		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState)) {
			protocolRequestStateList.add(protocolRequestState);
			protocolRequestStateList.add(BCnProtocolRequestState.REJECTED);
		}
		else if (BCnProtocolRequestState.WAITING.equals(protocolRequestState) || BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(
				protocolRequestState)) {
			protocolRequestStateList.add(protocolRequestState);

			Set<BCnProtocolRequestCarModelState> stateSet = aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
					.map(BCcProtocolRequestCarModelEO::getState)
					.collect(Collectors.toSet());

			if (!stateSet.contains(BCnProtocolRequestCarModelState.PENDING)) {
				if (stateSet.contains(BCnProtocolRequestCarModelState.ACCEPTED) || aProtocolRequestEO.isProtocolDataChanged()) {
					protocolRequestStateList.add(BCnProtocolRequestState.APPROVED);
				}

				if (!stateSet.contains(BCnProtocolRequestCarModelState.ACCEPTED)) {
					protocolRequestStateList.add(BCnProtocolRequestState.REJECTED);
				}
			}
		}
		else if (BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
			protocolRequestStateList.add(protocolRequestState);
			protocolRequestStateList.add(BCnProtocolRequestState.REJECTED);
		}
		else if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState)
				|| BCnProtocolRequestState.REJECTED.equals(protocolRequestState)
				|| BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)) {
			protocolRequestStateList.add(protocolRequestState);
		}
		else {
			throw new IllegalStateException("Unknown protocol request state [" + protocolRequestState + "]!");
		}

		return protocolRequestStateList;
	}

	private BCnProtocolState resolveNewProtocolState(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnProtocolRequestState aProtocolRequestState) {

		BCnProtocolRequestType protocolRequestType = aProtocolRequestEO.getProtocolRequestType();
		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();

		if (BCnProtocolRequestType.REQUEST_FOR_DISCOUNT.equals(protocolRequestType)) {
			if (BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)
					&& BCnProtocolState.CANCELED.equals(protocolEO.getProtocolState())) {
				return BCnProtocolState.RELEASED;
			}
		}
		else if (BCnProtocolRequestType.REQUEST_FOR_CANCELLATION.equals(protocolRequestType)) {
			if (BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)) {
				return BCnProtocolState.CANCELED;
			}
		}

		else if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			if (!BCnProtocolState.IN_PROCESS.equals(protocolEO.getProtocolState())
					&& !BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolEO.getProtocolState())
					&& !BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolEO.getProtocolState())
					&& !BCnProtocolState.DENIED_BY_FINANCE.equals(protocolEO.getProtocolState())) {
				return null;
			}

			if (BCnProtocolRequestState.APPROVED.equals(aProtocolRequestState)) {
				return BCnProtocolState.RELEASED;
			}

			if (BCnProtocolRequestState.REJECTED.equals(aProtocolRequestState)) {
				if (!protocolEO.getProtocolCarModelCollection().isEmpty()) {
					return null;
				}

				BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
				List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
						null,
						protocolEO.getProtocolId(),
						null,
						null,
						null,
						null,
						BCnProtocolRequestState.getOpenStateSet(),
						null,
						null,
						null,
						null);

				boolean otherRequestExist = protocolRequestList.stream()
						.anyMatch(e -> !BCsObjectUtils.objectsEqual(e.getProtocolRequestId(), aProtocolRequestEO.getProtocolRequestId()));

				return otherRequestExist ? null : BCnProtocolState.REFUSED;
			}
		}

		return null;
	}

	private enum BCnProtocolRequestStateValidationType {
		SCORING_GROUP_PROTOCOL_OVERLAPPING,
		SCORING_GROUP_OVERLAPPING_PROTOCOL_CANNOT_BE_TERMINATED
	}

}
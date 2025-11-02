package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestAssignmentResolver}
 * </p>
 * <p>
 * Description: Protocol request assignment resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.02.2021 15:35
 */
@Component
public class BCcProtocolRequestAssignmentResolver extends BCcCommonTOResolver {

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCcProtocolRequestTOHelper protocolRequestTOHelper;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	/**
	 * Modifies protocol request assignment
	 *
	 * @param <T> result type
	 * @param aSessionUser the session user
	 * @param aModificationContext the data modification context
	 * @param aModificationResult modification result to fill
	 * @param aProtocolRequestEO protocol request
	 * @param aProtocolTypeEO protocol type EO
	 * @param aPromoCodeIdList promo code id list
	 * @param aResetSolicitationDiscountData true if we have to reset solicitation discount data
	 * @return modifies protocol request assignment
	 */
	public <T extends BCigdProtocolRequestAssignmentModificationResultOTO> T modifyProtocolRequestAssignment(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			T aModificationResult,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolTypeEO aProtocolTypeEO,
			List<BCcDataId> aPromoCodeIdList,
			boolean aResetSolicitationDiscountData) {

		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		BCcMarketMandantEO marketMandantEO = protocolEO.getProtocolBaseCondition().getProtocolType().getMarketMandant();
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCiProtocolCoreService.BCiProtocolRequestAssignmentData protocolAssignmentData = protocolCoreService.resolveProtocolRequestAssignmentData(
				customerEO.getCustomerId(),
				marketMandantEO.getMarketMandantId(),
				aProtocolTypeEO.getProtocolTypeId(),
				null,
				null,
				aPromoCodeIdList,
				aProtocolRequestEO.getValidSince(),
				false);
		boolean isProtocolModifiable = resolveIsProtocolModifiable(protocolEO, aProtocolRequestEO);

		String msg = validateProtocolRequestAssignment(protocolAssignmentData, protocolEO, isProtocolModifiable);
		if (msg != null) {
			BCigdMessageOTO messageOTO = protocolRequestTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					msg);

			protocolRequestTOHelper.fillProtocolRequestAssignmentModificationResultOTO(
					aModificationResult,
					false,
					messageOTO,
					aProtocolRequestEO);

			return aModificationResult;
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
				protocolAssignmentData.getProtocolBaseConditionId(),
				LockMode.NONE);

		BCcProtocolRequestEO newProtocolRequestEO;
		if (protocolAssignmentData.getProtocolId() != null) {
			if (BCsObjectUtils.objectsEqual(protocolEO.getProtocolId(), protocolAssignmentData.getProtocolId())) {
				if (!isProtocolModifiable) {
					throw new IllegalStateException("Protocol can not be modified!");
				}

				newProtocolRequestEO = aProtocolRequestEO;
				updateProtocol(
						aModificationContext,
						newProtocolRequestEO,
						protocolBaseConditionEO,
						aPromoCodeIdList,
						aResetSolicitationDiscountData);
			}
			else {
				BCcProtocolEO newProtocolEO = protocolDAO.getProtocol(protocolAssignmentData.getProtocolId(), LockMode.NONE);
				newProtocolRequestEO = copyProtocolRequest(
						aModificationContext,
						aProtocolRequestEO,
						newProtocolEO,
						protocolBaseConditionEO);

				BCnPermissionLevel protocolDeletionPermissionLevel = protocolSecurityResolver.resolveProtocolDeletionPermissionLevel(
						aSessionUser,
						protocolEO.getProtocolId());

				if (isProtocolModifiable && BCnPermissionLevel.ENABLED.equals(protocolDeletionPermissionLevel)) {
					protocolCoreService.deleteProtocolPendingTransactions(protocolEO.getProtocolId());
					protocolDAO.deleteProtocol(protocolEO);
				}
				else {
					protocolCoreService.deleteProtocolRequestPendingTransactions(aProtocolRequestEO.getProtocolRequestId());
					protocolDAO.deleteProtocolRequest(aProtocolRequestEO);
				}
			}
		}
		else {
			if (isProtocolModifiable) {
				newProtocolRequestEO = aProtocolRequestEO;
				updateProtocol(
						aModificationContext,
						newProtocolRequestEO,
						protocolBaseConditionEO,
						aPromoCodeIdList,
						aResetSolicitationDiscountData);
			}
			else {
				BCcProtocolEO newProtocolEO = createProtocol(
						aSessionUser,
						aProtocolRequestEO,
						customerEO,
						protocolBaseConditionEO,
						aPromoCodeIdList);
				newProtocolRequestEO = copyProtocolRequest(
						aModificationContext,
						aProtocolRequestEO,
						newProtocolEO,
						protocolBaseConditionEO
				);

				protocolCoreService.deleteProtocolRequestPendingTransactions(aProtocolRequestEO.getProtocolRequestId());
				protocolDAO.deleteProtocolRequest(aProtocolRequestEO);
			}
		}

		protocolRequestTOHelper.fillProtocolRequestAssignmentModificationResultOTO(
				aModificationResult,
				true,
				null,
				newProtocolRequestEO);

		return aModificationResult;

	}

	private String validateProtocolRequestAssignment(
			BCiProtocolCoreService.BCiProtocolRequestAssignmentData aProtocolRequestAssignmentData,
			BCcProtocolEO aProtocolEO,
			boolean aIsProtocolModifiable) {

		if (aProtocolRequestAssignmentData.getProtocolBaseConditionId() == null) {
			return BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_INVALIDREQUESTASSIGNMNET);
		}
		if (BCsObjectUtils.objectsEqual(aProtocolEO.getProtocolId(), aProtocolRequestAssignmentData.getProtocolId())) {
			if (aProtocolRequestAssignmentData.isValid()) {
				return BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_ASSIGNMENTCHANGENOTNECESSARY);
			}
			if (!aIsProtocolModifiable) {
				return BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_INVALIDREQUESTASSIGNMNET1);
			}
		}
		else if (!aProtocolRequestAssignmentData.isValid()) {
			throw new IllegalStateException("Protocol assignment is not valid!");
		}

		return null;
	}

	private boolean resolveIsProtocolModifiable(BCcProtocolEO aProtocolEO, BCcProtocolRequestEO aProtocolRequestEO) {

		BCnProtocolState protocolState = aProtocolEO.getProtocolState();
		if (!BCnProtocolState.ACTIVE.equals(protocolState)
				&& !BCnProtocolState.IN_PROCESS.equals(protocolState)
				&& !BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState)
				&& !BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolState)
				&& !BCnProtocolState.DENIED_BY_FINANCE.equals(protocolState)) {
			return false;
		}

		boolean otherRequestExist = aProtocolEO.getProtocolRequestCollection().stream()
				.anyMatch(e -> !BCsObjectUtils.objectsEqual(e.getProtocolRequestId(), aProtocolRequestEO.getProtocolRequestId()));
		if (otherRequestExist) {
			return false;
		}

		if (!aProtocolEO.getProtocolCarModelCollection().isEmpty()) {
			return false;
		}
		return true;
	}

	private BCcProtocolEO createProtocol(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcProtocolEO originalProtocolEO = aProtocolRequestEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

		Date validSince = BCsCommonUtils.resolveMaxValue(originalProtocolEO.getValidSince(), aProtocolBaseConditionEO.getValidSince());
		Date validUntil = protocolTOResolver.resolveDefaultProtocolValidUntil(
				aCustomerEO,
				null,
				aProtocolBaseConditionEO,
				aPromoCodeIdList,
				validSince,
				null, false);

		protocolTOResolver.validateProtocolDatesAndPromoCodes(
				aCustomerEO,
				aProtocolBaseConditionEO.getProtocolType().getMarketMandant(),
				aProtocolBaseConditionEO,
				null,
				validSince,
				validUntil,
				aPromoCodeIdList,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				null,
				true,
				true);

		BCcProtocolEO protocolEO = new BCcProtocolEO();
		protocolEO.setOriginType(BCnDataOriginType.APPLICATION);
		protocolEO.setConfidential(false);
		protocolEO.setCustomer(aCustomerEO);
		protocolEO.setCurrentProfitabilityStudy(null);
		protocolEO.setKamDistrict(originalProtocolEO.getKamDistrict());
		protocolEO.setSalesArea(originalProtocolEO.getSalesArea());
		protocolEO.setValidSince(validSince);
		protocolEO.setValidUntil(validUntil);
		protocolEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolEO.setProtocolState(BCnProtocolState.IN_PROCESS);
		protocolEO.setResponsibleUserGroup(originalProtocolEO.getResponsibleUserGroup());
		protocolEO.setProtocolFinancingType(originalProtocolEO.getProtocolFinancingType());
		/* HPTASK roman.kunovsky 15.05.2023 22:42 Update TCO & CCB */
		protocolEO.setTcoCode(null);
		protocolEO.setCashCcbCode(null);
		protocolEO.setLeaserCcbCode(null);

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aProtocolRequestEO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		String protocolCode = getBusinessCodeGeneratorProvider().generateProtocolCode(
				protocolTypeEO.getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		protocolEO.setProtocolCode(protocolCode);
		protocolEO.setProtocolDealerAccessType(originalProtocolEO.getProtocolDealerAccessType());
		protocolEO.setLeaserMandatory(originalProtocolEO.isLeaserMandatory());

		protocolEO.setCreatedBy(modificationContext.getModificationUser());
		protocolEO.setCreatedAt(modificationContext.getModificationDate());
		protocolEO.setChangedBy(modificationContext.getModificationUser());
		protocolEO.setChangedAt(modificationContext.getModificationDate());
		protocolEO.setProtocolStateChangedBy(modificationContext.getModificationUser());
		protocolEO.setProtocolStateChangedAt(modificationContext.getModificationDate());

		protocolDAO.insertProtocol(protocolEO);

		protocolTOResolver.updateProtocolPromoCodeList(protocolEO, aPromoCodeIdList, null, null);
		protocolCoreService.generateProtocolHistory(protocolEO.getProtocolId());

		BCnProtocolDealerAccessType protocolDealerAccessType = protocolEO.getProtocolDealerAccessType();
		if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {
			List<BCcProtocolDealerAccessEO> protocolDealerAccessList = originalProtocolEO.getProtocolDealerAccessCollection().stream()
					.filter(e -> !e.isDeleted() && e.isParticularDealer())
					.collect(Collectors.toList());

			for (BCcProtocolDealerAccessEO originalProtocolDealerAccessEO : protocolDealerAccessList) {

				Date protocolDealerAccessValidSince;
				Date protocolDealerAccessValidUntil;
				if (originalProtocolDealerAccessEO.getValidSince() == null || originalProtocolDealerAccessEO.getValidUntil() == null) {
					protocolDealerAccessValidSince = null;
					protocolDealerAccessValidUntil = null;
				}
				else {
					protocolDealerAccessValidSince = BCsCommonUtils.resolveMaxValue(
							protocolEO.getValidSince(),
							originalProtocolDealerAccessEO.getValidSince());
					protocolDealerAccessValidUntil = BCsCommonUtils.resolveMinValue(
							protocolEO.getValidUntil(),
							originalProtocolDealerAccessEO.getValidUntil());
				}

				BCcProtocolDealerAccessEO protocolDealerAccessEO = new BCcProtocolDealerAccessEO();
				protocolDealerAccessEO.setProtocol(protocolEO);
				protocolDealerAccessEO.setDealer(originalProtocolDealerAccessEO.getDealer());
				protocolDealerAccessEO.setValidSince(protocolDealerAccessValidSince);
				protocolDealerAccessEO.setValidUntil(protocolDealerAccessValidUntil);
				protocolDealerAccessEO.setParticularDealer(true);
				protocolDealerAccessEO.setDeleted(false);

				protocolDAO.insertProtocolDealerAccess(protocolDealerAccessEO);

				protocolCoreService.generateProtocolDealerAccessHistory(modificationContext, protocolDealerAccessEO.getProtocolDealerAccessId());
			}
		}

		originalProtocolEO.getProtocolLeaserCollection().stream().filter(e -> !e.isDeleted()).forEach(originalProtocolLeaserEO -> {
			Date protocolLeaserValidSince;
			Date protocolLeaserValidUntil;
			if (originalProtocolLeaserEO.getValidSince() == null || originalProtocolLeaserEO.getValidUntil() == null) {
				protocolLeaserValidSince = null;
				protocolLeaserValidUntil = null;
			}
			else {
				protocolLeaserValidSince = BCsCommonUtils.resolveMaxValue(
						protocolEO.getValidSince(),
						originalProtocolLeaserEO.getValidSince());
				protocolLeaserValidUntil = BCsCommonUtils.resolveMinValue(
						protocolEO.getValidUntil(),
						originalProtocolLeaserEO.getValidUntil());
			}

			BCcCustomerLeaserEO customerLeaserEO = originalProtocolLeaserEO.getCustomerLeaser();

			BCcProtocolLeaserEO protocolLeaserEO = new BCcProtocolLeaserEO();
			protocolLeaserEO.setProtocol(protocolEO);
			protocolLeaserEO.setCustomerLeaser(customerLeaserEO);
			protocolLeaserEO.setValidSince(protocolLeaserValidSince);
			protocolLeaserEO.setValidUntil(protocolLeaserValidUntil);
			protocolLeaserEO.setDeleted(false);

			if (customerLeaserEO.isDeleted() || protocolLeaserEO.getEffectiveValidSince().before(customerLeaserEO.getValidSince())) {
				customerLeaserEO.setValidSince(protocolLeaserEO.getEffectiveValidSince());
			}
			if (customerLeaserEO.isDeleted() || protocolLeaserEO.getEffectiveValidUntil().after(customerLeaserEO.getValidUntil())) {
				customerLeaserEO.setValidUntil(protocolLeaserEO.getEffectiveValidUntil());
			}
			customerLeaserEO.setDeleted(false);

			protocolDAO.insertProtocolLeaser(protocolLeaserEO);

			protocolCoreService.generateProtocolLeaserHistory(modificationContext, protocolLeaserEO.getProtocolLeaserId());
		});

		protocolCoreService.updateCustomerProtocols(modificationContext, aCustomerEO.getCustomerId(), false);
		protocolCoreService.updateProtocolDealerAccesses(modificationContext, protocolEO.getProtocolId());
		customerCoreService.updateCustomerType(aCustomerEO.getCustomerId(), true, true);

		externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.PROTOCOL_UPDATE, protocolEO.getProtocolId());

		return protocolEO;
	}

	private void updateProtocol(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeIdList,
			boolean aResetSolicitationDiscountData) {

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();

		Date validSince = protocolEO.getValidSince();
		Date originalValidUntil = protocolEO.getValidUntil();

		Date validUntil = protocolTOResolver.resolveDefaultProtocolValidUntil(
				protocolEO.getCustomer(),
				protocolEO,
				aProtocolBaseConditionEO,
				aPromoCodeIdList,
				validSince,
				null, false);

		protocolTOResolver.validateProtocolDatesAndPromoCodes(
				protocolEO.getCustomer(),
				aProtocolBaseConditionEO.getProtocolType().getMarketMandant(),
				aProtocolBaseConditionEO,
				protocolEO,
				validSince,
				validUntil,
				aPromoCodeIdList,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				BCnPermissionLevel.ENABLED,
				null,
				true,
				true);

		protocolEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolEO.setValidUntil(validUntil);

		protocolTOResolver.updateProtocolPromoCodeList(protocolEO, aPromoCodeIdList, validSince, originalValidUntil);
		protocolCoreService.updateProtocolValidityDependantData(
				aModificationContext,
				protocolEO.getProtocolId(),
				protocolEO.getProtocolState(),
				validSince,
				originalValidUntil);

		externalSystemNotifier.notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_UPDATE,
				protocolEO.getProtocolId());

		aProtocolRequestEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolCoreService.updateProtocolRequest(aProtocolRequestEO.getProtocolRequestId(), true);

		if (BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestEO.getProtocolRequestType())) {
			aProtocolRequestEO.getProtocolRequestCarModelCollection().stream()
					.filter(e -> BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(e.getTransformType())
							&& BCnProtocolRequestCarModelState.PENDING.equals(e.getState())
							&& e.getOriginalRequestedDiscount() != null)
					.forEach(e -> {
						if (aResetSolicitationDiscountData) {
							e.setRequestedCarCount(e.getOriginalRequestedCarCount());
							e.setRequestedDiscount(e.getOriginalRequestedDiscount());
							e.setRequestedDiscountType(e.getOriginalRequestedDiscountType());
						}
						e.setState(BCnProtocolRequestCarModelState.PENDING);
					});
		}

	}

	private BCnProtocolRequestState resolveProtocolRequestState(BCcProtocolRequestEO aProtocolRequestEO) {

		BCnProtocolRequestType protocolRequestType = aProtocolRequestEO.getProtocolRequestType();
		BCnProtocolRequestState originalProtocolRequestState = aProtocolRequestEO.getProtocolRequestState();

		if (BCnProtocolRequestState.APPROVED.equals(originalProtocolRequestState) || BCnProtocolRequestState.REJECTED.equals(
				originalProtocolRequestState)) {
			throw new IllegalStateException("Unsupported request state!");
		}

		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			return BCnProtocolRequestState.WAITING;
		}
		return BCnProtocolRequestState.CREATED;
	}

	private BCcProtocolRequestEO copyProtocolRequest(
			BCiDataModificationContext aModificationContext,
			BCcProtocolRequestEO aProtocolCarRequestEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO currentUserEO = systemDAO.getUser(aModificationContext.getModificationUserId(), LockMode.NONE);

		BCnProtocolRequestType protocolRequestType = aProtocolCarRequestEO.getProtocolRequestType();
		BCcProtocolRequestEO protocolRequestEO;
		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			BCcProtocolRequestSolicitationEO originalProtocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
					aProtocolCarRequestEO.getProtocolRequestId(),
					LockMode.NONE);

			BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = new BCcProtocolRequestSolicitationEO();
			protocolRequestSolicitationEO.setCountryIso2Code(originalProtocolRequestSolicitationEO.getCountryIso2Code());
			protocolRequestSolicitationEO.setPsaBrandCode(originalProtocolRequestSolicitationEO.getPsaBrandCode());
			protocolRequestSolicitationEO.setCurrencyName(originalProtocolRequestSolicitationEO.getCurrencyName());
			protocolRequestSolicitationEO.setFinancingModeName(originalProtocolRequestSolicitationEO.getFinancingModeName());
			protocolRequestSolicitationEO.setStellantisFinancing(originalProtocolRequestSolicitationEO.isStellantisFinancing());
			protocolRequestSolicitationEO.setSolicitationProtocolFinancingType(originalProtocolRequestSolicitationEO.getSolicitationProtocolFinancingType());
			protocolRequestSolicitationEO.setPromoCode(originalProtocolRequestSolicitationEO.getPromoCode());

			protocolRequestEO = protocolRequestSolicitationEO;
		}
		else {
			protocolRequestEO = new BCcProtocolRequestEO();
		}

		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				aModificationContext.getModificationDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String protocolRequestCode = getBusinessCodeGeneratorProvider().generateProtocolRequestCode(
				aProtocolBaseConditionEO.getProtocolType().getMarketMandant().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		Date validSince;
		Date maxValidSince = BCsCommonUtils.resolveMinValue(aProtocolEO.getValidUntil(), aProtocolBaseConditionEO.getValidUntil());
		if (aProtocolCarRequestEO.getValidSince().compareTo(maxValidSince) <= 0) {
			validSince = aProtocolCarRequestEO.getValidSince();
		}
		else {
			validSince = BCsCommonUtils.resolveMaxValue(aProtocolEO.getValidSince(), aProtocolBaseConditionEO.getValidSince());
		}

		BCnProtocolRequestResponsibleUserGroup protocolRequestResponsibleUserGroup = protocolCoreService.resolveProtocolRequestResponsibleUserGroup(
				aProtocolEO.getProtocolId(),
				aModificationContext.getModificationUserId());

		protocolRequestEO.setProtocol(aProtocolEO);
		protocolRequestEO.setProtocolRequestCode(protocolRequestCode);
		protocolRequestEO.setProtocolRequestType(aProtocolCarRequestEO.getProtocolRequestType());
		protocolRequestEO.setDealer(aProtocolCarRequestEO.getDealer());
		protocolRequestEO.setProtocolBaseCondition(aProtocolBaseConditionEO);
		protocolRequestEO.setCurrentProfitabilityStudy(null);
		protocolRequestEO.setValidSince(validSince);
		protocolRequestEO.setValidUntil(aProtocolEO.getValidUntil());
		protocolRequestEO.setProtocolRequestState(resolveProtocolRequestState(aProtocolCarRequestEO));
		protocolRequestEO.setProtocolRequestStateChangedBy(currentUserEO);
		protocolRequestEO.setProtocolRequestStateChangedAt(aModificationContext.getModificationDate());
		protocolRequestEO.setResponsibleUser(null);
		protocolRequestEO.setResponsibleUserGroup(protocolRequestResponsibleUserGroup);
		protocolRequestEO.setOriginalValidSince(aProtocolCarRequestEO.getOriginalValidSince());
		protocolRequestEO.setCreatedBy(currentUserEO);
		protocolRequestEO.setCreatedAt(aModificationContext.getModificationDate());
		protocolRequestEO.setChangedBy(currentUserEO);
		protocolRequestEO.setChangedAt(aModificationContext.getModificationDate());

		if (BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			protocolDAO.insertProtocolRequestSolicitation((BCcProtocolRequestSolicitationEO) protocolRequestEO);
		}
		else {
			protocolRequestEO = protocolDAO.insertProtocolRequest(protocolRequestEO);
		}

		protocolCoreService.generateProtocolRequestStateHistory(aModificationContext, protocolRequestEO.getProtocolRequestId());

		copyProtocolRequestCarPoolProfile(aProtocolCarRequestEO, protocolRequestEO);
		copyProtocolRequestDealerPersons(aProtocolCarRequestEO, protocolRequestEO);
		copyProtocolRequestContactPersons(aProtocolCarRequestEO, protocolRequestEO);
		copyProtocolRequestCarModels(aProtocolCarRequestEO, protocolRequestEO);
		copyProtocolRequestSolicitationData(aProtocolCarRequestEO, protocolRequestEO);

		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				protocolRequestEO.getProtocolRequestId());

		return protocolRequestEO;
	}

	private void copyProtocolRequestCarPoolProfile(
			BCcProtocolRequestEO aSourceProtocolCarRequestEO,
			BCcProtocolRequestEO aTargetProtocolCarRequestEO) {

		BCcProtocolRequestCarPoolProfileEO sourceProtocolRequestCarPoolProfileEO = aSourceProtocolCarRequestEO.getProtocolRequestCarPoolProfile();
		if (sourceProtocolRequestCarPoolProfileEO == null) {
			return;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarPoolProfileEO protocolRequestCarPoolProfileEO = new BCcProtocolRequestCarPoolProfileEO();

		protocolRequestCarPoolProfileEO.setProtocolRequest(aTargetProtocolCarRequestEO);
		protocolRequestCarPoolProfileEO.setTotalCarCount(sourceProtocolRequestCarPoolProfileEO.getTotalCarCount());
		protocolRequestCarPoolProfileEO.setZeroTotalCountReason(sourceProtocolRequestCarPoolProfileEO.getZeroTotalCountReason());

		protocolDAO.insertProtocolRequestCarPoolProfile(protocolRequestCarPoolProfileEO);

		for (BCcProtocolRequestCarPoolEO sourceProtocolRequestCarPoolEO : sourceProtocolRequestCarPoolProfileEO.getProtocolRequestCarPoolCollection()) {
			BCcProtocolRequestCarPoolEO protocolRequestCarPoolEO = new BCcProtocolRequestCarPoolEO();
			protocolRequestCarPoolEO.setProtocolRequestCarPoolProfile(protocolRequestCarPoolProfileEO);
			protocolRequestCarPoolEO.setCarBrand(sourceProtocolRequestCarPoolEO.getCarBrand());
			protocolRequestCarPoolEO.setCarBrandName(sourceProtocolRequestCarPoolEO.getCarBrandName());
			protocolRequestCarPoolEO.setPassengerCarCount(sourceProtocolRequestCarPoolEO.getPassengerCarCount());
			protocolRequestCarPoolEO.setCommercialCarCount(sourceProtocolRequestCarPoolEO.getPassengerCarCount());
			protocolRequestCarPoolEO.setTotalCarCount(sourceProtocolRequestCarPoolEO.getTotalCarCount());

			protocolDAO.insertProtocolRequestCarPool(protocolRequestCarPoolEO);
		}
	}

	private void copyProtocolRequestDealerPersons(
			BCcProtocolRequestEO aSourceProtocolCarRequestEO,
			BCcProtocolRequestEO aTargetProtocolCarRequestEO) {

		if (aSourceProtocolCarRequestEO.getProtocolRequestDealerPersonCollection().isEmpty()) {
			return;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		for (BCcProtocolRequestDealerPersonEO sourceProtocolRequestDealerPersonEO : aSourceProtocolCarRequestEO.getProtocolRequestDealerPersonCollection()) {
			BCcProtocolRequestDealerPersonEO protocolRequestDealerPersonEO = new BCcProtocolRequestDealerPersonEO();
			protocolRequestDealerPersonEO.setProtocolRequest(aTargetProtocolCarRequestEO);
			protocolRequestDealerPersonEO.setDealerPersonIdent(sourceProtocolRequestDealerPersonEO.getDealerPersonIdent());
			protocolRequestDealerPersonEO.setFirstName(sourceProtocolRequestDealerPersonEO.getFirstName());
			protocolRequestDealerPersonEO.setLastName(sourceProtocolRequestDealerPersonEO.getLastName());
			protocolRequestDealerPersonEO.setPhone(sourceProtocolRequestDealerPersonEO.getPhone());
			protocolRequestDealerPersonEO.setEmail(sourceProtocolRequestDealerPersonEO.getEmail());

			protocolDAO.insertProtocolRequestDealerPerson(protocolRequestDealerPersonEO);
		}
	}

	private void copyProtocolRequestContactPersons(
			BCcProtocolRequestEO aSourceProtocolCarRequestEO,
			BCcProtocolRequestEO aTargetProtocolCarRequestEO) {

		if (aSourceProtocolCarRequestEO.getProtocolRequestContactPersonCollection().isEmpty()) {
			return;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		for (BCcProtocolRequestContactPersonEO sourceProtocolRequestContactPersonEO : aSourceProtocolCarRequestEO.getProtocolRequestContactPersonCollection()) {
			BCcProtocolRequestContactPersonEO protocolRequestContactPersonEO = new BCcProtocolRequestContactPersonEO();
			protocolRequestContactPersonEO.setProtocolRequest(aTargetProtocolCarRequestEO);
			protocolRequestContactPersonEO.setSalutation(sourceProtocolRequestContactPersonEO.getSalutation());
			protocolRequestContactPersonEO.setFirstName(sourceProtocolRequestContactPersonEO.getFirstName());
			protocolRequestContactPersonEO.setLastName(sourceProtocolRequestContactPersonEO.getLastName());
			protocolRequestContactPersonEO.setJobName(sourceProtocolRequestContactPersonEO.getJobName());
			protocolRequestContactPersonEO.setPhone(sourceProtocolRequestContactPersonEO.getPhone());
			protocolRequestContactPersonEO.setMobile(sourceProtocolRequestContactPersonEO.getMobile());
			protocolRequestContactPersonEO.setEmail(sourceProtocolRequestContactPersonEO.getEmail());
			protocolRequestContactPersonEO.setSortOrder(sourceProtocolRequestContactPersonEO.getSortOrder());

			protocolDAO.insertProtocolRequestContactPerson(protocolRequestContactPersonEO);
		}
	}

	private void copyProtocolRequestCarModels(
			BCcProtocolRequestEO aSourceProtocolCarRequestEO,
			BCcProtocolRequestEO aTargetProtocolCarRequestEO) {

		if (aSourceProtocolCarRequestEO.getProtocolRequestCarModelCollection().isEmpty()) {
			return;
		}

		Stream<BCiProtocolCoreService.BCiProtocolRequestCarModelCreationData> creationDataStream = aSourceProtocolCarRequestEO.getProtocolRequestCarModelCollection().stream()
				.map(e -> {

					BCcProtocolCarModelEO protocolCarModelEO = e.getProtocolCarModel();
					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = e.getProtocolBaseConditionCarModel();
					BCcCarModelEO carModelEO = e.getCarModel();

					BCcDataId carModelId;
					if (carModelEO != null) {
						carModelId = carModelEO.getCarModelId();
					}
					else if (protocolBaseConditionCarModelEO != null) {
						carModelId = protocolBaseConditionCarModelEO.getCarModel().getCarModelId();
					}
					else if (protocolCarModelEO != null) {
						carModelId = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelId();
					}
					else {
						throw new IllegalStateException("Car model cant be null!");
					}

					Integer requestedCarCount;
					BigDecimal requestedDiscount;
					BCnDiscountType requestedDiscountType;
					if (e.getRequestedCarCount() == null && e.getRequestedDiscount() == null && e.getRequestedDiscountType() == null) {
						requestedCarCount = e.getOriginalRequestedCarCount();
						requestedDiscount = e.getOriginalRequestedDiscount();
						requestedDiscountType = e.getOriginalRequestedDiscountType();
					}
					else {
						requestedCarCount = e.getRequestedCarCount();
						requestedDiscount = e.getRequestedDiscount();
						requestedDiscountType = e.getRequestedDiscountType();
					}

					return new BCcProtocolRequestCarModelCreationData(
							carModelId,
							requestedCarCount,
							requestedDiscount,
							requestedDiscountType,
							e.getRequestedDealerRestMargin(),
							e.getRequestedDealerRestMarginAmount(),
							e.getOriginalRequestedCarCount(),
							e.getOriginalRequestedDiscount(),
							e.getOriginalRequestedDiscountType(),
							e.getComment(),
							e.getProtocolRequestCarModelOptionCollection(),
							e.getProtocolRequestCarModelVersionCollection());
				});

		protocolCoreService.createProtocolRequestCarModels(
				aTargetProtocolCarRequestEO.getProtocolRequestId(),
				creationDataStream);
	}

	private void copyProtocolRequestSolicitationData(
			BCcProtocolRequestEO aSourceProtocolCarRequestEO,
			BCcProtocolRequestEO aTargetProtocolCarRequestEO) {

		BCnProtocolRequestType protocolRequestType = aSourceProtocolCarRequestEO.getProtocolRequestType();
		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestType)) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolRequestSolicitationEO originalProtocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aSourceProtocolCarRequestEO.getProtocolRequestId(),
				LockMode.NONE);
		BCcProtocolSolicitationEO originalProtocolSolicitationEO = originalProtocolRequestSolicitationEO.getProtocolSolicitation();
		if (originalProtocolSolicitationEO == null) {
			return;
		}

		BCcProtocolRequestSolicitationEO targetProtocolRequestSolicitationEO = protocolDAO.getProtocolRequestSolicitation(
				aTargetProtocolCarRequestEO.getProtocolRequestId(),
				LockMode.NONE);

		BCcProtocolSolicitationEO targetProtocolSolicitationEO = new BCcProtocolSolicitationEO();
		targetProtocolSolicitationEO.setMarketMandant(originalProtocolSolicitationEO.getMarketMandant());
		targetProtocolSolicitationEO.setDealer(originalProtocolSolicitationEO.getDealer());
		targetProtocolSolicitationEO.setDealerPerson(originalProtocolSolicitationEO.getDealerPerson());
		targetProtocolSolicitationEO.setGeneratedProtocolSolicitation(originalProtocolSolicitationEO.isGeneratedProtocolSolicitation());
		targetProtocolSolicitationEO.setOriginalProtocolSolicitation(originalProtocolSolicitationEO.getOriginalProtocolSolicitation());
		targetProtocolSolicitationEO.setProtocolSolicitationType(originalProtocolSolicitationEO.getProtocolSolicitationType());
		targetProtocolSolicitationEO.setScoringGroup(originalProtocolSolicitationEO.getScoringGroup());
		targetProtocolSolicitationEO.setPromoCode(originalProtocolSolicitationEO.getPromoCode());
		targetProtocolSolicitationEO.setProtocolBaseCondition(originalProtocolSolicitationEO.getProtocolBaseCondition());
		targetProtocolSolicitationEO.setProtocol(aTargetProtocolCarRequestEO.getProtocol());
		targetProtocolSolicitationEO.setCarPoolType(originalProtocolSolicitationEO.getCarPoolType());
		targetProtocolSolicitationEO.setReferenceDate(originalProtocolSolicitationEO.getReferenceDate());
		targetProtocolSolicitationEO.setForcedManualSolicitation(originalProtocolSolicitationEO.isForcedManualSolicitation());
		targetProtocolSolicitationEO.setManualSolicitation(originalProtocolSolicitationEO.isManualSolicitation());
		targetProtocolSolicitationEO.setExcludedFromAnalysis(originalProtocolSolicitationEO.isExcludedFromAnalysis());
		targetProtocolSolicitationEO.setScoringLevel(originalProtocolSolicitationEO.getScoringLevel());
		targetProtocolSolicitationEO.setStellantisFinancing(true);
		targetProtocolSolicitationEO.setExternalCarPoolTotalCount(originalProtocolSolicitationEO.getExternalCarPoolTotalCount());
		targetProtocolSolicitationEO.setProtocolFinancingType(aTargetProtocolCarRequestEO.getProtocol().getProtocolFinancingType());
		targetProtocolSolicitationEO.setComment(originalProtocolSolicitationEO.getComment());

		protocolDAO.insertProtocolSolicitation(targetProtocolSolicitationEO);
		targetProtocolRequestSolicitationEO.setProtocolSolicitation(targetProtocolSolicitationEO);
		targetProtocolRequestSolicitationEO.setCarPoolTotalCount(originalProtocolRequestSolicitationEO.getCarPoolTotalCount());
		targetProtocolRequestSolicitationEO.setOriginalCarPoolTotalCount(originalProtocolRequestSolicitationEO.getOriginalCarPoolTotalCount());
		targetProtocolRequestSolicitationEO.setOtherCarModelsCount(originalProtocolRequestSolicitationEO.getOtherCarModelsCount());
		targetProtocolRequestSolicitationEO.setOriginalOtherCarModelsCount(originalProtocolRequestSolicitationEO.getOriginalOtherCarModelsCount());

		originalProtocolSolicitationEO.getProtocolSolicitationCarPoolCollection()
				.forEach(aOriginalProtocolSolicitationCarPoolEO -> {
					BCcProtocolSolicitationCarPoolEO targetProtocolSolicitationCarPoolEO = new BCcProtocolSolicitationCarPoolEO();
					targetProtocolSolicitationCarPoolEO.setProtocolSolicitation(targetProtocolSolicitationEO);
					targetProtocolSolicitationCarPoolEO.setCarPoolType(aOriginalProtocolSolicitationCarPoolEO.getCarPoolType());
					targetProtocolSolicitationCarPoolEO.setCarSegment(aOriginalProtocolSolicitationCarPoolEO.getCarSegment());
					targetProtocolSolicitationCarPoolEO.setOtherCarBrands(aOriginalProtocolSolicitationCarPoolEO.isOtherCarBrands());
					targetProtocolSolicitationCarPoolEO.setCarBrand(aOriginalProtocolSolicitationCarPoolEO.getCarBrand());
					targetProtocolSolicitationCarPoolEO.setCarBrandName(aOriginalProtocolSolicitationCarPoolEO.getCarBrandName());
					targetProtocolSolicitationCarPoolEO.setTotal(aOriginalProtocolSolicitationCarPoolEO.isTotal());
					targetProtocolSolicitationCarPoolEO.setCarCount(aOriginalProtocolSolicitationCarPoolEO.getCarCount());
					protocolDAO.insertProtocolSolicitationCarPool(targetProtocolSolicitationCarPoolEO);
				});

		originalProtocolSolicitationEO.getProtocolSolicitationCarModelCollection().forEach(aOriginalProtocolSolicitationCarModelEO -> {

			BCcCarModelEO carModelEO = null;
			if (aOriginalProtocolSolicitationCarModelEO.getCarModel() != null) {
				carModelEO = aOriginalProtocolSolicitationCarModelEO.getCarModel();
			}
			else if (aOriginalProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel() != null) {
				carModelEO = aOriginalProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
			}
			else if (aOriginalProtocolSolicitationCarModelEO.getProtocolCarModel() != null) {
				carModelEO = aOriginalProtocolSolicitationCarModelEO.getProtocolCarModel().getProtocolBaseConditionCarModel().getCarModel();
			}

			BCcProtocolSolicitationCarModelEO targetProtocolSolicitationCarModelEO = new BCcProtocolSolicitationCarModelEO();
			targetProtocolSolicitationCarModelEO.setProtocolSolicitation(targetProtocolSolicitationEO);
			targetProtocolSolicitationCarModelEO.setProtocolCarModel(null);
			targetProtocolSolicitationCarModelEO.setProtocolBaseConditionCarModel(null);
			targetProtocolSolicitationCarModelEO.setCarModel(carModelEO);
			targetProtocolSolicitationCarModelEO.setOtherCarModels(aOriginalProtocolSolicitationCarModelEO.isOtherCarModels());
			targetProtocolSolicitationCarModelEO.setCurrentCarCount(null);
			targetProtocolSolicitationCarModelEO.setCurrentDiscount(null);
			targetProtocolSolicitationCarModelEO.setRequestedCarCount(aOriginalProtocolSolicitationCarModelEO.getRequestedCarCount());
			targetProtocolSolicitationCarModelEO.setRequestedDiscount(aOriginalProtocolSolicitationCarModelEO.getRequestedDiscount());
			targetProtocolSolicitationCarModelEO.setCarModelComment(aOriginalProtocolSolicitationCarModelEO.getCarModelComment());
		});

		originalProtocolSolicitationEO.getProtocolSolicitationDocumentCollection().forEach(aProtocolSolicitationDocumentEO -> {
			BCcProtocolSolicitationDocumentEO targetProtocolSolicitationDocumentEO = new BCcProtocolSolicitationDocumentEO();
			targetProtocolSolicitationDocumentEO.setProtocolSolicitation(targetProtocolSolicitationEO);
			targetProtocolSolicitationDocumentEO.setDocument(aProtocolSolicitationDocumentEO.getDocument());

			protocolDAO.insertProtocolSolicitationDocument(targetProtocolSolicitationDocumentEO);
		});

		originalProtocolSolicitationEO.getProtocolSolicitationScoringKpiValueCollection().forEach(aOriginalProtocolSolicitationScoringKpiValueEO -> {

			BCcProtocolSolicitationScoringKpiValueEO targetProtocolSolicitationScoringKpiValueEO = new BCcProtocolSolicitationScoringKpiValueEO();
			targetProtocolSolicitationScoringKpiValueEO.setProtocolSolicitation(targetProtocolSolicitationEO);
			targetProtocolSolicitationScoringKpiValueEO.setScoringKpiValue(aOriginalProtocolSolicitationScoringKpiValueEO.getScoringKpiValue());
			targetProtocolSolicitationScoringKpiValueEO.setVolume(aOriginalProtocolSolicitationScoringKpiValueEO.getVolume());

			protocolDAO.insertProtocolSolicitationScoringKpiValue(targetProtocolSolicitationScoringKpiValueEO);
		});

		protocolCoreService.updateProtocolRequestScoring(targetProtocolRequestSolicitationEO.getProtocolRequestId());

	}

}

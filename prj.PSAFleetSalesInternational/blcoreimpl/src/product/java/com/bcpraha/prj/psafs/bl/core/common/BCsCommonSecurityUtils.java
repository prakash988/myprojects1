package com.bcpraha.prj.psafs.bl.core.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolLeaserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCcMarketCondition;
import com.bcpraha.prj.psafs.bl.core.system.BCcMarketMandantCondition;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiConfidentialAwareEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCsCommonSecurityUtils}
 * </p>
 * <p>
 * Description: Common security utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 11:17:41
 */
public final class BCsCommonSecurityUtils {

	private static final Set<BCnUserRole> NO_DEALER_LIMITATION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.SUPERVISOR,
			BCnUserRole.SUPERVISOR_READONLY,
			BCnUserRole.SUPERVISOR_FA,
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			BCnUserRole.INTERNATIONAL_BACK_OFFICE,
			BCnUserRole.INTERNATIONAL_POA,
			BCnUserRole.INTERNATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.INTERNATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.INTERNATIONAL_MARKET_READ_ONLY,
			BCnUserRole.INTERNATIONAL_MARKET_MANDANT_READ_ONLY,
			BCnUserRole.INTERNATIONAL_MARKETING,
			BCnUserRole.INTERNATIONAL_USED_CAR_DIRECTOR,
			BCnUserRole.INTERNATIONAL_F2M_LEASER,
			BCnUserRole.INTERNATIONAL_B2B_RAC_FINANCE,
			BCnUserRole.INTERNATIONAL_B2B_SALES,
			BCnUserRole.INTERNATIONAL_RAC_SALES,
			BCnUserRole.INTERNATIONAL_LCV_DIRECTOR,
			BCnUserRole.INTERNATIONAL_BRAND_LEADER,
			BCnUserRole.NATIONAL_FA_POA,
			BCnUserRole.NATIONAL_BACK_OFFICE,
			BCnUserRole.NATIONAL_POA,
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			BCnUserRole.NATIONAL_READ_ONLY,
			BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE,
			BCnUserRole.NATIONAL_MARKETING,
			BCnUserRole.NATIONAL_F2M_LEASER,
			BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER,
			BCnUserRole.NATIONAL_F2M_CONTROLLER,
			BCnUserRole.NATIONAL_F2M_SALES,
			BCnUserRole.NATIONAL_USED_CAR_DIRECTOR,
			BCnUserRole.NATIONAL_B2B_DIRECTOR,
			BCnUserRole.NATIONAL_BRAND_DIRECTOR,
			BCnUserRole.NATIONAL_FINANCE_DIRECTOR,
			BCnUserRole.NATIONAL_MANAGING_DIRECTOR,
			BCnUserRole.NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING_LOCAL,
			BCnUserRole.NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING_REGIONAL,
			BCnUserRole.NATIONAL_PAYMENT_TERM_FINANCE_TREASURE_LOCAL,
			BCnUserRole.NATIONAL_PAYMENT_TERM_FINANCE_TREASURE_REGIONAL,
			BCnUserRole.NATIONAL_PAYMENT_TERM_FINANCE_CONTROLLING));

	private static final Set<BCnUserRole> ONLY_OWN_DEALER_USER_ROLE_SET = new HashSet<>(Collections.singletonList(BCnUserRole.DEALER));

	private static final Set<BCnUserRole> ONLY_OWN_CUSTOMER_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.MAIN_CUSTOMER_USER,
			BCnUserRole.CUSTOMER_USER));

	private static final Map<BCnUserRole, BCnCustomerCareType> CUSTOMER_CARE_WRITE_LIMITATION_MAP = Map.of(
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER, BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER, BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER, BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_ZONE_MANAGER, BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_F2M_LEASER, BCnCustomerCareType.DEALER);

	private static final Map<BCnUserRole, Set<BCnSalesAreaType>> SALES_AREA_WRITE_LIMITATION_MAP = Map.of(
			BCnUserRole.NATIONAL_F2M_LEASER, Set.of(BCnSalesAreaType.F2M));

	private static final Map<BCnUserRole, Set<BCnProtocolFinancingType>> PROTOCOL_FINANCING_TYPE_VIEW_LIMITATION_MAP = Map.of(
			BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER,
			Set.of(BCnProtocolFinancingType.F2M_PROTOCOL, BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL));

	private static final Map<BCnUserRole, Set<BCnProtocolFinancingType>> PROTOCOL_FINANCING_TYPE_WRITE_LIMITATION_MAP = Map.of(
			BCnUserRole.NATIONAL_F2M_LEASER,
			Set.of(BCnProtocolFinancingType.F2M_PROTOCOL, BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL));

	private static final Map<BCnUserRole, BCiProtocolLeaserCondition> PROTOCOL_LEASER_CONDITION_MAP = Map.of(
			BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE,
			new BCcProtocolLeaserCondition(Set.of(BCnCustomerLeaserType.CAPTIVE), Set.of(BCnProtocolState.ACTIVE)));

	//private static final Set<BCnUserRole> NO_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_LIMITATION_USER_ROLE_SET = Set.of(BCnUserRole.SUPERVISOR_FA,BCnUserRole.INTERNATIONAL_B2B_RAC_FINANCE);

	private static final Set<BCnUserRole> ONLY_OWN_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_USER_ROLE_SET = Set.of(
			BCnUserRole.NATIONAL_MANAGING_DIRECTOR,
			BCnUserRole.NATIONAL_FINANCE_DIRECTOR,
			BCnUserRole.NATIONAL_BRAND_DIRECTOR,
			BCnUserRole.NATIONAL_B2B_DIRECTOR,
			BCnUserRole.NATIONAL_USED_CAR_DIRECTOR,
			BCnUserRole.NATIONAL_F2M_SALES,
			BCnUserRole.NATIONAL_F2M_CONTROLLER);

	private static final Set<BCnUserRole> NO_CUSTOMER_PAYMENT_TERM_APPROVAL_LIMITATION_USER_ROLE_SET = Set.of(
			BCnUserRole.SUPERVISOR,
			BCnUserRole.SUPERVISOR_READONLY,
			BCnUserRole.INTERNATIONAL_BACK_OFFICE,
			BCnUserRole.INTERNATIONAL_POA,
			BCnUserRole.INTERNATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.INTERNATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_BACK_OFFICE,
			BCnUserRole.NATIONAL_POA,
			BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			BCnUserRole.NATIONAL_ZONE_MANAGER);

	/**
	 * Validates access to the given market dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMarketDependentEO Tested market dependent data
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateMarketDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMarketDependentEO aMarketDependentEO) {
		BCnSecurityAccessType securityAccessType = validateMarketDependentDataAccess(aSessionUser, aMarketDependentEO, false);
		checkSecurityAccessType(securityAccessType);
		return securityAccessType;
	}

	/**
	 * Validates access to the given market dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMarketDependentEO Tested market dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateMarketDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMarketDependentEO aMarketDependentEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveMarketDependentDataAccessType(aSessionUser, aMarketDependentEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the market dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aMarketDependentEO Tested market dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveMarketDependentDataAccessType(
			BCiSessionUser aSessionUser,
			BCiMarketDependentEO aMarketDependentEO,
			boolean aIsParent) {

		Map<BCcDataId, Set<BCcDataId>> marketMandantRestrictionMap = aSessionUser.getCurrentMarketMandantRestrictionMap();

		if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMarketId(), aMarketDependentEO.getMarketId())
				&& !marketMandantRestrictionMap.containsKey(aMarketDependentEO.getMarketId())) {
			return BCnSecurityAccessType.NONE;
		}
		else {
			return BCnSecurityAccessType.WRITABLE;
		}
	}

	/**
	 * Resolves market condition
	 *
	 * @param aSessionUser session user
	 * @param aDaoManager dao manager
	 * @param aExcludeInternationalMarket exclude international market
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @return market condition
	 */
	public static BCiMarketCondition resolveMarketCondition(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aExcludeInternationalMarket,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported) {

		BCiMarketMandantCondition marketMandantCondition = resolveMarketMandantCondition(
				aSessionUser,
				aDaoManager,
				null,
				aIsProtocolManagementSupported,
				aIsFinancialApprovalSupported,
				null,
				aExcludeInternationalMarket);
		return new BCcMarketCondition(marketMandantCondition.getMarketIdSet());
	}

	/**
	 * Validates access to the given market mandant dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMarketMandantDependentEO Tested market mandant dependent data
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateMarketMandantDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMarketMandantDependentEO aMarketMandantDependentEO) {
		BCnSecurityAccessType securityAccessType = validateMarketMandantDependentDataAccess(aSessionUser, aMarketMandantDependentEO, false);
		checkSecurityAccessType(securityAccessType);
		return securityAccessType;
	}

	/**
	 * Validates access to the given market dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMarketMandantDependentEO Tested market mandant dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateMarketMandantDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMarketMandantDependentEO aMarketMandantDependentEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveMarketMandantDependentDataAccessType(aSessionUser, aMarketMandantDependentEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the market dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aMarketDependentEO Tested market dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveMarketMandantDependentDataAccessType(
			BCiSessionUser aSessionUser,
			BCiMarketMandantDependentEO aMarketDependentEO,
			boolean aIsParent) {

		BCcDataId marketId = aSessionUser.getCurrentMarketId();
		BCcDataId mandantId = aSessionUser.getCurrentMandantId();

		if (mandantId != null) {
			if (BCsObjectUtils.objectsEqual(marketId, aMarketDependentEO.getMarketId())
					&& BCsObjectUtils.objectsEqual(mandantId, aMarketDependentEO.getMandantId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				return BCnSecurityAccessType.NONE;
			}
		}
		Map<BCcDataId, Set<BCcDataId>> marketMandantRestrictionMap = aSessionUser.getCurrentMarketMandantRestrictionMap();
		if (!marketMandantRestrictionMap.containsKey(aMarketDependentEO.getMarketId())) {
			return BCsObjectUtils.objectsEqual(marketId, aMarketDependentEO.getMarketId())
					? BCnSecurityAccessType.WRITABLE
					: BCnSecurityAccessType.NONE;
		}

		Set<BCcDataId> mandantIdSet = marketMandantRestrictionMap.get(aMarketDependentEO.getMarketId());
		if (mandantIdSet == null) {
			return BCnSecurityAccessType.WRITABLE;
		}

		return mandantIdSet.contains(aMarketDependentEO.getMandantId()) ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.NONE;
	}

	/**
	 * Resolves market mandant condition
	 *
	 * @param aSessionUser the session user
	 * @param aDaoManager dao manager
	 * @param aMandantType required mandant type
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aIsScoringToolSupported is scoring tool supported
	 * @param aExcludeInternationalMarket exclude international market from condition
	 * @return market mandant condition
	 */
	public static BCiMarketMandantCondition resolveMarketMandantCondition(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCnMandantType aMandantType,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported,
			boolean aExcludeInternationalMarket) {

		BCiSystemDAO systemDAO = aDaoManager.getSystemDAO();

		Set<BCcDataId> excludedMarketIdSet = new HashSet<>();
		if (aExcludeInternationalMarket) {
			BCcMarketEO marketEO = systemDAO.getInternationalMarket();
			excludedMarketIdSet.add(marketEO.getMarketId());
		}

		Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = new HashMap<>();
		if (aSessionUser.getCurrentMarketMandantRestrictionMap() != null) {
			aSessionUser.getCurrentMarketMandantRestrictionMap().entrySet().stream()
					.filter(e -> validateMarketCondition(
							aDaoManager,
							e.getKey(),
							aIsProtocolManagementSupported,
							aIsFinancialApprovalSupported,
							excludedMarketIdSet))
					.forEach((entry) -> {
						BCcDataId marketId = entry.getKey();
						Set<BCcDataId> mandantIdSet = resolveMandantIdConditionSet(
								aDaoManager,
								marketId,
								entry.getValue(),
								aMandantType,
								aIsProtocolManagementSupported,
								aIsFinancialApprovalSupported,
								aIsScoringToolSupported);

						if (mandantIdSet == null || !mandantIdSet.isEmpty()) {
							marketMandantIdMap.put(marketId, mandantIdSet);
						}

					});
		}

		BCcDataId currentMarketId = aSessionUser.getCurrentMarketId();
		BCcDataId currentMandantId = aSessionUser.getCurrentMandantId();
		boolean isCurrentMarketValid = validateMarketCondition(
				aDaoManager,
				currentMarketId,
				aIsProtocolManagementSupported,
				aIsFinancialApprovalSupported,
				excludedMarketIdSet);

		if (isCurrentMarketValid) {
			if (marketMandantIdMap.containsKey(currentMarketId)) {
				if (currentMandantId != null) {
					boolean isCurrentMandantValid = validateMarketMandantCondition(
							aDaoManager,
							currentMarketId,
							currentMandantId,
							aMandantType,
							aIsProtocolManagementSupported,
							aIsFinancialApprovalSupported,
							aIsScoringToolSupported);

					if (isCurrentMandantValid) {
						Set<BCcDataId> mandantIdSet = marketMandantIdMap.get(currentMarketId);
						if (mandantIdSet == null) {
							mandantIdSet = new HashSet<>();
							mandantIdSet.add(currentMandantId);
							marketMandantIdMap.put(currentMarketId, mandantIdSet);
						}
						else {
							mandantIdSet.add(currentMandantId);
						}
					}
				}
			}
			else {
				Set<BCcDataId> mandantIdSet;
				if (currentMandantId != null) {
					mandantIdSet = resolveMandantIdConditionSet(
							aDaoManager,
							currentMarketId,
							Set.of(currentMandantId),
							aMandantType,
							aIsProtocolManagementSupported,
							aIsFinancialApprovalSupported,
							aIsScoringToolSupported);
				}
				else {
					mandantIdSet = resolveMandantIdConditionSet(
							aDaoManager,
							currentMarketId,
							null,
							aMandantType,
							aIsProtocolManagementSupported,
							aIsFinancialApprovalSupported,
							aIsScoringToolSupported);
				}
				marketMandantIdMap.put(currentMarketId, mandantIdSet);
			}
		}

		return new BCcMarketMandantCondition(null, marketMandantIdMap);

	}

	private static boolean validateMarketCondition(
			BCiDaoManager aDaoManager,
			BCcDataId aMarketId,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Set<BCcDataId> aExcludedMarketIdSet) {

		if (aExcludedMarketIdSet.contains(aMarketId)) {
			return false;
		}

		if (aIsProtocolManagementSupported == null && aIsFinancialApprovalSupported == null) {
			return true;
		}

		BCiSystemDAO systemDAO = aDaoManager.getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		if (Boolean.TRUE.equals(aIsProtocolManagementSupported) && !marketEO.isProtocolManagementSupported()) {
			return false;
		}

		if (Boolean.TRUE.equals(aIsFinancialApprovalSupported) && !marketEO.isFinancialApprovalSupported()) {
			return false;
		}

		return true;

	}

	private static boolean validateMarketMandantCondition(
			BCiDaoManager aDaoManager,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnMandantType aMandantType,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported) {

		BCiSystemDAO systemDAO = aDaoManager.getSystemDAO();
		if (aMandantType != null) {
			BCcMandantEO mandantEO = systemDAO.getMandant(aMandantId);
			if (!BCsObjectUtils.objectsEqual(aMandantType, mandantEO.getMandant().getMandantType())) {
				return false;
			}
		}

		if (aIsProtocolManagementSupported != null || aIsFinancialApprovalSupported != null || aIsScoringToolSupported != null) {

			BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketId, aMandantId);

			if (aIsProtocolManagementSupported != null
					&& !BCsObjectUtils.objectsEqual(aIsProtocolManagementSupported, systemConfigurationEO.isProtocolManagementSupported())) {
				return false;
			}

			if (aIsFinancialApprovalSupported != null
					&& !BCsObjectUtils.objectsEqual(aIsFinancialApprovalSupported, systemConfigurationEO.isFinancialApprovalSupported())) {
				return false;
			}

			if (aIsScoringToolSupported != null
					&& !BCsObjectUtils.objectsEqual(aIsScoringToolSupported, systemConfigurationEO.isScoringToolSupported())) {
				return false;
			}
		}

		return true;
	}

	private static Set<BCcDataId> resolveMandantIdConditionSet(
			BCiDaoManager aDaoManager,
			BCcDataId aMarketId,
			Set<BCcDataId> aMandantIdSet,
			BCnMandantType aMandantType,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported) {

		if (aIsProtocolManagementSupported == null && aIsFinancialApprovalSupported == null && aMandantType == null) {
			return aMandantIdSet;
		}

		BCiSystemDAO systemDAO = aDaoManager.getSystemDAO();

		Stream<BCcDataId> mandantIdStream;
		if (aMandantIdSet == null) {
			BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
			mandantIdStream = marketEO.getMarketMandantCollection().stream().map(BCiMandantDependentEO::getMandantId);
		}
		else {
			mandantIdStream = aMandantIdSet.stream();
		}

		Set<BCcDataId> invalidMandantIdSet = new HashSet<>();
		Set<BCcDataId> validMandantIdSet = new HashSet<>();

		mandantIdStream.forEach(e -> {
			boolean isValidMarketValid = validateMarketMandantCondition(
					aDaoManager,
					aMarketId,
					e,
					aMandantType,
					aIsProtocolManagementSupported,
					aIsFinancialApprovalSupported,
					aIsScoringToolSupported);
			if (isValidMarketValid) {
				validMandantIdSet.add(e);
			}
			else {
				invalidMandantIdSet.add(e);
			}
		});

		if (!validMandantIdSet.isEmpty()) {
			if (invalidMandantIdSet.isEmpty() && aMandantIdSet == null) {
				return null;
			}
		}

		return validMandantIdSet;
	}

	/**
	 * Validates access to the given market dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aConfidentialAwareEO Tested confidential data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateConfidentialDataAccess(
			BCiSessionUser aSessionUser,
			BCiConfidentialAwareEO aConfidentialAwareEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveConfidentialDataAccessType(aSessionUser, aConfidentialAwareEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the market dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aConfidentialAwareEO Tested confidential data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveConfidentialDataAccessType(
			BCiSessionUser aSessionUser,
			BCiConfidentialAwareEO aConfidentialAwareEO,
			boolean aIsParent) {

		aConfidentialAwareEO.isConfidential();
		if (aConfidentialAwareEO.isConfidential() && !aSessionUser.isCurrentConfidentialDataAccessible()) {
			return BCnSecurityAccessType.NONE;
		}

		return BCnSecurityAccessType.WRITABLE;
	}

	/**
	 * Resolves is confidential value
	 *
	 * @param aSessionUser Session user
	 * @return is confidential value
	 */
	public static Boolean resolveIsConfidentialCondition(BCiSessionUser aSessionUser) {

		boolean currentConfidentialDataAccessible = aSessionUser.isCurrentConfidentialDataAccessible();
		if (!currentConfidentialDataAccessible) {
			return false;
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves available dealers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the identifier of the available dealers
	 */
	public static List<BCcDataId> resolveAvailableDealerIdList(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			return aSessionUser.getCurrentMainAndSubsidiaryDealerIdList() == null
					? null
					: Collections.unmodifiableList(aSessionUser.getCurrentMainAndSubsidiaryDealerIdList());
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return Collections.emptyList();
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * @param aSessionUser session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return financing type
	 */
	public static List<BCnProtocolState> resolveAvailableProtocolStateList(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(aSessionUser.getCurrentUserRole())) {
			return List.of(BCnProtocolState.ACTIVE, BCnProtocolState.EXPIRED);
		}

		return null;
	}

	/**
	 * @param aSessionUser session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return financing type
	 */
	public static List<BCnProtocolFinancingType> resolveAvailableProtocolFinancingTypeList(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		Set<BCnProtocolFinancingType> protocolFinancingTypeSet = PROTOCOL_FINANCING_TYPE_VIEW_LIMITATION_MAP.get(aSessionUser.getCurrentUserRole());
		if (protocolFinancingTypeSet == null) {
			return null;
		}
		return new ArrayList<>(protocolFinancingTypeSet);
	}

	/**
	 * @param aSessionUser session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return financing type
	 */
	public static BCiProtocolLeaserCondition resolveProtocolLeaserCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiProtocolLeaserCondition protocolLeaserCondition = PROTOCOL_LEASER_CONDITION_MAP.get(aSessionUser.getCurrentUserRole());
		return protocolLeaserCondition;
	}

	/**
	 * Resolves available dealers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the identifier of the available sales area types
	 */
	public static List<BCnSalesAreaType> resolveAvailableSalesAreaTypeList(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		if (aWriteableAccess) {
			Set<BCnSalesAreaType> salesAreaTypeSet = SALES_AREA_WRITE_LIMITATION_MAP.get(userRole);
			if (salesAreaTypeSet == null) {
				return null;
			}
			return new ArrayList<>(salesAreaTypeSet);
		}

		return null;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO) {
		BCnSecurityAccessType dealerAccessType = validateDealerAccess(aSessionUser, aDealerEO, false);
		checkSecurityAccessType(dealerAccessType);
		return dealerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aIsParent) {
		BCnSecurityAccessType marketMandantDependentDataAccessType = validateMarketMandantDependentDataAccess(aSessionUser, aDealerEO, true);
		BCnSecurityAccessType dealerAccessType = resolveDealerAccessType(aSessionUser, aDealerEO, aIsParent);

		dealerAccessType = resolveSecurityAccessType(dealerAccessType, marketMandantDependentDataAccessType);

		return dealerAccessType;
	}

	/**
	 * Resolves whether the dealer is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveDealerAccessType(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aIsParent) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return userRole.isReadOnlyUserRole() ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			boolean isInDealerGroup = aSessionUser.getCurrentMainAndSubsidiaryDealerIdList().stream()
					.anyMatch(e -> BCsObjectUtils.objectsEqual(aDealerEO.getDealerId(), e));
			if (isInDealerGroup) {
				return BCnSecurityAccessType.WRITABLE;
			}

		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return aIsParent ? BCnSecurityAccessType.IGNORE : BCnSecurityAccessType.NONE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}

		return BCnSecurityAccessType.NONE;
	}

	/**
	 * Resolves available customer care type
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess the writeable access flag
	 * @return protocol level
	 */
	public static BCnCustomerCareType resolveAvailableCustomerCareType(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		if (!aWriteableAccess) {
			return null;
		}
		BCnCustomerCareType customerCareType = CUSTOMER_CARE_WRITE_LIMITATION_MAP.get(aSessionUser.getCurrentUserRole());
		return customerCareType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aCustomerEO Tested dealer
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCustomerAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcCustomerEO aCustomerEO) {
		BCnSecurityAccessType customerAccessType = validateCustomerAccess(aSessionUser, aDaoManager, aCustomerEO, false);
		checkSecurityAccessType(customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aCustomerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateCustomerAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcCustomerEO aCustomerEO,
			boolean aIsParent) {
		BCnSecurityAccessType marketDependentDataAccess = validateMarketDependentDataAccess(aSessionUser, aCustomerEO, true);
		BCnSecurityAccessType internationalAccessType = resolveInternationalDataAccessType(aSessionUser, aCustomerEO);
		BCnSecurityAccessType customerAccessType = resolveCustomerAccessType(aSessionUser, aDaoManager, aCustomerEO, aIsParent);

		customerAccessType = resolveSecurityAccessType(marketDependentDataAccess, internationalAccessType, customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aCustomerRelationEO Tested customer relation EO
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCustomerSubsidiaryAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcCustomerRelationEO aCustomerRelationEO) {
		BCnSecurityAccessType customerAccessType = validateCustomerSubsidiaryAccess(aSessionUser, aDaoManager, aCustomerRelationEO, false);
		checkSecurityAccessType(customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aCustomerRelationEO Tested customer relation
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateCustomerSubsidiaryAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcCustomerRelationEO aCustomerRelationEO,
			boolean aIsParent) {

		BCnSecurityAccessType masterCustomerDataAccess = validateCustomerAccess(
				aSessionUser,
				aDaoManager,
				aCustomerRelationEO.getMasterCustomer(),
				aIsParent);
		BCnSecurityAccessType slaveCustomerDataAccess = validateCustomerAccess(
				aSessionUser,
				aDaoManager,
				aCustomerRelationEO.getMasterCustomer(),
				aIsParent);
		BCnSecurityAccessType customerRelationAccessType = BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY.equals(aCustomerRelationEO.getCustomerRelationKind())
				? BCnSecurityAccessType.WRITABLE
				: BCnSecurityAccessType.NONE;
		customerRelationAccessType = resolveSecurityAccessType(masterCustomerDataAccess, slaveCustomerDataAccess, customerRelationAccessType);
		return customerRelationAccessType;
	}

	/**
	 * Resolves whether the data are accessible
	 *
	 * @param aSessionUser session user
	 * @param aMarketDependentEO market dependant EO
	 * @return the security access type
	 */
	private static BCnSecurityAccessType resolveInternationalDataAccessType(
			BCiSessionUser aSessionUser,
			BCiMarketDependentEO aMarketDependentEO) {

		BCcMarketEO marketEO = aMarketDependentEO.getMarket();
		return BCsObjectUtils.objectsEqual(marketEO.isInternationalMarket(), aSessionUser.isCurrentMarketInternational())
				? BCnSecurityAccessType.WRITABLE
				: BCnSecurityAccessType.READ_ONLY;
	}

	/**
	 * Resolves whether the customer is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager The DAO manager
	 * @param aCustomerEO Tested customer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveCustomerAccessType(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcCustomerEO aCustomerEO,
			boolean aIsParent) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			Set<BCnProtocolFinancingType> viewProtocolFinancingTypeSet = PROTOCOL_FINANCING_TYPE_VIEW_LIMITATION_MAP.get(userRole);
			if (viewProtocolFinancingTypeSet != null) {
				boolean protocolExist = resolveProtocolExist(aSessionUser, aCustomerEO, null, viewProtocolFinancingTypeSet, null);
				if (!protocolExist) {
					return BCnSecurityAccessType.NONE;
				}
			}

			BCiProtocolLeaserCondition protocolLeaserCondition = PROTOCOL_LEASER_CONDITION_MAP.get(userRole);
			if (protocolLeaserCondition != null) {
				boolean protocolExist = resolveProtocolExist(
						aSessionUser,
						aCustomerEO,
						protocolLeaserCondition.getProtocolStateCollection(),
						null,
						protocolLeaserCondition.getLeaserTypeCollection());
				if (!protocolExist) {
					return BCnSecurityAccessType.NONE;
				}
			}

			BCnCustomerCareType customerCareType = CUSTOMER_CARE_WRITE_LIMITATION_MAP.get(userRole);
			if (customerCareType == null) {
				return userRole.isReadOnlyUserRole() ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
			}

			if (!customerCareType.equals(aCustomerEO.getCustomerCareType())) {
				return BCnSecurityAccessType.READ_ONLY;
			}

			if (BCnCustomerCareType.DEALER.equals(customerCareType) && !aIsParent) {
				Set<BCnSalesAreaType> salesAreaTypeSet = SALES_AREA_WRITE_LIMITATION_MAP.get(userRole);
				if (salesAreaTypeSet != null) {
					boolean salesAreaExist = aCustomerEO.getCustomerSalesAreaCollection().stream()
							.map(BCcCustomerSalesAreaEO::getFinalSalesArea)
							.filter(e -> salesAreaTypeSet.contains(e.getSalesAreaType()))
							.anyMatch(e -> BCnSecurityAccessType.WRITABLE.equals(resolveMarketMandantDependentDataAccessType(aSessionUser, e, false)));
					if (!salesAreaExist) {

						Set<BCnProtocolFinancingType> writeProtocolFinancingTypeSet = PROTOCOL_FINANCING_TYPE_WRITE_LIMITATION_MAP.get(userRole);
						if (writeProtocolFinancingTypeSet == null) {
							return BCnSecurityAccessType.READ_ONLY;
						}

						boolean protocolExist = resolveProtocolExist(aSessionUser, aCustomerEO, null, writeProtocolFinancingTypeSet, null);
						if (!protocolExist) {
							return BCnSecurityAccessType.READ_ONLY;
						}
					}
				}
			}

			return BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			BCiDealerDAO dealerDAO = aDaoManager.getDealerDAO();

			List<BCcDataId> dealerIdList = aSessionUser.getCurrentMainAndSubsidiaryDealerIdList();
			List<BCcDealerEO> dealerList = dealerIdList == null ? null : dealerIdList.stream()
					.map(e -> dealerDAO.getDealer(e, LockMode.NONE))
					.collect(Collectors.toList());

			boolean accessibleProtocolExist = resolveAccessibleProtocolForDealerExist(aCustomerEO, dealerList);
			if (accessibleProtocolExist) {
				return BCnSecurityAccessType.READ_ONLY;
			}

			if (aCustomerEO.getMasterCustomer() != null) {
				accessibleProtocolExist = resolveAccessibleProtocolForDealerExist(aCustomerEO.getMasterCustomer(), dealerList);
				if (accessibleProtocolExist) {
					return BCnSecurityAccessType.READ_ONLY;
				}
			}

			boolean slaveAccessibleProtocolExist = aCustomerEO.getSlaveCustomerCollection().stream()
					.anyMatch(e -> resolveAccessibleProtocolForDealerExist(e, dealerList));
			if (slaveAccessibleProtocolExist) {
				return BCnSecurityAccessType.READ_ONLY;
			}

			return BCnSecurityAccessType.NONE;
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			if (BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerId(), aSessionUser.getCurrentCustomerId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				return BCnSecurityAccessType.NONE;
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}

	}

	private static boolean resolveProtocolExist(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection) {

		boolean protocolExist = Stream.concat(
						Stream.of(aCustomerEO, aCustomerEO.getMasterCustomer())
								.filter(Objects::nonNull),
						aCustomerEO.getSlaveCustomerCollection().stream())
				.flatMap(e -> e.getProtocolCollection().stream())
				.anyMatch(e -> {
					if (aProtocolStateCollection != null) {
						if (!aProtocolStateCollection.contains(e.getProtocolState())) {
							return false;
						}
					}
					if (aProtocolFinancingTypeCollection != null) {
						if (!aProtocolFinancingTypeCollection.contains(e.getProtocolFinancingType())) {
							return false;
						}
					}

					BCnSecurityAccessType marketMandantDependentDataAccessType = resolveMarketMandantDependentDataAccessType(aSessionUser, e, false);
					if (BCnSecurityAccessType.NONE.equals(marketMandantDependentDataAccessType)) {
						return false;
					}

					if (aProtocolLeaserTypeCollection != null) {
						boolean protocolLeaserExists = resolveProtocolLeaserExist(e, aProtocolLeaserTypeCollection);

						if (!protocolLeaserExists) {
							return false;
						}
					}

					return true;
				});

		return protocolExist;
	}

	private static boolean resolveProtocolLeaserExist(
			BCcProtocolEO aProtocolEO,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection) {
		boolean protocolLeaserExists = aProtocolEO.getProtocolLeaserCollection().stream()
				.filter(e -> !e.isDeleted())
				.map(BCcProtocolLeaserEO::getCustomerLeaser)
				.map(BCcCustomerLeaserEO::getLeaserCustomer)
				.map(BCcCustomerEO::getLeaserType)
				.filter(Objects::nonNull)
				.anyMatch(aProtocolLeaserTypeCollection::contains);

		return protocolLeaserExists;
	}

	private static boolean resolveAccessibleProtocolForDealerExist(BCcCustomerEO aCustomerEO, List<BCcDealerEO> aDealerList) {
		if (aDealerList == null) {
			return false;
		}

		boolean isAccessible = aCustomerEO.getProtocolCollection().stream()
				.anyMatch(aProtocolEO -> {
					if (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(aProtocolEO.getProtocolDealerAccessType())) {
						return false;
					}

					boolean isMarketMandantValid = aDealerList.stream()
							.map(BCcDealerEO::getMarketMandant)
							.anyMatch(e -> BCsObjectUtils.objectsEqual(e, aProtocolEO.getMarketMandant()));
					if (!isMarketMandantValid) {
						return false;
					}

					if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS.equals(aProtocolEO.getProtocolDealerAccessType())) {
						return true;
					}

					boolean protocolIsAccessible = aProtocolEO.getProtocolDealerAccessCollection().stream()
							.filter(e -> !e.isDeleted() && e.isParticularDealer())
							.map(BCcProtocolDealerAccessEO::getDealer)
							.anyMatch(aDealerList::contains);

					return protocolIsAccessible;
				});
		return isAccessible;
	}

	/**
	 * Resolves if the user is eligible for customer payment term approval process
	 *
	 * @param aSessionUser session user
	 * @param aDaoManager dao manager
	 * @return is customer payment term approval is available for user
	 */
	public static boolean resolveIsCustomerPaymentTermApprovalAccessible(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (NO_CUSTOMER_PAYMENT_TERM_APPROVAL_LIMITATION_USER_ROLE_SET.contains(currentUserRole)) {
			return true;
		}

		BCiSystemDAO systemDAO = aDaoManager.getSystemDAO();
		BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = systemDAO.findPaymentTermApprovalAuthorizationGroup(
				currentUserRole);
		return paymentTermApprovalAuthorizationGroupEO != null;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermApprovalAuthorizationEO relation EO
	 * @param aDaoManager dao manager
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCustomerPaymentTermApprovalAuthorizationAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO,
			BCiDaoManager aDaoManager) {
		BCnSecurityAccessType customerAccessType = validateCustomerPaymentTermApprovalAuthorizationAccess(
				aSessionUser,
				aCustomerPaymentTermApprovalAuthorizationEO,
				aDaoManager,
				false);
		checkSecurityAccessType(customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermApprovalAuthorizationEO Tested relation
	 * @param aDaoManager dao manager
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateCustomerPaymentTermApprovalAuthorizationAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO,
			BCiDaoManager aDaoManager,
			boolean aIsParent) {

		BCnSecurityAccessType marketDependentDataAccess = validateMarketDependentDataAccess(
				aSessionUser,
				aCustomerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationRankingGroup().getCustomerPaymentTermApprovalItem().getCustomerPaymentTerm().getCustomer(),
				true);
		BCnSecurityAccessType customerPaymentTermApprovalAuthorizationAccessType = resolveCustomerPaymentTermApprovalAuthorizationAccessType(
				aSessionUser,
				aCustomerPaymentTermApprovalAuthorizationEO,
				aDaoManager,
				aIsParent);
		customerPaymentTermApprovalAuthorizationAccessType = resolveSecurityAccessType(
				marketDependentDataAccess,
				customerPaymentTermApprovalAuthorizationAccessType);
		return customerPaymentTermApprovalAuthorizationAccessType;
	}

	private static BCnSecurityAccessType resolveCustomerPaymentTermApprovalAuthorizationAccessType(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO,
			BCiDaoManager aDaoManager,
			boolean aIsParent) {

		boolean isCustomerPaymentTermApprovalAccessible = resolveIsCustomerPaymentTermApprovalAccessible(aSessionUser, aDaoManager);
		if (!isCustomerPaymentTermApprovalAccessible) {
			return BCnSecurityAccessType.NONE;
		}

		if (!BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(aCustomerPaymentTermApprovalAuthorizationEO.getAuthorizationState())) {
			return BCnSecurityAccessType.READ_ONLY;
		}

		BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO = aCustomerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationRankingGroup();
		if (!BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(customerPaymentTermApprovalAuthorizationRankingGroupEO.getAuthorizationState())) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalItem();
		if (!BCnCustomerPaymentTermApprovalState.RUNNING.equals(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState())) {
			return BCnSecurityAccessType.READ_ONLY;
		}

		BCcUserRoleDefinitionEO userRoleDefinitionEO = aCustomerPaymentTermApprovalAuthorizationEO.getPaymentTermApprovalAuthorizationGroup().getUserRoleDefinition();
		if (BCsObjectUtils.objectsEqual(userRoleDefinitionEO.getUserRole(), aSessionUser.getCurrentUserRole())) {
			return BCnSecurityAccessType.WRITABLE;
		}

		return BCnSecurityAccessType.READ_ONLY;

	}

	/**
	 * Resolves the customer protocol condition
	 *
	 * @param aSessionUser the session user
	 * @param aDaoManager the DAO manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the customer protocol condition
	 */
	public static BCiCustomerProtocolCondition resolveCustomerProtocolCondition(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aWriteableAccess) {

		List<BCcDataId> dealerIdList = resolveAvailableDealerIdList(aSessionUser, aDaoManager, aWriteableAccess);
		List<BCnProtocolFinancingType> protocolFinancingTypeList = resolveAvailableProtocolFinancingTypeList(
				aSessionUser,
				aWriteableAccess);
		BCiProtocolLeaserCondition protocolLeaserCondition = resolveProtocolLeaserCondition(
				aSessionUser,
				aWriteableAccess);

		if (dealerIdList == null && protocolFinancingTypeList == null && protocolLeaserCondition == null) {
			return null;
		}

		BCiMarketMandantCondition marketMandantCondition = resolveMarketMandantCondition(
				aSessionUser,
				aDaoManager,
				null,
				true,
				null,
				null,
				true);

		Set<BCnCustomerRelationType> customerRelationSet = null;
		if (protocolLeaserCondition != null && protocolLeaserCondition.getProtocolStateCollection() != null) {
			Collection<BCnProtocolState> protocolStateCollection = protocolLeaserCondition.getProtocolStateCollection();
			if (protocolStateCollection.size() == 1 && protocolStateCollection.contains(BCnProtocolState.ACTIVE)) {
				/* Performance optimization. We do not have check protocols of subsidiaries (BCnCustomerRelationType.MASTER - I know it looks strange,but it should be correct...) */
				customerRelationSet = Set.of(BCnCustomerRelationType.NONE, BCnCustomerRelationType.SLAVE);
			}
		}

		return new BCcCustomerProtocolCondition(
				marketMandantCondition,
				resolveIsConfidentialCondition(aSessionUser),
				customerRelationSet,
				protocolLeaserCondition == null ? null : protocolLeaserCondition.getProtocolStateCollection(),
				protocolFinancingTypeList,
				dealerIdList,
				protocolLeaserCondition == null ? null : protocolLeaserCondition.getLeaserTypeCollection());
	}

	/**
	 * Validates access to the given protocol for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aProtocolEO Tested protocol
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateProtocolAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcProtocolEO aProtocolEO) {
		BCnSecurityAccessType customerAccessType = validateProtocolAccess(aSessionUser, aDaoManager, aProtocolEO, false);
		checkSecurityAccessType(customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given protocol for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aProtocolEO Tested protocol
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateProtocolAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcProtocolEO aProtocolEO,
			boolean aIsParent) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		BCnSecurityAccessType marketDependentDataAccess = validateMarketMandantDependentDataAccess(aSessionUser, protocolTypeEO, true);
		BCnSecurityAccessType confidentialDataAccess = validateConfidentialDataAccess(aSessionUser, aProtocolEO, true);
		BCnSecurityAccessType customerAccess = validateCustomerAccess(aSessionUser, aDaoManager, aProtocolEO.getCustomer(), true);
		BCnSecurityAccessType protocolAccessType = resolveProtocolAccessType(aSessionUser, aProtocolEO, aIsParent);

		protocolAccessType = resolveSecurityAccessType(marketDependentDataAccess, confidentialDataAccess, customerAccess, protocolAccessType);
		return protocolAccessType;
	}

	/**
	 * Resolves whether the protocol is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolEO Tested protocol
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveProtocolAccessType(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			boolean aIsParent) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			Set<BCnProtocolFinancingType> protocolFinancingTypeSet = PROTOCOL_FINANCING_TYPE_VIEW_LIMITATION_MAP.get(userRole);
			BCnProtocolFinancingType protocolFinancingType = aProtocolEO.getProtocolFinancingType();
			if (protocolFinancingTypeSet != null) {
				if (!protocolFinancingTypeSet.contains(protocolFinancingType)) {
					return BCnSecurityAccessType.NONE;
				}
			}

			BCiProtocolLeaserCondition protocolLeaserCondition = PROTOCOL_LEASER_CONDITION_MAP.get(userRole);
			if (protocolLeaserCondition != null) {
				Collection<BCnProtocolState> protocolStateCollection = protocolLeaserCondition.getProtocolStateCollection();
				if (protocolStateCollection != null) {
					if (!protocolStateCollection.contains(aProtocolEO.getProtocolState())) {
						return BCnSecurityAccessType.NONE;
					}
				}

				Collection<BCnCustomerLeaserType> leaserTypeCollection = protocolLeaserCondition.getLeaserTypeCollection();
				if (leaserTypeCollection != null) {
					boolean protocolLeaserExists = resolveProtocolLeaserExist(aProtocolEO, leaserTypeCollection);
					if (!protocolLeaserExists) {
						return BCnSecurityAccessType.NONE;
					}
				}
			}

			BCnCustomerCareType customerCareType = CUSTOMER_CARE_WRITE_LIMITATION_MAP.get(userRole);
			if (customerCareType != null) {
				BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
				BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();

				if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
					return BCnProtocolLevel.NATIONAL.equals(protocolLevel) ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
				}
				else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
					BCnSecurityAccessType securityAccessType = BCnProtocolLevel.LOCAL.equals(protocolLevel)
							? BCnSecurityAccessType.WRITABLE
							: BCnSecurityAccessType.READ_ONLY;

					if (BCnSecurityAccessType.WRITABLE.equals(securityAccessType) && BCnUserRole.NATIONAL_F2M_LEASER.equals(userRole)) {
						if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(protocolFinancingType)) {
							return securityAccessType;
						}
						else {
							BCcSalesAreaEO salesArea = aProtocolEO.getSalesArea();
							if (salesArea == null || !BCnSalesAreaType.F2M.equals(salesArea.getSalesAreaType())) {
								return BCnSecurityAccessType.READ_ONLY;
							}

							if (BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(protocolFinancingType)) {
								return securityAccessType;
							}
							else if (BCnProtocolFinancingType.CASH_PROTOCOL.equals(protocolFinancingType)) {
								return aProtocolEO.getProtocolLeaserCollection().isEmpty() ? securityAccessType : BCnSecurityAccessType.READ_ONLY;
							}
							else {
								throw new IllegalStateException("Unknown protocol financing type [" + protocolFinancingType + "]!");
							}
						}
					}

					return securityAccessType;
				}
				else {
					return BCnSecurityAccessType.READ_ONLY;
				}
			}

			return userRole.isReadOnlyUserRole() ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			if (aIsParent) {
				return BCnSecurityAccessType.IGNORE;
			}

			/* Check the protocol state */
			if (!BCnProtocolState.ACTIVE.equals(aProtocolEO.getProtocolState())
					&& !BCnProtocolState.EXPIRED.equals(aProtocolEO.getProtocolState())) {
				return BCnSecurityAccessType.NONE;
			}

			/* Check the protocol dealer access type */
			BCnProtocolDealerAccessType protocolDealerAccessType = aProtocolEO.getProtocolDealerAccessType();
			if (BCnProtocolDealerAccessType.NOT_ACCESSIBLE.equals(protocolDealerAccessType)) {
				return BCnSecurityAccessType.NONE;
			}
			else if (BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(protocolDealerAccessType)) {
				List<BCcDataId> dealerIdList = aSessionUser.getCurrentMainAndSubsidiaryDealerIdList();

				Collection<BCcProtocolDealerAccessEO> protocolDealerAccessCollection = aProtocolEO.getProtocolDealerAccessCollection();
				boolean accessAllowed = protocolDealerAccessCollection.stream()
						.filter(e -> !e.isDeleted() && e.isParticularDealer())
						.map(BCcProtocolDealerAccessEO::getDealer)
						.map(BCcDealerEO::getDealerId)
						.anyMatch(dealerIdList::contains);

				return accessAllowed ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.NONE;
			}
			else {
				return BCnSecurityAccessType.READ_ONLY;
			}
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.NONE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves available protocol level for the user in the protocol request context
	 *
	 * @param aSessionUser the session user
	 * @return protocol level
	 */
	public static BCnProtocolLevel resolveAvailableProtocolRequestProtocolLevel(BCiSessionUser aSessionUser) {
		BCnCustomerCareType customerCareType = CUSTOMER_CARE_WRITE_LIMITATION_MAP.get(aSessionUser.getCurrentUserRole());
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			return BCnProtocolLevel.LOCAL;
		}
		return null;
	}

	/**
	 * @param aSessionUser session user
	 * @return available protocol request types
	 */
	public static List<BCnProtocolRequestType> resolveAvailableProtocolRequestTypeList(BCiSessionUser aSessionUser) {
//		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
//		if (BCnUserRole.NATIONAL_FA_POA.equals(currentUserRole)) {
//			return List.of(BCnProtocolRequestType.REQUEST_FOR_CANCELLATION);
//		}
		return null;
	}

	/**
	 * Validates access to the given protocol request for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aProtocolRequestEO Tested protocol request
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateProtocolRequestAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcProtocolRequestEO aProtocolRequestEO) {
		BCnSecurityAccessType protocolRequestAccessType = validateProtocolRequestAccess(aSessionUser, aDaoManager, aProtocolRequestEO, false);
		checkSecurityAccessType(protocolRequestAccessType);
		return protocolRequestAccessType;
	}

	/**
	 * Validates access to the given protocol request for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager the DAO manager
	 * @param aProtocolRequestEO Tested protocol request
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateProtocolRequestAccess(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCcProtocolRequestEO aProtocolRequestEO,
			boolean aIsParent) {

		BCnSecurityAccessType protocolAccessType = validateProtocolAccess(aSessionUser, aDaoManager, aProtocolRequestEO.getProtocol(), true);
		BCnSecurityAccessType protocolRequestAccessType = resolveProtocolRequestAccessType(aSessionUser, aProtocolRequestEO, aIsParent);

		protocolAccessType = resolveSecurityAccessType(protocolAccessType, protocolRequestAccessType);
		return protocolAccessType;
	}

	/**
	 * Resolves whether the protocol request is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestEO Tested protocol request
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveProtocolRequestAccessType(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			boolean aIsParent) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		List<BCnProtocolRequestType> protocolRequestTypeList = resolveAvailableProtocolRequestTypeList(aSessionUser);
		if (protocolRequestTypeList != null) {
			if (!protocolRequestTypeList.contains(aProtocolRequestEO.getProtocolRequestType())) {
				return BCnSecurityAccessType.NONE;
			}
		}

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {

			BCnCustomerCareType customerCareType = CUSTOMER_CARE_WRITE_LIMITATION_MAP.get(userRole);
			if (customerCareType != null) {
				BCcProtocolTypeEO protocolTypeEO = aProtocolRequestEO.getProtocol().getProtocolBaseCondition().getProtocolType();
				BCnProtocolLevel protocolLevelEO = protocolTypeEO.getProtocolLevel();

				if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
					return BCnProtocolLevel.NATIONAL.equals(protocolLevelEO) ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
				}
				else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
					return BCnProtocolLevel.LOCAL.equals(protocolLevelEO) ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.NONE;
				}
				return BCnSecurityAccessType.READ_ONLY;
			}

			return userRole.isReadOnlyUserRole() ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			/* Check the protocol dealer access type */
			BCcDealerEO dealerEO = aProtocolRequestEO.getDealer();
			if (dealerEO == null) {
				return BCnSecurityAccessType.NONE;
			}

			if (!BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestEO.getProtocolRequestType())) {
				return BCnSecurityAccessType.NONE;
			}

			if (aSessionUser.getCurrentMainAndSubsidiaryDealerIdList().contains(dealerEO.getDealerId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				return BCnSecurityAccessType.NONE;
			}
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.NONE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given financial approval for the user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEO Tested financial approval
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateFinancialApprovalAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO) {
		BCnSecurityAccessType protocolRequestAccessType = validateFinancialApprovalAccess(aSessionUser, aFinancialApprovalEO, false);
		checkSecurityAccessType(protocolRequestAccessType);
		return protocolRequestAccessType;
	}

	/**
	 * Validates access to the given financial approval for the user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEO Tested financial approval
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateFinancialApprovalAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			boolean aIsParent) {

		List<BCnSecurityAccessType> securityAccessTypeList = new ArrayList<>();
		/* HPTASK simon.kohout 29.07.2022 11:55 nkam - can not modify protocol, but he can be still part of the authorization groups... */
		if (aFinancialApprovalEO.getProfitabilityStudy() != null) {
			//	securityAccessTypeList.add(validateProtocolAccess(aSessionUser, aFinancialApprovalEO.getProfitabilityStudy().getProtocol(), true));
			securityAccessTypeList.add(validateMarketMandantDependentDataAccess(aSessionUser, aFinancialApprovalEO, true));
			//securityAccessTypeList.add(validateCustomerAccess(aSessionUser, aFinancialApprovalEO.getCustomer(), true));
		}
		else {
			if (aFinancialApprovalEO.getOriginType().isMigration() && aFinancialApprovalEO.getMarketMandant() == null) {
				securityAccessTypeList.add(validateMarketDependentDataAccess(aSessionUser, aFinancialApprovalEO, true));
			}
			else {
				securityAccessTypeList.add(validateMarketMandantDependentDataAccess(aSessionUser, aFinancialApprovalEO, true));
			}
			//securityAccessTypeList.add(validateCustomerAccess(aSessionUser, aFinancialApprovalEO.getCustomer(), true));
		}
		securityAccessTypeList.add(validateConfidentialDataAccess(aSessionUser, aFinancialApprovalEO, true));
		securityAccessTypeList.add(resolveFinancialApprovalAccessType(aSessionUser, aFinancialApprovalEO, false));

		BCnSecurityAccessType financialApprovalAccessType = resolveSecurityAccessType(securityAccessTypeList.toArray(new BCnSecurityAccessType[0]));
		return financialApprovalAccessType;
	}

	/**
	 * Resolves whether the financial approval is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEO Tested financial approval
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveFinancialApprovalAccessType(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			boolean aIsParent) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		BCnSecurityAccessType accessType;
		if (ONLY_OWN_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_USER_ROLE_SET.contains(currentUserRole)) {
			boolean isValidAuthorizationGroup = aFinancialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection().stream().flatMap(e -> e.getFinancialApprovalAuthorizationCollection().stream()).map(
							BCcFinancialApprovalAuthorizationEO::getFinancialApprovalAuthorizationGroup).map(BCcFinancialApprovalAuthorizationGroupEO::getUserRoleDefinition).map(
							BCcUserRoleDefinitionEO::getUserRole)
					.anyMatch(e -> BCsObjectUtils.objectsEqual(e, currentUserRole));

			accessType = isValidAuthorizationGroup ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.NONE;
		}
		else {
			accessType = BCnSecurityAccessType.WRITABLE;
		}

		if (BCnSecurityAccessType.WRITABLE.equals(accessType) && aFinancialApprovalEO.getOriginType().isMigration()) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		return accessType;
	}

	/**
	 * Resolves available dealers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the identifier of the available dealers
	 */
	public static List<BCcDataId> resolveAvailableFinancialApprovalAuthorizationGroupIdList(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

//		if (NO_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_LIMITATION_USER_ROLE_SET.contains(userRole) || !userRole.isFinancialApprovalUserRole()) {
//			return null;
//		}
		if (ONLY_OWN_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_USER_ROLE_SET.contains(userRole)) {
			BCiFinanceDAO financeDAO = aDaoManager.getFinanceDAO();
			List<BCcFinancialApprovalAuthorizationGroupEO> financialApprovalAuthorizationGroupList = financeDAO.getFinancialApprovalAuthorizationGroupList(
					null,
					null,
					BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP,
					null,
					userRole,
					null,
					null);

			/* HPTASK simon.kohout 29.08.2022 14:52 add to session/cache it */
			List<BCcDataId> financialApprovalAuthorizationGroupIdList = financialApprovalAuthorizationGroupList.stream().map(
					BCcFinancialApprovalAuthorizationGroupEO::getFinancialApprovalAuthorizationGroupId).collect(
					Collectors.toList());

			return financialApprovalAuthorizationGroupIdList;
		}
		return null;
//		else {
//			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
//		}

	}

	/**
	 * Validates access to the given email template configuration for the user
	 *
	 * @param aSessionUser Session user
	 * @param aEmailTemplateConfigurationEO Tested email template configuration
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateEmailTemplateConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO) {
		BCnSecurityAccessType protocolRequestAccessType = validateEmailTemplateConfigurationAccess(
				aSessionUser,
				aEmailTemplateConfigurationEO,
				false);
		checkSecurityAccessType(protocolRequestAccessType);
		return protocolRequestAccessType;
	}

	private static BCnSecurityAccessType validateEmailTemplateConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO,
			boolean aIsParent) {

		List<BCnSecurityAccessType> securityAccessTypeList = new ArrayList<>();
		if (aEmailTemplateConfigurationEO.getMarket() != null) {
			securityAccessTypeList.add(validateMarketDependentDataAccess(aSessionUser, aEmailTemplateConfigurationEO, true));
		}

		securityAccessTypeList.add(resolveEmailTemplateConfigurationAccess(aSessionUser, aEmailTemplateConfigurationEO, false));

		BCnSecurityAccessType financialApprovalAccessType = resolveSecurityAccessType(securityAccessTypeList.toArray(new BCnSecurityAccessType[0]));
		return financialApprovalAccessType;
	}

	private static BCnSecurityAccessType resolveEmailTemplateConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO,
			boolean aIsParent) {

		BCnEmailTemplateContext context = aEmailTemplateConfigurationEO.getEmailTemplateType().getContext();
		List<BCnEmailTemplateContext> contextList = resolveSupportedEmailTemplateContextList(aSessionUser, true);
		if (contextList.contains(context)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		contextList = resolveSupportedEmailTemplateContextList(aSessionUser, false);
		if (contextList.contains(context)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		return BCnSecurityAccessType.NONE;
	}

	/**
	 * @param aSessionUser session user
	 * @param aWriteableAccess writable access
	 * @return supported email template context list
	 */
	public static List<BCnEmailTemplateContext> resolveSupportedEmailTemplateContextList(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		List<BCnEmailTemplateContext> contextList = new ArrayList<>();
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isFinancialApprovalUserRole()) {
			contextList.add(BCnEmailTemplateContext.FINANCIAL_APPROVAL);
			if (aSessionUser.isCurrentConfidentialDataAccessible()) {
				contextList.add(BCnEmailTemplateContext.FINANCIAL_APPROVAL_CONFIDENTIAL);
			}
		}
		else {
			contextList.add(BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM);
			if (!aWriteableAccess) {
				contextList.add(BCnEmailTemplateContext.FINANCIAL_APPROVAL);
			}
		}
		return contextList;
	}

	/**
	 * @param aSessionUser session user
	 * @param aWriteableAccess writable access
	 * @return supported email notification event type list
	 */
	public static List<BCnEmailNotificationEventType> resolveSupportedEmailNotificationEventTypeList(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		List<BCnEmailNotificationEventType> emailNotificationEventTypeList = Arrays.asList(BCnEmailNotificationEventType.values());
		return emailNotificationEventTypeList;
	}

	/**
	 * Resolve the final security access type from all given types
	 *
	 * @param aSecurityAccessTypes Array of security access types
	 * @return the final security access type
	 */
	private static BCnSecurityAccessType resolveSecurityAccessType(BCnSecurityAccessType... aSecurityAccessTypes) {
		if ((aSecurityAccessTypes == null) || (aSecurityAccessTypes.length == 0)) {
			return BCnSecurityAccessType.NONE;
		}

		BCnSecurityAccessType result = BCnSecurityAccessType.IGNORE;
		for (BCnSecurityAccessType securityAccessType : aSecurityAccessTypes) {
			if (securityAccessType.compareTo(result) < 0) {
				result = securityAccessType;
			}
		}

		return result;
	}

	/**
	 * Checks the security access type
	 *
	 * @param aSecurityAccessType the security access type
	 */
	private static void checkSecurityAccessType(BCnSecurityAccessType aSecurityAccessType) {
		if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
	}

	private static final class BCcProtocolLeaserCondition implements BCiProtocolLeaserCondition {

		private final Collection<BCnCustomerLeaserType> leaserTypeCollection;
		private final Collection<BCnProtocolState> protocolStateCollection;

		private BCcProtocolLeaserCondition(
				Collection<BCnCustomerLeaserType> aLeaserTypeCollection,
				Collection<BCnProtocolState> aProtocolStateCollection) {
			leaserTypeCollection = aLeaserTypeCollection;
			protocolStateCollection = aProtocolStateCollection;
		}

		@Override
		public Collection<BCnCustomerLeaserType> getLeaserTypeCollection() {
			return leaserTypeCollection;
		}

		@Override
		public Collection<BCnProtocolState> getProtocolStateCollection() {
			return protocolStateCollection;
		}
	}

	private static final class BCcCustomerProtocolCondition implements BCiCustomerProtocolCondition {

		private final BCiMarketMandantCondition marketMandantCondition;
		private final Boolean isConfidential;
		private final Collection<BCnCustomerRelationType> customerRelationTypeCollection;
		private final Collection<BCnProtocolState> protocolStateCollection;
		private final Collection<BCnProtocolFinancingType> protocolFinancingTypeCollection;
		private final Collection<BCcDataId> dealerIdCollection;
		private final Collection<BCnCustomerLeaserType> leaserTypeCollection;

		private BCcCustomerProtocolCondition(
				BCiMarketMandantCondition aMarketMandantCondition,
				Boolean aIsConfidential,
				Collection<BCnCustomerRelationType> aCustomerRelationTypeCollection,
				Collection<BCnProtocolState> aProtocolStateCollection,
				Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
				Collection<BCcDataId> aDealerIdCollection,
				Collection<BCnCustomerLeaserType> aLeaserTypeCollection) {

			marketMandantCondition = aMarketMandantCondition;
			isConfidential = aIsConfidential;
			customerRelationTypeCollection = aCustomerRelationTypeCollection;
			protocolStateCollection = aProtocolStateCollection;
			protocolFinancingTypeCollection = aProtocolFinancingTypeCollection;
			dealerIdCollection = aDealerIdCollection;
			leaserTypeCollection = aLeaserTypeCollection;
		}

		@Override
		public BCiMarketMandantCondition getMarketMandantCondition() {
			return marketMandantCondition;
		}

		@Override
		public Boolean getIsConfidential() {
			return isConfidential;
		}

		@Override
		public Collection<BCnCustomerRelationType> getCustomerRelationTypeCollection() {
			return customerRelationTypeCollection;
		}

		@Override
		public Collection<BCnProtocolState> getProtocolStateCollection() {
			return protocolStateCollection;
		}

		@Override
		public Collection<BCnProtocolFinancingType> getProtocolFinancingTypeCollection() {
			return protocolFinancingTypeCollection;
		}

		@Override
		public Collection<BCcDataId> getDealerIdCollection() {
			return dealerIdCollection;
		}

		@Override
		public Collection<BCnCustomerLeaserType> getLeaserTypeCollection() {
			return leaserTypeCollection;
		}
	}

}

package com.bcpraha.prj.psafs.bl.core.bonus;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcBonusSecurityResolver}
 * </p>
 * <p>
 * Description: bonus security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:16 AM
 */
@Service
public class BCcBonusSecurityResolver extends BCcCommonSecurityResolver<BCnBonusSecurityAction> implements BCiBonusSecurityResolver {

	@Override
	public Class<BCnBonusSecurityAction> getSecurityActionClass() {
		return BCnBonusSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnBonusSecurityAction aSecurityAction) {
		if (BCnBonusSecurityAction.VIEW_BONUS_LIST.equals(aSecurityAction)) {
			return resolveBonusListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.EXPORT_BONUS_LIST.equals(aSecurityAction)) {
			return resolveBonusListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS.equals(aSecurityAction)) {
			return resolveBonusViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.CREATE_BONUS.equals(aSecurityAction)) {
			return resolveBonusCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.DELETE_BONUS.equals(aSecurityAction)) {
			return resolveBonusDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS_BASE_DATA.equals(aSecurityAction)) {
			return resolveBonusBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.MODIFY_BONUS_BASE_DATA.equals(aSecurityAction)) {
			return resolveBonusBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS_CUSTOMER_RECIPIENT_DATA.equals(aSecurityAction)) {
			return resolveBonusCustomerRecipientDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA.equals(aSecurityAction)) {
			return resolveBonusCustomerRecipientDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS_CONFIGURATION_DATA.equals(aSecurityAction)) {
			return resolveBonusConfigurationDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.MODIFY_BONUS_CONFIGURATION_DATA.equals(aSecurityAction)) {
			return resolveBonusConfigurationDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS_EXCLUSIONS_DATA.equals(aSecurityAction)) {
			return resolveBonusExclusionsDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.MODIFY_BONUS_EXCLUSIONS_DATA.equals(aSecurityAction)) {
			return resolveBonusExclusionsDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_DATA.equals(aSecurityAction)) {
			return resolveBonusPaymentDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBonusSecurityAction.MODIFY_BONUS_PAYMENT_DATA.equals(aSecurityAction)) {
			return resolveBonusPaymentDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnBonusSecurityAction aSecurityAction) {
		if (BCnBonusSecurityAction.VIEW_BONUS_LIST.equals(aSecurityAction)) {
			return resolveBonusListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnBonusSecurityAction.EXPORT_BONUS_LIST.equals(aSecurityAction)) {
			return resolveBonusListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnBonusSecurityAction.CREATE_BONUS.equals(aSecurityAction)) {
			return resolveBonusCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnBonusSecurityAction.UPDATE_BONUSES.equals(aSecurityAction)) {
			return resolveBonusesUpdatePermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveBonusListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBonusSecurityAction.VIEW_BONUS_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBonusSecurityAction.EXPORT_BONUS_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBonusSecurityAction.CREATE_BONUS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.DELETE_BONUS,
				aBonusId,
				null,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBonusEO bonusEO = resolveBonus(aBonusId);

		boolean isBonusExported = BCsCommonDaoUtils.isDataExported(bonusEO.getExternalBonusCollection());
		if (isBonusExported) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_BASE_DATA,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusBaseDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MODIFY_BONUS_BASE_DATA,
				aBonusId,
				null,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveGeneralMarketFieldPermissionLevel(aSessionUser, aBonusId);
		return BCnPermissionLevel.ENABLED.equals(permissionLevel) ? BCnPermissionLevel.DISABLED : permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aBonusId);
	}

	@Override
	public BCnPermissionLevel resolveBonusValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBonusId, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBonusBaseFieldsPermissionLevel(
				aSessionUser,
				aBonusId,
				aCustomerId,
				BCnBonusState.IN_PROCESS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBonusId, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBonusBaseFieldsPermissionLevel(
				aSessionUser,
				aBonusId,
				aCustomerId,
				BCnBonusState.IN_PROCESS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusRecipientTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBonusId, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBonusBaseFieldsPermissionLevel(
				aSessionUser,
				aBonusId,
				aCustomerId,
				BCnBonusState.IN_PROCESS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusReferenceDateTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBonusId, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBonusBaseFieldsPermissionLevel(
				aSessionUser,
				aBonusId,
				aCustomerId,
				BCnBonusState.IN_PROCESS);
		return permissionLevel;
	}

	/**
	 * Resolves general permission level for any bonus field
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @param aCustomerId The identifier of the customer
	 * @param aValidBonusStates Array of valid bonus states
	 * @return the general permission level for modification of any bonus field
	 */
	private BCnPermissionLevel resolveBonusBaseFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			BCnBonusState... aValidBonusStates) {

		BCnPermissionLevel permissionLevel;
		if (aBonusId != null) {
			permissionLevel = resolveBonusBaseDataModificationPermissionLevel(aSessionUser, aBonusId);
		}
		else if (aCustomerId != null) {
			permissionLevel = resolveBonusCreationPermissionLevel(aSessionUser, aCustomerId);
		}
		else {
			throw new IllegalArgumentException("Neither bonus nor customer is specified!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if ((aValidBonusStates != null) && (aValidBonusStates.length > 0)) {

			BCnBonusState currentBonusState;
			if (aBonusId == null) {
				currentBonusState = BCnBonusState.IN_PROCESS;
			}
			else {
				BCcBonusEO bonusEO = resolveBonus(aBonusId);
				currentBonusState = bonusEO.getBonusState();
			}

			boolean isValidState = Stream.of(aValidBonusStates).anyMatch(e -> BCsObjectUtils.objectsEqual(e, currentBonusState));
			if (!isValidState) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveBonusCustomerRecipientDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_CUSTOMER_RECIPIENT_DATA,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusCustomerRecipientDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA,
				aBonusId,
				Set.of(BCnBonusState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusTripartiteSalesInclusionTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {

		BCcBonusEO bonusEO = resolveBonus(aBonusId);
		if (!BCnBonusRecipientType.LEASER.equals(bonusEO.getBonusRecipientType())) {
			return BCnPermissionLevel.HIDDEN;
		}
		BCnPermissionLevel permissionLevel = resolveBonusCustomerRecipientDataModificationPermissionLevel(aSessionUser, aBonusId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusConfigurationDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_CONFIGURATION_DATA,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusConfigurationDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MODIFY_BONUS_CONFIGURATION_DATA,
				aBonusId,
				Set.of(BCnBonusState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusCalculationType aBonusCalculationType) {

		BCnPermissionLevel permissionLevel = resolveBonusConfigurationFieldPermissionLevel(
				aSessionUser,
				aBonusId,
				aBonusCalculationType,
				Set.of(BCnBonusType.RANGE, BCnBonusType.LUMP),
				Set.of(
						BCnBonusCalculationType.AMOUNT_PER_CAR,
						BCnBonusCalculationType.AMOUNT_PER_THRESHOLD,
						BCnBonusCalculationType.PRICE_PERCENTAGE,
						BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCurrentPaidVolumeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusConfigurationFieldPermissionLevel(
				aSessionUser,
				aBonusId,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePricePerCarFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusCalculationType aBonusCalculationType) {

		BCnPermissionLevel permissionLevel = resolveBonusConfigurationFieldPermissionLevel(
				aSessionUser,
				aBonusId,
				aBonusCalculationType,
				Set.of(BCnBonusType.VOLUME, BCnBonusType.RANGE),
				Set.of(BCnBonusCalculationType.PRICE_PERCENTAGE, BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE));

		return permissionLevel;
	}

	/**
	 * @param aSessionUser the session user
	 * @param aBonusId the bonus id
	 * @param aBonusCalculationType bonus calculation type
	 * @param aSupportedBonusTypeSet supported bonus type set
	 * @param aSupportedBonusCalculationTypeSet supported bonus calculation type set
	 * @return permission level
	 */
	private BCnPermissionLevel resolveBonusConfigurationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusCalculationType aBonusCalculationType,
			Set<BCnBonusType> aSupportedBonusTypeSet,
			Collection<BCnBonusCalculationType> aSupportedBonusCalculationTypeSet) {

		if (aBonusId == null) {
			throw new IllegalArgumentException("The bonus must be specified!");
		}

		BCcBonusEO bonusEO = resolveBonus(aBonusId);

		if (aSupportedBonusTypeSet != null && !aSupportedBonusTypeSet.isEmpty()) {
			BCnBonusType bonusType = bonusEO.getBonusType();
			if (!aSupportedBonusTypeSet.contains(bonusType)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aSupportedBonusCalculationTypeSet != null && !aSupportedBonusCalculationTypeSet.isEmpty()) {
			BCnBonusCalculationType bonusCalculationType =
					aBonusCalculationType != null ? aBonusCalculationType : bonusEO.getBonusCalculationType();
			if (bonusCalculationType == null || !aSupportedBonusCalculationTypeSet.contains(bonusCalculationType)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel = resolveBonusConfigurationDataModificationPermissionLevel(aSessionUser, bonusEO.getBonusId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusExclusionsDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_EXCLUSIONS_DATA,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusExclusionsDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MODIFY_BONUS_EXCLUSIONS_DATA,
				aBonusId,
				Set.of(BCnBonusState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusExclusionConditionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType) {

		BCnPermissionLevel permissionLevel = resolveBonusExclusionsDataModificationPermissionLevel(aSessionUser, aBonusId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcBonusEO bonusEO = resolveBonus(aBonusId);
		BCnBonusType bonusType = bonusEO.getBonusType();

		if (BCnBonusExclusionConditionType.UTILIZATION.equals(aBonusExclusionConditionType)) {
			if (BCnBonusType.RANGE.equals(bonusType)) {
				return BCnPermissionLevel.DISABLED;
			}
			return BCnPermissionLevel.ENABLED;
		}
		else if (BCnBonusExclusionConditionType.CUSTOMER.equals(aBonusExclusionConditionType)) {
			if (!BCnBonusRecipientType.LEASER.equals(bonusEO.getBonusRecipientType()) || bonusEO.getTripartiteSalesInclusionType() == null) {
				return BCnPermissionLevel.HIDDEN;
			}
			else {
				return BCnPermissionLevel.ENABLED;
			}
		}
		else if (BCnBonusExclusionConditionType.CUSTOMER_SUBSIDIARY.equals(aBonusExclusionConditionType)) {
			return BCnPermissionLevel.ENABLED;
		}
		else if (BCnBonusExclusionConditionType.LEASER.equals(aBonusExclusionConditionType)) {
			return BCnBonusRecipientType.LEASER.equals(bonusEO.getBonusRecipientType()) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
		}
		else if (BCnBonusExclusionConditionType.CAR_MODEL.equals(aBonusExclusionConditionType)) {
			if (BCnBonusType.RANGE.equals(bonusType) || BCnBonusType.LUMP.equals(bonusType)) {
				return BCnPermissionLevel.DISABLED;
			}
			return BCnPermissionLevel.ENABLED;
		}
		else {
			throw new IllegalStateException("Unsupported bonus exclusion condition type [" + aBonusExclusionConditionType + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_DATA,
				aBonusId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MODIFY_BONUS_PAYMENT_DATA,
				aBonusId,
				Set.of(BCnBonusState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusesUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBonusSecurityAction.UPDATE_BONUSES);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveBonusSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	private BCnPermissionLevel resolveBonusPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnBonusSecurityAction aSecurityAction,
			BCcDataId aBonusId,
			Set<BCnBonusState> aBonusStateSet,
			boolean aWriteableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBonusEO bonusEO = resolveBonus(aBonusId);
		permissionLevel = validateBonusAccess(aSessionUser, bonusEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aBonusStateSet != null && !aBonusStateSet.contains(bonusEO.getBonusState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_LIST,
				aCustomerId,
				aProtocolId,
				aBonusId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.EXPORT_BONUS_PAYMENT_LIST,
				aCustomerId,
				aProtocolId,
				aBonusId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentMarkingAsPaidPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MARK_BONUS_PAYMENT_AS_PAID,
				aCustomerId,
				aProtocolId,
				aBonusId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentMarkingAsUnpaidPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.MARK_BONUS_PAYMENT_AS_UNPAID,
				aCustomerId,
				aProtocolId,
				aBonusId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentExportSelectionPreparationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {
		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.PREPARE_BONUS_PAYMENT_EXPORT_SELECTION,
				aCustomerId,
				aProtocolId,
				aBonusId,
				true);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveBonusPaymentSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess
		);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentExportSelectionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_EXPORT_SELECTION_LIST,
				aCustomerId,
				aProtocolId,
				aBonusId,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusPaymentExportSelectionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.EXPORT_BONUS_PAYMENT_EXPORT_SELECTION_LIST,
				aCustomerId,
				aProtocolId,
				aBonusId,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGenerateBonusPaymentExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId) {

		BCnPermissionLevel permissionLevel = resolveBonusPaymentListPermissionLevel(
				aSessionUser,
				BCnBonusSecurityAction.GENERATE_BONUS_PAYMENT_EXPORT,
				aCustomerId,
				aProtocolId,
				aBonusId,
				true);

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveBonusPaymentExportSelectionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess
		);

		return generalMarketMandantSecurityCondition;
	}

	private BCnPermissionLevel resolveBonusPaymentListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnBonusSecurityAction aSecurityAction,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			boolean aWriteableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			if (aProtocolId != null || aBonusId != null) {
				throw new IllegalArgumentException(
						"Invalid bonus payment parameters. Only one parameter can be NOT NULL (either customerId or protocolId or bonusId)!");
			}

			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		if (aProtocolId != null) {
			if (aBonusId != null) {
				throw new IllegalArgumentException(
						"Invalid bonus payment parameters. Only one parameter can be NOT NULL (either customerId or protocolId or bonusId)!");
			}

			BCcProtocolEO protocolEO = resolveProtocol(aProtocolId);
			permissionLevel = validateProtocolAccess(aSessionUser, protocolEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		if (aBonusId != null) {
			BCcBonusEO bonusEO = resolveBonus(aBonusId);
			permissionLevel = validateBonusAccess(aSessionUser, bonusEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		return permissionLevel;
	}

	/**
	 * Validates whether the bonus is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aBonusEO Tested bonus
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateBonusAccess(BCiSessionUser aSessionUser, BCcBonusEO aBonusEO, boolean aWritableAccess) {
		/* HPTASK simon.kohout 28.07.2021 16:44 will be more complex - customer restrictions etc */

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aBonusEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves bonus according to the bonus identifier
	 *
	 * @param aBonusId Bonus identifier
	 * @return Bonus EO
	 */
	private BCcBonusEO resolveBonus(BCcDataId aBonusId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcBonusEO bonusEO = bonusDAO.getBonus(aBonusId, LockMode.NONE);

		return bonusEO;
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, getDaoManager(), aCustomerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customers according to the customers identifier
	 *
	 * @param aCustomerId Customer identifier
	 * @return customer eo
	 */
	private BCcCustomerEO resolveCustomer(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		return customerEO;
	}

	/**
	 * Validates whether the protocol is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolEO Tested protocol
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateProtocolAccess(
			BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO, boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateProtocolAccess(aSessionUser, getDaoManager(), aProtocolEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves protocol according to the protocol identifier
	 *
	 * @param aProtocolId Protocol identifier
	 * @return Protocol EO
	 */
	private BCcProtocolEO resolveProtocol(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		return protocolEO;
	}

}

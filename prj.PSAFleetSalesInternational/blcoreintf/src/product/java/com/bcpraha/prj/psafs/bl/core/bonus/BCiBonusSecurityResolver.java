package com.bcpraha.prj.psafs.bl.core.bonus;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiBonusSecurityResolver}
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
 * @date 7/2/2021 9:06 AM
 */
public interface BCiBonusSecurityResolver extends BCiCommonSecurityResolver<BCnBonusSecurityAction> {

	/* Bonus management */

	/**
	 * Resolves permission level for the bonus list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @return permission level for the bonus list viewing
	 */
	BCnPermissionLevel resolveBonusListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for the bonus list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @return permission level for the bonus list export
	 */
	BCnPermissionLevel resolveBonusListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for bonus viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus viewing
	 */
	BCnPermissionLevel resolveBonusViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @return permission level for bonus creation
	 */
	BCnPermissionLevel resolveBonusCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for bonus deletion
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus deletion
	 */
	BCnPermissionLevel resolveBonusDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus base data viewing
	 */
	BCnPermissionLevel resolveBonusBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus base data modification
	 */
	BCnPermissionLevel resolveBonusBaseDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus market field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @return permission level for bonus market field
	 */
	BCnPermissionLevel resolveBonusMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @return permission level for bonus mandant field
	 */
	BCnPermissionLevel resolveBonusMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for "valid since" field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for valid since field modification
	 */
	BCnPermissionLevel resolveBonusValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "valid until" field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel resolveBonusValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "bonus recipient type" field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for bonus recipient type field modification
	 */
	BCnPermissionLevel resolveBonusRecipientTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "reference date type" field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for reference date type field modification
	 */
	BCnPermissionLevel resolveBonusReferenceDateTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for bonus customer recipient data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus customer recipient data viewing
	 */
	BCnPermissionLevel resolveBonusCustomerRecipientDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus customer recipient data modification
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus customer recipient data modification
	 */
	BCnPermissionLevel resolveBonusCustomerRecipientDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for "bonus recipient type" field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @return permission level for bonus recipient type field modification
	 */
	BCnPermissionLevel resolveBonusTripartiteSalesInclusionTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus configuration data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus configuration data viewing
	 */
	BCnPermissionLevel resolveBonusConfigurationDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus configuration data modification
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus configuration data modification
	 */
	BCnPermissionLevel resolveBonusConfigurationDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @param aBonusCalculationType bonus calculation type
	 * @return permission level for bonus car model list viewing
	 */
	BCnPermissionLevel resolveBonusCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusCalculationType aBonusCalculationType);

	/**
	 * Resolves permission level for current paid volume field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @return permission level for current paid volume field
	 */
	BCnPermissionLevel resolveCurrentPaidVolumeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for price per car field
	 *
	 * @param aSessionUser the session user
	 * @param aBonusId Identifier of the bonus
	 * @param aBonusCalculationType bonus calculation type
	 * @return permission level for price per car field
	 */
	BCnPermissionLevel resolvePricePerCarFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId, BCnBonusCalculationType aBonusCalculationType);

	/**
	 * Resolves permission level for bonus exclusions data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus exclusions data viewing
	 */
	BCnPermissionLevel resolveBonusExclusionsDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus exclusions data modification
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus exclusions data modification
	 */
	BCnPermissionLevel resolveBonusExclusionsDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus exclusion condition
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @param aBonusExclusionConditionType Identifier of the customer
	 * @return permission level for the bonus exclusion condition
	 */
	BCnPermissionLevel resolveBonusExclusionConditionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBonusId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType);

	/**
	 * Resolves permission level for bonus payment viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus payment viewing
	 */
	BCnPermissionLevel resolveBonusPaymentDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for bonus payment modification
	 *
	 * @param aSessionUser Session user
	 * @param aBonusId The identifier of the bonus
	 * @return permission level for bonus payment modification
	 */
	BCnPermissionLevel resolveBonusPaymentDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * Resolves permission level for updating bonuses
	 *
	 * @param aSessionUser Session user
	 * @return permission level for updating bonuses
	 */
	BCnPermissionLevel resolveBonusesUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the bonus entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the bonus entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveBonusSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for the bonus payment list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @return permission level for the bonus payment list viewing
	 */
	BCnPermissionLevel resolveBonusPaymentListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @return permission level for the bonus payment list export
	 */
	BCnPermissionLevel resolveBonusPaymentListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment is paid changing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @return permission level for the bonus payment is paid changing
	 */
	BCnPermissionLevel resolveBonusPaymentMarkingAsPaidPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment is paid changing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @return permission level for the bonus payment is paid changing
	 */
	BCnPermissionLevel resolveBonusPaymentMarkingAsUnpaidPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment export selection - preparation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @return permission level for the bonus payment export selection - preparation
	 */
	BCnPermissionLevel resolveBonusPaymentExportSelectionPreparationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves the security condition for the bonus payment entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the bonus payment entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveBonusPaymentSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for the bonus payment export selection list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId the identifier of the protocol
	 * @param aBonusId the identifier of the bonus
	 * @return permission level for the bonus payment export selection list viewing
	 */
	BCnPermissionLevel resolveBonusPaymentExportSelectionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment export selection list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId the identifier of the protocol
	 * @param aBonusId the identifier of the bonus
	 * @return permission level for the bonus payment export selection list export
	 */
	BCnPermissionLevel resolveBonusPaymentExportSelectionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves permission level for the bonus payment export generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId the identifier of the protocol
	 * @param aBonusId the identifier of the bonus
	 * @return permission level for the bonus payment export generation
	 */
	BCnPermissionLevel resolveGenerateBonusPaymentExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * Resolves the security condition for the bonus payment export selection
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the bonus payment export selection
	 */
	BCiGeneralMarketMandantSecurityCondition resolveBonusPaymentExportSelectionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

}

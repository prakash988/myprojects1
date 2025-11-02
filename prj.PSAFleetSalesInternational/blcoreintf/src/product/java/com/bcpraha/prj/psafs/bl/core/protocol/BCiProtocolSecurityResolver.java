package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiProtocolSecurityResolver}
 * </p>
 * <p>
 * Description: protocol security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 5:35 PM
 */
public interface BCiProtocolSecurityResolver extends BCiCommonSecurityResolver<BCnProtocolSecurityAction> {

	/**
	 * Resolves permission level for promo code group types viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code group types viewing
	 */
	BCnPermissionLevel resolvePromoCodeGroupListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code group types exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code group types export
	 */
	BCnPermissionLevel resolvePromoCodeGroupListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code group viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeGroupId The identifier of the promo code group
	 * @return permission level for promo code group viewing
	 */
	BCnPermissionLevel resolvePromoCodeGroupViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId);

	/**
	 * Resolves permission level for promo code group creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code group creation
	 */
	BCnPermissionLevel resolvePromoCodeGroupCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code group modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeGroupId The identifier of the promo code group
	 * @return permission level for promo code group modification
	 */
	BCnPermissionLevel resolvePromoCodeGroupModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId);

	/**
	 * Resolves permission level for promo code group deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeGroupId The identifier of the promo code group
	 * @return permission level for promo code group deletion
	 */
	BCnPermissionLevel resolvePromoCodeGroupDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeGroupId);

	/**
	 * Resolves permission level for promo code types viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code types viewing
	 */
	BCnPermissionLevel resolvePromoCodeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code types exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code types export
	 */
	BCnPermissionLevel resolvePromoCodeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId The identifier of the promo code
	 * @return permission level for promo code viewing
	 */
	BCnPermissionLevel resolvePromoCodeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promo code creation
	 */
	BCnPermissionLevel resolvePromoCodeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promo code modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId The identifier of the promo code
	 * @return permission level for promo code modification
	 */
	BCnPermissionLevel resolvePromoCodeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId The identifier of the promo code
	 * @return permission level for promo code deletion
	 */
	BCnPermissionLevel resolvePromoCodeDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code market field
	 *
	 * @param aSessionUser the session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code market field
	 */
	BCnPermissionLevel resolvePromoCodeMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code mandant field
	 */
	BCnPermissionLevel resolvePromoCodeMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code field
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code field
	 */
	BCnPermissionLevel resolvePromoCodeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code valid since field
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code valid since field
	 */
	BCnPermissionLevel resolvePromoCodeValidSinceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code valid until field
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code valid until field
	 */
	BCnPermissionLevel resolvePromoCodeValidUntilFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves permission level for promo code sub sub channel list field
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId Identifier of the promo code
	 * @return permission level for promo code sub sub channel list field
	 */
	BCnPermissionLevel resolvePromoCodeSubSubChannelListFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoCodeId);

	/**
	 * Resolves the security condition for the promo code entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the promo code entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolvePromoCodeSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for sub sub channels viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sub sub channels viewing
	 */
	BCnPermissionLevel resolveSubSubChannelListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sub sub channels exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sub sub channels exporting
	 */
	BCnPermissionLevel resolveSubSubChannelListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sub sub channel viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId The identifier of the sub sub channel
	 * @return permission level for sub sub channel viewing
	 */
	BCnPermissionLevel resolveSubSubChannelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for sub sub channel creation
	 */
	BCnPermissionLevel resolveSubSubChannelCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for sub sub channel modification
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId The identifier of the sub sub channel
	 * @return permission level for sub sub channel modification
	 */
	BCnPermissionLevel resolveSubSubChannelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId The identifier of the sub sub channel
	 * @return permission level for sub sub channel deletion
	 */
	BCnPermissionLevel resolveSubSubChannelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel termination
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId The identifier of the sub sub channel
	 * @return permission level for sub sub channel termination
	 */
	BCnPermissionLevel resolveSubSubChannelTerminationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel market field
	 *
	 * @param aSessionUser the session user
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return permission level for sub sub channel market field
	 */
	BCnPermissionLevel resolveSubSubChannelMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel name field
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return permission level for sub sub channel name field
	 */
	BCnPermissionLevel resolveSubSubChannelNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel valid since field
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return permission level for sub sub channel valid since field
	 */
	BCnPermissionLevel resolveSubSubChannelValidSinceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for sub sub channel valid until field
	 *
	 * @param aSessionUser Session user
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return permission level for sub sub channel valid until field
	 */
	BCnPermissionLevel resolveSubSubChannelValidUntilFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSubSubChannelId);

	/**
	 * Resolves the security condition for the sub sub channel entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the sub sub channel entity
	 */
	BCiGeneralMarketSecurityCondition resolveSubSubChannelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for protocol accounting definition viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol accounting definition viewing
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol accounting definition exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol accounting definition export
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol accounting definition viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionId The identifier of the protocol accounting definition
	 * @return permission level for protocol accounting definition viewing
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition creation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoCodeId The identifier of the promo code
	 * @param aSubSubChannelId The identifier of the sub sub channel
	 * @return permission level for protocol accounting definition creation
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId);

	/**
	 * Resolves permission level for protocol accounting definition modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionId The identifier of the protocol accounting definition
	 * @return permission level for protocol accounting definition modification
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition deletion
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionId The identifier of the protocol accounting definition
	 * @return permission level for protocol accounting definition deletion
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition splitting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionId The identifier of the protocol accounting definition
	 * @return permission level for protocol accounting definition splitting
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionSplittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition termination
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAccountingDefinitionId The identifier of the protocol accounting definition
	 * @return permission level for protocol accounting definition splitting
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionTerminationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition data export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol accounting definition data export
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol accounting definition data export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol accounting definition data export
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol accounting definition data market field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolAccountingDefinitionId Identifier of the protocol accounting definition data
	 * @return permission level for protocol accounting definition data market field
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionDataMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves permission level for protocol accounting definition data mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolAccountingDefinitionId Identifier of the protocol accounting definition data
	 * @return permission level for protocol accounting definition data mandant field
	 */
	BCnPermissionLevel resolveProtocolAccountingDefinitionDataMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolAccountingDefinitionId);

	/**
	 * Resolves the security condition for the accounting definition
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol accounting definition
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolAccountingDefinitionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/**
	 * Resolves permission level for protocol types viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol types viewing
	 */
	BCnPermissionLevel resolveProtocolTypeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol types exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol types export
	 */
	BCnPermissionLevel resolveProtocolTypeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol type viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolTypeId The identifier of the protocol type
	 * @return permission level for protocol type viewing
	 */
	BCnPermissionLevel resolveProtocolTypeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol type creation
	 */
	BCnPermissionLevel resolveProtocolTypeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol type modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolTypeId The identifier of the protocol type
	 * @return permission level for protocol type modification
	 */
	BCnPermissionLevel resolveProtocolTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type deletion
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolTypeId The identifier of the protocol type
	 * @return permission level for protocol type deletion
	 */
	BCnPermissionLevel resolveProtocolTypeDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type market field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type market field
	 */
	BCnPermissionLevel resolveProtocolTypeMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type mandant field
	 */
	BCnPermissionLevel resolveProtocolTypeMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type protocolLevel field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type protocolLevel field
	 */
	BCnPermissionLevel resolveProtocolLevelFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type protocolSalesType field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type protocolSalesType field
	 */
	BCnPermissionLevel resolveProtocolSalesTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type protocolBuybackType field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type protocolBuybackType field
	 */
	BCnPermissionLevel resolveProtocolBuybackTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves permission level for protocol type behavior fields
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return permission level for protocol type behavior fields
	 */
	BCnPermissionLevel resolveProtocolBehaviorFieldsPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolTypeId);

	/**
	 * Resolves the security condition for the protocol type entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol type entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolTypeSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for protocol base conditions viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol base conditions viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol base conditions exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol base conditions export
	 */
	BCnPermissionLevel resolveProtocolBaseConditionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol base condition viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol base condition creation
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol base condition deletion
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition deletion
	 */
	BCnPermissionLevel resolveProtocolBaseConditionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition base data viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition base data modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition splitting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition splitting
	 */
	BCnPermissionLevel resolveProtocolBaseConditionSplittingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition data upload
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition data upload
	 */
	BCnPermissionLevel resolveProtocolBaseConditionDataUploadPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for generation of protocol base condition template
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol base condition template generation
	 */
	BCnPermissionLevel resolveProtocolBaseConditionTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for the protocol base condition data exporting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return permission level for the protocol base condition data export
	 */
	BCnPermissionLevel resolveProtocolBaseConditionDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition base downloading
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition base downloading
	 */
	BCnPermissionLevel resolveProtocolBaseConditionBaseDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for the protocol base condition state modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return permission level for the protocol base condition state modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for the protocol base condition update
	 *
	 * @param aSessionUser Session user
	 * @return permission level
	 */
	BCnPermissionLevel resolveProtocolBaseConditionsUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol base condition car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition car model list viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition car model list export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol base condition car model list export
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition car model data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol base condition car model list data modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition car model default discount modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for protocol base condition car model default discount  modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol base condition car model default dealer rest margin modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for protocol base condition car model default dealer rest margin  modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDealerRestMarginModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol base condition car model default dealer rest margin amount modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for protocol base condition car model default dealer rest margin amount modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol base condition car model adding
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition car model adding
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition car model removing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for protocol base condition car model removing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for the protocol base condition car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for the car model list viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for protocol base condition car model version list export
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelVersionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aTransactionId Identifier of the transaction
	 * @return permission level for default protocol base condition car model version modification
	 */
	BCnPermissionLevel resolveDefaultProtocolBaseConditionCarModelVersionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/* Protocol base condition option */

	/**
	 * Resolves permission level for protocol base condition options viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition options viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionOptionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition options exporting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol base condition options export
	 */
	BCnPermissionLevel resolveProtocolBaseConditionOptionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition option viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionOptionId The identifier of the protocol base condition option
	 * @return permission level for protocol base condition option viewing
	 */
	BCnPermissionLevel resolveProtocolBaseConditionOptionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionOptionId);

	/**
	 * Resolves permission level for protocol base condition option modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionOptionId The identifier of the protocol base condition option
	 * @return permission level for protocol base condition option modification
	 */
	BCnPermissionLevel resolveProtocolBaseConditionOptionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionOptionId);

	/**
	 * Resolves permission level for protocol base condition market field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol base condition market field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol base condition mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol base condition mandant field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol type field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for protocol type field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for valid since field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol  base condition
	 * @return permission level for valid since field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for valid until field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol  base condition
	 * @return permission level for valid until field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for car model set field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for car model set field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for default discount type field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for default discount type field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionDefaultDiscountTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for promo codes field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for promo codes field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionPromoCodesFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for leasers field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for leasers field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionLeaserListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for toc field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for toc field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionTcoFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for CCB code field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for CCB code field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionCcbFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for CCB code field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for CCB code field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionScoringLevelFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for CCB code field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return permission level for CCB code field
	 */
	BCnPermissionLevel resolveProtocolBaseConditionScoringGroupNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves the security condition for the protocol base condition
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol base condition
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolBaseConditionSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Protocol mass operation */

	/**
	 * Resolves permission level for protocol mass operation list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol mass operation executing
	 */
	BCnPermissionLevel resolveProtocolMassOperationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol mass operation list export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol mass list operation export
	 */
	BCnPermissionLevel resolveProtocolMassOperationListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves protocol mass modification viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass modification viewing permission level
	 */
	BCnPermissionLevel resolveProtocolMassOperationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification modification permission level
	 */
	BCnPermissionLevel resolveProtocolMassOperationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass creation data export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol accounting definition data export
	 */
	BCnPermissionLevel resolveProtocolMassCreationDataImportTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol mass creation data export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol mass creation data export
	 */
	BCnPermissionLevel resolveProtocolMassCreationDataImportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol mass creation for customer creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aAllCustomerMandatoryFieldsFilledResolver the mandatory fields flag resolver
	 * @return permission level for protocol mass creation for customer creation
	 */
	BCnPermissionLevel resolveProtocolMassCreationForCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Function<BCcDataId, Boolean> aAllCustomerMandatoryFieldsFilledResolver);

	/**
	 * Resolves permission level for protocol mass creation for customer definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId Identifier of the protocol mass operation
	 * @return permission level for protocol mass creation for customer definition data viewing
	 */
	BCnPermissionLevel resolveProtocolMassCreationForCustomerDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass creation for customer definition modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId Identifier of the protocol mass operation
	 * @return permission level for protocol mass creation for customer definition modification
	 */
	BCnPermissionLevel resolveProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves the general security condition for the customer protocol mass creation entities
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer protocol mass creation entities
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolMassCreationPermissionLevelSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/**
	 * Resolves protocol mass creation data consistency state calculation permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass creation data consistency state calculation permission level
	 */
	BCnPermissionLevel resolveProtocolMassCreationDataConsistencyStateCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass creation execution permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass creation execution permission level
	 */
	BCnPermissionLevel resolveProtocolMassCreationExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return permission level for protocol mass operation deletion
	 */
	BCnPermissionLevel resolveProtocolMassOperationDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass operation rejecting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for protocol mass operation rejecting
	 */
	BCnPermissionLevel resolveProtocolMassOperationRejectingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass operation executing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for protocol mass operation executing
	 */
	BCnPermissionLevel resolveProtocolMassOperationExecutionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for the protocol mass operations execution
	 *
	 * @param aSessionUser Session user
	 * @return permission level
	 */
	BCnPermissionLevel resolveProtocolMassOperationsExecutionPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol mass operation marking ready for execution
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @param aIncludeProcessRunningState Indicates whether the process running state is included in the validation
	 * @return permission level for marking ready for execution
	 */
	BCnPermissionLevel resolveProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			boolean aIncludeProcessRunningState);

	/**
	 * Resolves permission level for protocol mass operation unmarking ready for execution
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for unmarking ready for execution
	 */
	BCnPermissionLevel resolveProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser Session user
	 * @return permission level for protocol mass operations update
	 */
	BCnPermissionLevel resolveProtocolMassOperationsUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for scheduled protocol mass operation execution cancelling
	 */
	BCnPermissionLevel resolveScheduledProtocolMassOperationExecutionCancellingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol creation descriptor viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol creation descriptor viewing
	 */
	BCnPermissionLevel resolveProtocolCreationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId, BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol creation descriptor exporting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition
	 * @return permission level for protocol creation descriptor export
	 */
	BCnPermissionLevel resolveProtocolCreationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Resolves permission level for protocol mass operation document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for protocol mass operation document downloading
	 */
	BCnPermissionLevel resolveProtocolMassOperationDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass operation descriptor list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for protocol mass operation descriptor list viewing
	 */
	BCnPermissionLevel resolveProtocolOperationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aProtocolBaseConditionId, BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves permission level for protocol mass operation descriptor list export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolMassOperationId The identifier of the protocol mass operation
	 * @return permission level for protocol mass operation descriptor list export
	 */
	BCnPermissionLevel resolveProtocolOperationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves the security condition for the protocol operation descriptor entity
	 *
	 * @param aSessionUser session user
	 * @param aWriteableAccess indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol operation descriptor entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolOperationDescriptorSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Protocol Mass Modification */

	/**
	 * Resolves protocol mass modification creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolBaseConditionId the protocol base condition id
	 * @return protocol mass modification creation permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification protocol update valid since field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationProtocolUpdateValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification add leasers valid since field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationAddLeasersValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification add leasers valid until field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationAddLeasersValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification add leasers leaser list field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationAddLeasersLeaserListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification protocol validity update valid until field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationProtocolValidityUpdateValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification internal comment viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification internal comment view permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationInternalCommentViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification internal comment modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification internal comment modification permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationInternalCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification modification permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationDataConsistencyStateCalculationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification execution permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId the protocol mass operation id
	 * @return protocol mass modification execution permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/* Protocol Modification Descriptor */

	/**
	 * Resolves Protocol modification descriptor list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return Protocol modification descriptor list viewing permission level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol modification descriptor list export permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol modification descriptor list export permission level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol modification descriptor selection modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol modification descriptor selection modification permission level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorSelectionModification(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol modification descriptor creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol modification descriptor creation permission level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorsCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol modification descriptor deletion permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol modification descriptor deletion permission level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorsDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/* Protocol mass modification car model */

	/**
	 * Resolves protocol mass modification car model list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass modification car model list viewing permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification car model list export permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass modification car model list export permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification car model modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass modification car model modification permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass modification car model update rule field permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model update rule field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelUpdateRuleModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves protocol mass modification discount basis type field permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification discount basis type field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountBasisTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves protocol mass modification discount field permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification discount field permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves protocol mass modification car model discount reference viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model discount reference list permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves protocol mass modification car model discount reference modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model discount reference modification permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves protocol mass modification car model discount reference list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model discount reference list viewing permission level
	 */
	BCnPermissionLevel resolveProtocolMassModificationCarModelDiscountReferenceListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves Protocol Modification Descriptor Car Model List Viewing Permission Level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return Protocol Modification Descriptor Car Model List Viewing Permission Level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId,
			BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves Protocol Modification Descriptor Car Model List Export Permission Level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @return Protocol Modification Descriptor Car Model List Export Permission Level
	 */
	BCnPermissionLevel resolveProtocolModificationDescriptorCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolModificationDescriptorId);

	/* Scoring Kpi Value */

	/**
	 * Resolves the ScoringKpiValue List viewing permissionLevel
	 *
	 * @param aSessionUser session user
	 * @return permission level for scoring kpi value  List view
	 */
	BCnPermissionLevel resolveScoringKpiValueListViewingPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves the ScoringKpiValue List viewing permissionLevel
	 *
	 * @param aSessionUser session user
	 * @return permission level for scoring kpi value list export
	 */
	BCnPermissionLevel resolveScoringKpiValueListExportPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves the ScoringKpiValue viewing permissionLevel
	 *
	 * @param aSessionUser session user
	 * @param aScoringKpiValueId, Identifier of Scoring Kpi
	 * @return permission level for scoring kpi value view
	 */
	BCnPermissionLevel resolveScoringKpiValueViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringKpiValueId);

	/**
	 * Resolves the ScoringKpiValue creation permissionLevel
	 *
	 * @param aSessionUser session user
	 * @return permission level for scoring kpi value creation
	 */
	BCnPermissionLevel resolveScoringKpiValueCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the ScoringKpiValue modification permissionLevel
	 *
	 * @param aSessionUser session user
	 * @param aScoringKpiValueId, Identifier of Scoring Kpi
	 * @return permission level for scoring kpi value modification
	 */
	BCnPermissionLevel resolveScoringKpiValueModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringKpiValueId);

	/**
	 * Resolves the ScoringKpiValue viewing permissionLevel
	 *
	 * @param aSessionUser session user
	 * @param aScoringKpiValueId, Identifier of Scoring Kpi
	 * @return permission level for scoring kpi value deletion
	 */
	BCnPermissionLevel resolveScoringKpiValueDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringKpiValueId);

	/**
	 * Resolves permission level for scoring group market field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringKpiValueId The identifier of the scoring Kpi
	 * @return permission level for scoring group market field
	 */
	BCnPermissionLevel resolveScoringKpiValueMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringKpiValueId);

	/**
	 * Resolves the security condition for the scoring kpi value entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the scoring kpi value entity
	 */
	BCiGeneralMarketSecurityCondition resolveScoringKpiValueSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Scoring group */

	/**
	 * Resolves permission level for scoring groups viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for scoring groups viewing
	 */
	BCnPermissionLevel resolveScoringGroupListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for scoring groups exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for scoring groups export
	 */
	BCnPermissionLevel resolveScoringGroupListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for scoring group viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group viewing
	 */
	BCnPermissionLevel resolveScoringGroupViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for scoring group creation
	 */
	BCnPermissionLevel resolveScoringGroupCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for scoring group deletion
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group deletion
	 */
	BCnPermissionLevel resolveScoringGroupDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group base data viewing
	 */
	BCnPermissionLevel resolveScoringGroupBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group base data modification
	 */
	BCnPermissionLevel resolveScoringGroupBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group state modification
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group state modification
	 */
	BCnPermissionLevel resolveScoringGroupStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group update
	 *
	 * @param aSessionUser Session user
	 * @return permission level for scoring group update
	 */
	BCnPermissionLevel resolveScoringGroupsUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for scoring group history data view
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId identifier of the scoring group
	 * @return permission level for scoring group history data view
	 */
	BCnPermissionLevel resolveScoringGroupHistoryDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group market field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group market field
	 */
	BCnPermissionLevel resolveScoringGroupMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group mandant field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group mandant field
	 */
	BCnPermissionLevel resolveScoringGroupMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group mandant field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group mandant field
	 */
	BCnPermissionLevel resolveScoringGroupValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group mandant field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group mandant field
	 */
	BCnPermissionLevel resolveScoringGroupValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group mandant field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group mandant field
	 */
	BCnPermissionLevel resolveScoringGroupProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group mandant field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group mandant field
	 */
	BCnPermissionLevel resolveScoringGroupCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group "isAutomaticScoringAllowed" field
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for "isAutomaticScoringAllowed" field
	 */
	BCnPermissionLevel resolveScoringGroupIsAutomaticScoringAllowedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId The identifier of the scoring group
	 * @return permission level for scoring group car model list viewing
	 */
	BCnPermissionLevel resolveScoringGroupCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group car model list export
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId Identifier of the scoring group
	 * @return permission level for scoring group car model list export
	 */
	BCnPermissionLevel resolveScoringGroupCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves the security condition for the scoring group
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the scoring group
	 */
	BCiGeneralMarketMandantSecurityCondition resolveScoringGroupSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Scoring group change request */

	/**
	 * Resolves permission level for scoring group change request viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupChangeRequestId The identifier of the scoring group change request
	 * @return permission level for scoring group change request viewing
	 */
	BCnPermissionLevel resolveScoringGroupChangeRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId);

	/**
	 * Resolves permission level for scoring group change request creation
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId the scoring group id
	 * @return permission level for scoring group change request creation
	 */
	BCnPermissionLevel resolveScoringGroupChangeRequestCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for scoring group change request execution
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupChangeRequestId The identifier of the scoring group change request
	 * @return permission level for scoring group change request execution
	 */
	BCnPermissionLevel resolveScoringGroupChangeRequestExecutionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId);

	/**
	 * Resolves permission level for scoring group change request cancellation
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupChangeRequestId The identifier of the scoring group change request
	 * @return permission level for scoring group change request cancellation
	 */
	BCnPermissionLevel resolveScoringGroupChangeRequestCancellationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aScoringGroupChangeRequestId Identifier of the scoring group change request
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the modification of the discount field of the scoring group change request car model
	 */
	BCnPermissionLevel resolveScoringGroupChangeRequestCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aCarModelId);

	/* Protocol authorization */

	/**
	 * Resolves permission level for protocol authorization data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @return permission level for protocol authorization data viewing
	 */
	BCnPermissionLevel resolveProtocolAuthorizationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnProtocolAuthorizationType aProtocolAuthorizationType);

	/**
	 * Resolves permission level for protocol authorization data export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization data export
	 */
	BCnPermissionLevel resolveProtocolAuthorizationDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves permission level for protocol authorization data import
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization data import
	 */
	BCnPermissionLevel resolveProtocolAuthorizationDataImportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves permission level for protocol authorization car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization car model list viewing
	 */
	BCnPermissionLevel resolveProtocolAuthorizationCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves permission level for protocol authorization car model list export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization car model list export
	 */
	BCnPermissionLevel resolveProtocolAuthorizationCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves permission level for protocol authorization restriction viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction viewing
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction modification
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction field - car model code
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction field - car model code
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarModelCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction field - car model name
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction field - car model name
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarModelNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction field - car line name
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction field - car line name
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarLineNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction field - car utilization
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction field - car utilization
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionCarUtilizationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction history list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @return permission level for protocol authorization restriction history list viewing
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionHistoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization restriction history list export
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization discount
	 * @return permission level for protocol authorization restriction history list export
	 */
	BCnPermissionLevel resolveProtocolAuthorizationRestrictionHistoryListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves permission level for protocol authorization inconsistency list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol authorization inconsistency list viewing
	 */
	BCnPermissionLevel resolveProtocolAuthorizationInconsistencyListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol authorization inconsistency list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol authorization inconsistency list export
	 */
	BCnPermissionLevel resolveProtocolAuthorizationInconsistencyListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol authorization market field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization market field
	 */
	BCnPermissionLevel resolveProtocolAuthorizationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves permission level for protocol authorization mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @return permission level for protocol authorization mandant field
	 */
	BCnPermissionLevel resolveProtocolAuthorizationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolAuthorizationId);

	/**
	 * Resolves the security condition for the protocol authorization
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol authorization
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolAuthorizationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Protocol */

	/**
	 * Resolves permission level for protocol viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for protocol viewing
	 */
	BCnPermissionLevel resolveProtocolListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for protocol exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for protocol export
	 */
	BCnPermissionLevel resolveProtocolListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for the recently changed protocol list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the recently changed protocol list viewing
	 */
	BCnPermissionLevel resolveRecentlyChangedProtocolListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol overview viewing
	 */
	BCnPermissionLevel resolveProtocolOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol viewing
	 */
	BCnPermissionLevel resolveProtocolViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aAllCustomerMandatoryFieldsFilledResolver the mandatory fields flag resolver
	 * @return permission level for protocol creation
	 */
	BCnPermissionLevel resolveProtocolCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Function<BCcDataId, Boolean> aAllCustomerMandatoryFieldsFilledResolver);

	/**
	 * Resolves permission level for protocol deletion
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol deletion
	 */
	BCnPermissionLevel resolveProtocolDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol base data viewing
	 */
	BCnPermissionLevel resolveProtocolBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol base data modification
	 */
	BCnPermissionLevel resolveProtocolBaseDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol state modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol state modification
	 */
	BCnPermissionLevel resolveProtocolStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for "customer phone" can be visible in the protocol header or not
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the "customer phone" field
	 */
	BCnPermissionLevel resolveCustomerPhoneFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for "main customer person name" can be visible in the protocol header or not
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the "main customer person name" field
	 */
	BCnPermissionLevel resolveMainCustomerPersonNamePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol market field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @return permission level for protocol market field
	 */
	BCnPermissionLevel resolveProtocolMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @return permission level for protocol mandant field
	 */
	BCnPermissionLevel resolveProtocolMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId);

	/**
	 * Resolves permission level for "protocol owner area" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for protocol owner area field modification
	 */
	BCnPermissionLevel resolveProtocolProtocolOwnerAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "valid since" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for valid since field modification
	 */
	BCnPermissionLevel resolveProtocolValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "valid until" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel resolveProtocolValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "protocol type" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for protocol type field modification
	 */
	BCnPermissionLevel resolveProtocolProtocolTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "promo code" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for promo code field modification
	 */
	BCnPermissionLevel resolveProtocolPromoCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "promo code" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for promo code field deletion
	 */
	BCnPermissionLevel resolveProtocolPromoCodeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "protocol state" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "protocol state" modification
	 */
	BCnPermissionLevel resolveProtocolStateFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "responsible user group" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "responsible user group" modification
	 */
	BCnPermissionLevel resolveProtocolResponsibleUserGroupFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "financing type" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "financing type" modification
	 */
	BCnPermissionLevel resolveProtocolFinancingTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "tco code" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "tco code" modification
	 */
	BCnPermissionLevel resolveProtocolTcoCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "ccb code" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "ccb code" modification
	 */
	BCnPermissionLevel resolveProtocolCcbCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "Sent to customer flag" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "Sent to customer flag" modification
	 */
	BCnPermissionLevel resolveProtocolIsSentToCustomerFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "Signed flag" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "Signed flag" modification
	 */
	BCnPermissionLevel resolveProtocolIsSignedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "comment" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "comment" modification
	 */
	BCnPermissionLevel resolveProtocolCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "internal comment" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "internal comment" modification
	 */
	BCnPermissionLevel resolveProtocolInternalCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "is confidential" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId identifier of the protocol
	 * @param aCustomerId identifier of the customer
	 * @return permission level for is confidential field
	 */
	BCnPermissionLevel resolveProtocolIsConfidentialFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "protocol benefit list" can be modified or not
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "protocol benefit list" modification
	 */
	BCnPermissionLevel resolveProtocolBenefitListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aCustomerId);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol comment field viewing
	 */
	BCnPermissionLevel resolveProtocolCommentFieldViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol accounting fields viewing
	 */
	BCnPermissionLevel resolveProtocolAccountingFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol financing type field viewing
	 */
	BCnPermissionLevel resolveProtocolFinancingTypeFieldViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol payment term fields viewing
	 */
	BCnPermissionLevel resolveProtocolPaymentTermFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol car count fields viewing
	 */
	BCnPermissionLevel resolveProtocolCarCountFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external system protocol data export scheduling
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId protocol ID
	 * @return permission level for external system protocol data export scheduling
	 */
	BCnPermissionLevel resolveExternalSystemProtocolDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * @param aSessionUser session user
	 * @return permission level for exporting bulk schedule external system protocol
	 */
	BCnPermissionLevel resolveExternalSystemProtocolDataExportBulkSchedulingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for overlapping protocols fixing
	 */
	BCnPermissionLevel resolveOverlappingProtocolsFixingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for protocol car model overlapping report generation
	 */
	BCnPermissionLevel resolveProtocolCarModelOverlappingReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for invalid protocol car model fixing
	 */
	BCnPermissionLevel resolveInvalidProtocolCarModelFixingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol discount data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol discount data viewing
	 */
	BCnPermissionLevel resolveProtocolDiscountDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol discount data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol discount data modification
	 */
	BCnPermissionLevel resolveProtocolDiscountDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for the protocol car model validity filter field
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for the protocol car model validity filter field
	 */
	BCnPermissionLevel resolveProtocolCarModelValidityFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol car model - car count modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @return permission level for protocol car model - car count modification
	 */
	BCnPermissionLevel resolveProtocolCarModelCarCountModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolCarModelId);

	/**
	 * Resolves permission level for protocol car model - discount modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @param aTransactionId The identifier of the transaction
	 * @return permission level for protocol car model - discount modification
	 */
	BCnPermissionLevel resolveProtocolCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol car model - discount type modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @param aTransactionId The identifier of the transaction
	 * @return permission level for protocol car model - discount type modification
	 */
	BCnPermissionLevel resolveProtocolCarModelDiscountTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol car model - dealer rest margin  modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @param aTransactionId The identifier of the transaction
	 * @return permission level for protocol car model - dealer margin  modification
	 */
	BCnPermissionLevel resolveProtocolCarModelDealerRestMarginModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol car model - dealer rest margin amount modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @param aTransactionId The identifier of the transaction
	 * @return permission level for protocol car model - dealer rest margin amount  modification
	 */
	BCnPermissionLevel resolveProtocolCarModelDealerRestMarginAmountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Resolves permission level for protocol car model - car model comment modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @return permission level for protocol car model - car model comment modification
	 */
	BCnPermissionLevel resolveProtocolCarModelCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * Resolves permission level for protocol car model - premium comment modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolCarModelId The identifier of the protocol car model
	 * @return permission level for protocol car model - premium comment modification
	 */
	BCnPermissionLevel resolveProtocolCarModelPremiumCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model version assignment data viewing
	 */
	BCnPermissionLevel resolveProtocolCarModelVersionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model version assignment modification
	 */
	BCnPermissionLevel resolveProtocolCarModelVersionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * Resolves view protocol car model version list
	 *
	 * @param aSessionUser session user
	 * @return view protocol car model version list
	 */
	BCnPermissionLevel resolveViewProtocolCarModelVersionList(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model option assignment data viewing
	 */
	BCnPermissionLevel resolveProtocolCarModelOptionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model option assignment modification
	 */
	BCnPermissionLevel resolveProtocolCarModelOptionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model profitability study data viewing
	 */
	BCnPermissionLevel resolveProtocolCarModelProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId protocol id
	 * @return permission level for protocol car model adding
	 */
	BCnPermissionLevel resolveProtocolCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId protocol id
	 * @return permission level for protocol car model list adding
	 */
	BCnPermissionLevel resolveProtocolCarModelListAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId);

	/**
	 * Resolves protocol car model viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model viewing
	 */
	BCnPermissionLevel resolveProtocolCarModelViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * Resolves protocol car model creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolId protocol id
	 * @return permission level for protocol car model creation
	 */
	BCnPermissionLevel resolveProtocolCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model modification
	 */
	BCnPermissionLevel resolveProtocolCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolCarModelId protocol car model id
	 * @return permission level for protocol car model removing
	 */
	BCnPermissionLevel resolveProtocolCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolCarModelId);

	/**
	 * Resolves permission level for the "protocol car model inconsistency" field
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "protocol car model inconsistency" field
	 */
	BCnPermissionLevel resolveProtocolCarModelInconsistencyFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the "protocol car model car model comment "field
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "protocol car model car model comment" field
	 */
	BCnPermissionLevel resolveProtocolCarModelCarModelCommentFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the "protocol car model premium comment" field
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "protocol car model premium comment" field
	 */
	BCnPermissionLevel resolveProtocolCarModelPremiumCommentFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol dealer access data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol dealer access data viewing
	 */
	BCnPermissionLevel resolveProtocolDealerAccessDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol dealer access data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol dealer access data modification
	 */
	BCnPermissionLevel resolveProtocolDealerAccessDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol leaser data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol leaser data viewing
	 */
	BCnPermissionLevel resolveProtocolLeaserDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol leaser data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol leaser data modification
	 */
	BCnPermissionLevel resolveProtocolLeaserDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol leaser data adding
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol leaser data adding
	 */
	BCnPermissionLevel resolveProtocolLeaserAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol history viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId protocol identifier
	 * @return permission level for protocol history viewing
	 */
	BCnPermissionLevel resolveProtocolHistoryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol history exporting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId protocol identifier
	 * @return permission level for protocol history export
	 */
	BCnPermissionLevel resolveProtocolHistoryListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol request solicitation list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol request solicitation list viewing
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol request solicitation creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol request solicitation creation
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol solicitation creation
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @param aDealerId dealer id
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation creation
	 */
	BCnPermissionLevel resolveProtocolSolicitationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation data modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation modification permission
	 */
	BCnPermissionLevel resolveProtocolSolicitationCarPoolModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation data modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation modification permission
	 */
	BCnPermissionLevel resolveProtocolSolicitationCarPoolCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation data modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId protocol base condition car model id
	 * @return permission level for protocol solicitation modification permission
	 */
	BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId);

	/**
	 * Resolve permission level for protocol solicitation data modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId protocol base condition car model id
	 * @return permission level for protocol solicitation modification permission
	 */
	BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId);

	/**
	 * Resolve permission level for protocol solicitation data modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId protocol base condition car model id
	 * @return permission level for protocol solicitation modification permission
	 */
	BCnPermissionLevel resolveProtocolSolicitationRequestedCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId);

	/**
	 * Resolve permission level for protocol solicitation data apply
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation data apply
	 */
	BCnPermissionLevel resolveProtocolSolicitationSelectionApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation data apply
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation data apply
	 */
	BCnPermissionLevel resolveProtocolSolicitationCarPoolApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation data apply
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation data apply
	 */
	BCnPermissionLevel resolveProtocolSolicitationCarModelApplyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolve permission level for protocol solicitation submitting
	 *
	 * @param aSessionUser session user
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return permission level for protocol solicitation submitting
	 */
	BCnPermissionLevel resolveProtocolSolicitationSubmittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationId);

	/**
	 * Resolves permission level for protocol request viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @return permission level for protocol request viewing
	 */
	BCnPermissionLevel resolveProtocolRequestListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol request exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @return permission level for protocol request export
	 */
	BCnPermissionLevel resolveProtocolRequestListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol request overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol request overview viewing
	 */
	BCnPermissionLevel resolveProtocolRequestOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol request responsibility overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for protocol request overview viewing
	 */
	BCnPermissionLevel resolveProtocolRequestResponsibilityOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol request creation
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol request creation
	 */
	BCnPermissionLevel resolveProtocolRequestCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol cancellation request creation
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId The identifier of the protocol
	 * @return permission level for protocol cancellation request creation
	 */
	BCnPermissionLevel resolveProtocolCancellationRequestCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolId);

	/**
	 * Resolves permission level for protocol request deletion
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request deletion
	 */
	BCnPermissionLevel resolveProtocolRequestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request dealer info viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request dealer info viewing
	 */
	BCnPermissionLevel resolveProtocolRequestDealerInfoViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request scoring data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request scoring data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationScoringDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request initialization
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request initialization
	 */
	BCnPermissionLevel resolveProtocolRequestInitializingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request - protocol base condition validation
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request - protocol base condition validation
	 */
	BCnPermissionLevel resolveProtocolRequestProtocolBaseConditionValidationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request valid since modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request valid since modification
	 */
	BCnPermissionLevel resolveProtocolRequestValidSinceModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request state modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request state modification
	 */
	BCnPermissionLevel resolveProtocolRequestStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request responsible user modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request responsible user modification
	 */
	BCnPermissionLevel resolveProtocolRequestResponsibleUserGroupModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request financing type modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request request financing type modification
	 */
	BCnPermissionLevel resolveProtocolRequestFinancingTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request protocol data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request protocol data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestProtocolDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request protocol data modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request protocol data modification
	 */
	BCnPermissionLevel resolveProtocolRequestProtocolDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for "promo code" field
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestId Identifier of the protocol
	 * @return permission level for promo code field deletion
	 */
	BCnPermissionLevel resolveProtocolRequestPromoCodeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request car model list viewing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for all protocol request car models approving
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for all protocol request car models approving
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelBulkApprovingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for all protocol request car models rejecting
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for all protocol request car models rejecting
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelBulkRejectingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aProtocolRequestId);

	/**
	 * Resolves protocol request car model data modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model data modification
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model valid since modification
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelValidSinceModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * Resolves protocol request car model  state switching permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model state switching
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelStateSwitchingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * Resolves permission level for protocol request assignment modification
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request assignment modification
	 */
	BCnPermissionLevel resolveProtocolRequestAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request scoring adoption
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request scoring data adoption
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationScoringAdoptionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request solicitation car pool total count modification permission
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request solicitation car pool total count modification permission
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestId protocol request id
	 * @return permission level for protocol request car model adding
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestId protocol request id
	 * @return permission level for protocol request car model list adding
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelListAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves protocol request car model viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model viewing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * Resolves protocol request car model creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolRequestId protocol request id
	 * @return permission level for protocol request car model creation
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves protocol request car model replacing permission level
	 *
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model replacing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelReplacingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model modification
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol request car model removing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelResettingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * Resolves permission level for protocol request solicitation data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolRequestId The identifier of the protocol request
	 * @return permission level for protocol request solicitation data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves permission level for protocol request solicitation document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolSolicitationDocumentId The identifier of the protocol solicitation document
	 * @return permission level for protocol request solicitation document downloading
	 */
	BCnPermissionLevel resolveProtocolRequestSolicitationDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolSolicitationDocumentId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @return permission level for protocol car model version assignment data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @return permission level for protocol car model version assignment modification
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelVersionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @return permission level for protocol car model option assignment data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return permission level for protocol car model option assignment modification
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelOptionAssignmentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);


	/* Protocol solicitation analysis */

	/**
	 * Resolves permission level for protocol solicitation analysis data view
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId Identifier of the scoring group
	 * @return permission level for protocol solicitation analysis data view
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for protocol solicitation analysis market field
	 *
	 * @param aSessionUser the session user
	 * @return permission level for protocol solicitation analysis market field
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisMarketFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol solicitation analysis mandant field
	 *
	 * @param aSessionUser the session user
	 * @return permission level for protocol solicitation analysis mandant field
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisMandantFieldPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for protocol solicitation analysis car model viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId Identifier of the scoring group
	 * @param aScoringGroupChangeRequestId Identifier of the scoring group change request
	 * @return permission level for protocol solicitation analysis car model viewing
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisCarModelListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId, BCcDataId aScoringGroupChangeRequestId);

	/**
	 * Resolves permission level for protocol solicitation analysis car model exporting
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId Identifier of the scoring group
	 * @param aScoringGroupChangeRequestId Identifier of the scoring group change request
	 * @return permission level for protocol solicitation analysis car model export
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisCarModelListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aScoringGroupId, BCcDataId aScoringGroupChangeRequestId);

	/**
	 * Resolves permission level for protocol solicitation analysis tree data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aScoringGroupId the scoring group id
	 * @return permission level for protocol solicitation analysis tree data viewing
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisTreeDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aScoringGroupId);

	/**
	 * Resolves permission level for protocol solicitation analysis data updating
	 *
	 * @param aSessionUser session user
	 * @return permission level for protocol solicitation analysis data updating
	 */
	BCnPermissionLevel resolveProtocolSolicitationAnalysisDataUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the protocol solicitation analysis
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol solicitation analysis
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolSolicitationAnalysisSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @return permission level for protocol request car model profitability study data viewing
	 */
	BCnPermissionLevel resolveProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aSessionUser session user
	 * @return permission level for profitability study data viewing (general access to the profitability studies).
	 * 		Note: Use the method with protocol/protocol request context whenever it's possible!
	 */
	BCnPermissionLevel resolveProfitabilityStudyDataViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aConsiderFinancialApprovalContext Indicates whether the financial approval context is considered
	 * @return permission level for profitability study data viewing
	 */
	BCnPermissionLevel resolveProfitabilityStudyDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aConsiderFinancialApprovalContext);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @return permission level for profitability study creation
	 */
	BCnPermissionLevel resolveProfitabilityStudyCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @return permission level for profitability study creation
	 */
	BCnPermissionLevel resolveProfitabilityStudyManualCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @return permission level for profitability study creation
	 */
	BCnPermissionLevel resolveProfitabilityStudyAutomaticCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId);

	/**
	 * @param aSessionUser session user
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @return permission level for profitability study data update scheduling
	 */
	BCnPermissionLevel resolveProfitabilityStudyDataUpdateSchedulingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId);

	/**
	 * @param aSessionUser session user
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @return permission level for external profitability study viewing
	 */
	BCnPermissionLevel resolveExternalProfitabilityStudyViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId);

	/**
	 * @param aSessionUser session user
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @return permission level for profitability study message list viewing
	 */
	BCnPermissionLevel resolveProfitabilityStudyMessageListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId);

	/**
	 * @param aSessionUser session user
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @return permission level for profitability study deal sheet downloading
	 */
	BCnPermissionLevel resolveProfitabilityStudyDealSheetDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId);

	/**
	 * @param aSessionUser session user
	 * @return permission level for external profitability study viewing
	 */
	BCnPermissionLevel resolveProfitabilityStudyModificationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for external profitability study viewing
	 */
	BCnPermissionLevel resolveProfitabilityStudyProtocolDataViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for external profitability study viewing
	 */
	BCnPermissionLevel resolveProfitabilityStudyCarModelDataViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @return permission level for profitability study data viewing
	 */
	BCnPermissionLevel resolveProtocolFinancialApprovalDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId);

	/**
	 * Resolves the security condition for the protocol
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer (optional)
	 * @param aProtocolId the identifier of the protocol (optional)
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the protocol
	 */
	BCiProtocolSecurityCondition resolveProtocolSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the protocol request
	 *
	 * @param aSessionUser Session user
	 * @param aResponsibleUserId responsible user id
	 * @param aWriteableAccess Indicates whether the recording or writeable access is required
	 * @return the security condition for the protocol request
	 */
	BCiProtocolRequestSecurityCondition resolveProtocolRequestSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aResponsibleUserId,
			boolean aWriteableAccess);

}

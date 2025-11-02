package com.bcpraha.prj.sdbp.bl.core.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Admin security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:12
 */
public interface BCiAdminSecurityResolver extends BCiCommonSecurityResolver<BCnAdminSecurityAction> {

	/* Car model */

	/**
	 * Resolves permission level for the car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model list viewing
	 */
	BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model list export
	 */
	BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id
	 * @return permission level for the car model viewing
	 */
	BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model creation
	 */
	BCnPermissionLevel resolveCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model deletion
	 *
	 * @param aSessionUser Session customer interest
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for carModel field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Car model ID
	 * @return Permission level for carModel field
	 */
	BCnPermissionLevel resolveCarModelCodeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for active field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Car model ID
	 * @return Permission level for active field
	 */
	BCnPermissionLevel resolveCarModelActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for carBrand field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Car model ID
	 * @return Permission level for carBrand field
	 */
	BCnPermissionLevel resolveCarModelCarBrandFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves the security condition for the car model entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car model entity
	 */
	BCiGeneralCarBrandSecurityCondition resolveCarModelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Car model set */

	/**
	 * Resolves permission level for the car model set list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model set list viewing
	 */
	BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car model set list export
	 *
	 * @param aSessionUser the session user
	 * @return permission level for car model set list export
	 */
	BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car model set viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId car model set ID
	 * @return permission level for car model set viewing
	 */
	BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model set creation
	 */
	BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model set modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set modification
	 */
	BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for car model set deletion
	 *
	 * @param aSessionUser the session user
	 * @param aCadModelSetId car model set ID
	 * @return permission level for car model set deletion
	 */
	BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCadModelSetId);

	/**
	 * Resolves permission level for the car model adding
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model adding
	 */
	BCnPermissionLevel resolveCarModelSetCarModelAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model removing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model removing
	 */
	BCnPermissionLevel resolveCarModelSetCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId);

	/**
	 * Resolves Planning instrument type field permission level
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId car model set identifier
	 * @return Planning instrument type field permission level
	 */
	BCnPermissionLevel resolveCarModelSetPlanningInstrumentTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves Active field permission level
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId car model set identifier
	 * @return Active field permission level
	 */
	BCnPermissionLevel resolveCarModelSetActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves Year field permission level
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId car model set identifier
	 * @return Year field permission level
	 */
	BCnPermissionLevel resolveCarModelSetYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/* Customer Category Structure */

	/**
	 * Resolves customer category structure list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return customer category structure list viewing permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves customer category structure export permission level
	 *
	 * @param aSessionUser session user
	 * @return customer category structure export permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves customer category structure viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure viewing permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId);

	/**
	 * Resolves customer category structure modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure modification permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId);

	/**
	 * Resolves customer category structure creation permission level
	 *
	 * @param aSessionUser session user
	 * @return customer category structure creation permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves customer category structure deletion permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure deletion permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId);

	/**
	 * Resolves customer category structure copying permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure copying permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureCopyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId);

	/* Customer category structure member */

	/**
	 * Resolves customer category structure member viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member viewing permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member creation permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member modification permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member deletion permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member deletion permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member order permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member order permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberOrderPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member customer category code field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aIsCustomerCategoryChannel is customer category a channel
	 * @return customer category structure member customer category code field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId, Boolean aIsCustomerCategoryChannel);

	/**
	 * Resolves customer category structure member customer category name field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member customer category field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member parent customer category field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return customer category structure member parent customer category field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberParentCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure member customer cluster field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aIsCustomerCategoryChannel is customer category a channel
	 * @return customer category structure member customer cluster field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel);

	/**
	 * customer category structure member "customer category kpi" field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aIsCustomerCategoryChannel is customer category a channel
	 * @return category structure member "customer category kpi" field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel);

	/**
	 * Customer category structure member "is demo customer category" field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aIsCustomerCategoryChannel is customer category a channel
	 * @return category structure member "is demo customer category" permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel);

	/**
	 * customer category structure member "incentive type" field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aIsCustomerCategoryChannel is customer category a channel
	 * @return category structure member "incentive type" field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel);

	/**
	 * customer category structure member "activity" field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @return category structure member "activity" field permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructureMemberActivityFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId);

	/**
	 * Resolves customer category structure planning levels permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure planning levels permission level
	 */
	BCnPermissionLevel resolveCustomerCategoryStructurePlanningLevelsModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId);

	/* Planning parameter management */

	/**
	 * Resolves viewing permission for planning parameter management
	 *
	 * @param aSessionUser the session user
	 * @return the permission level
	 */
	BCnPermissionLevel resolvePlanningParameterManagementViewingPermissionLevel(BCiSessionUser aSessionUser);

	/* Transport planning parameter management */

	/**
	 * Resolves permission level for the transport planning parameter list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the transport planning parameter viewing
	 */
	BCnPermissionLevel resolveTransportPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the transport planning parameter list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the transport planning parameter export
	 */
	BCnPermissionLevel resolveTransportPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the transport planning parameter viewing
	 *
	 * @param aSessionUser Session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for the transport planning parameter modification
	 */
	BCnPermissionLevel resolveTransportPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for the transport planning parameter creation
	 *
	 * @param aSessionUser Session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for the transport planning parameter creation
	 */
	BCnPermissionLevel resolveTransportPlanningParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for the transport planning parameter modification
	 *
	 * @param aSessionUser Session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for the transport planning parameter modification
	 */
	BCnPermissionLevel resolveTransportPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for the transport planning parameter deletion
	 *
	 * @param aSessionUser Session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for the transport planning parameter modification
	 */
	BCnPermissionLevel resolveTransportPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for transship point field
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for transship point field
	 */
	BCnPermissionLevel resolveTransportPlanningParameterCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for transship point field
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for transship point field
	 */
	BCnPermissionLevel resolveTransportPlanningParameterTransshipPointFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for valid since field
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for valid since field
	 */
	BCnPermissionLevel resolveTransportPlanningParameterValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for valid until field
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for valid until field
	 */
	BCnPermissionLevel resolveTransportPlanningParameterValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves permission level for active field
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return permission level for active field
	 */
	BCnPermissionLevel resolveTransportPlanningParameterActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/**
	 * Resolves transport planning parameter field security condition
	 *
	 * @param aSessionUser the session user
	 * @param aTransportPlanningParameterId planning parameter id
	 * @return field security condition
	 */
	BCiTransportPlanningParameterFieldSecurityCondition resolveTransportPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId);

	/* Stock planning parameter management */

	/**
	 * Resolves permission level for the stock planning parameter list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the stock planning parameter viewing
	 */
	BCnPermissionLevel resolveStockPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the stock planning parameter list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the stock planning parameter export
	 */
	BCnPermissionLevel resolveStockPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the stock planning parameter viewing
	 *
	 * @param aSessionUser Session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for the stock planning parameter modification
	 */
	BCnPermissionLevel resolveStockPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for the stock planning parameter creation
	 *
	 * @param aSessionUser Session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for the stock planning parameter creation
	 */
	BCnPermissionLevel resolveStockPlanningParameterCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for the stock planning parameter modification
	 *
	 * @param aSessionUser Session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for the stock planning parameter modification
	 */
	BCnPermissionLevel resolveStockPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for the stock planning parameter deletion
	 *
	 * @param aSessionUser Session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for the stock planning parameter modification
	 */
	BCnPermissionLevel resolveStockPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for transship point field
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for transship point field
	 */
	BCnPermissionLevel resolveStockPlanningParameterCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for customer category list field
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for customer category list field
	 */
	BCnPermissionLevel resolveStockPlanningParameterCustomerCategoryListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for valid since field
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for valid since field
	 */
	BCnPermissionLevel resolveStockPlanningParameterValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for valid until field
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for valid until field
	 */
	BCnPermissionLevel resolveStockPlanningParameterValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves permission level for active field
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return permission level for active field
	 */
	BCnPermissionLevel resolveStockPlanningParameterActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/**
	 * Resolves stock planning parameter field security condition
	 *
	 * @param aSessionUser the session user
	 * @param aStockPlanningParameterId planning parameter id
	 * @return field security condition
	 */
	BCiStockPlanningParameterFieldSecurityCondition resolveStockPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId);

	/* Correction planning parameter management */

	/**
	 * Resolves permission level for the correction planning parameter list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the correction planning parameter viewing
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the correction planning parameter list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the correction planning parameter export
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the correction planning parameter viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCorrectionPlanningParameterId Identifier of the correction planning parameter
	 * @return permission level for the correction planning parameter modification
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Resolves permission level for the correction planning parameter creation
	 *
	 * @param aSessionUser Session user
	 * @param aCorrectionPlanningParameterId Identifier of the correction planning parameter
	 * @return permission level for the correction planning parameter creation
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Resolves permission level for the correction planning parameter modification
	 *
	 * @param aSessionUser Session user
	 * @param aCorrectionPlanningParameterId Identifier of the correction planning parameter
	 * @return permission level for the correction planning parameter modification
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Resolves permission level for the correction planning parameter deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCorrectionPlanningParameterId Identifier of the correction planning parameter
	 * @return permission level for the correction planning parameter modification
	 */
	BCnPermissionLevel resolveCorrectionPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Resolves correction planning parameter field security condition
	 *
	 * @param aSessionUser the session user
	 * @param aCorrectionPlanningParameterId planning parameter id
	 * @return field security condition
	 */
	BCiCorrectionPlanningParameterFieldSecurityCondition resolveCorrectionPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId);

	/**
	 * @param aSessionUser session user
	 * @return planning parameter statistics viewing permission
	 */
	BCnPermissionLevel resolvePlanningParametersStatisticsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the planning parameters
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the planning parameters
	 */
	BCiGeneralCarBrandSecurityCondition resolvePlanningParameterSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Toc text block management */

	/**
	 * Resolves toc text block list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return toc text block list viewing permission level
	 */
	BCnPermissionLevel resolveTocTextBlockListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves toc text block list export permission level
	 *
	 * @param aSessionUser session user
	 * @return toc text block list export permission level
	 */
	BCnPermissionLevel resolveTocTextBlockListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves toc text block viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block viewing permission level
	 */
	BCnPermissionLevel resolveTocTextBlockViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block modification permission level
	 */
	BCnPermissionLevel resolveTocTextBlockModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block creation permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block creation permission level
	 */
	BCnPermissionLevel resolveTocTextBlockCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block deletion permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block deletion permission level
	 */
	BCnPermissionLevel resolveTocTextBlockDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block toc category field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block toc category field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockTocCategoryFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block is for internal field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block is for internal field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockIsForInternalFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block is for dealer field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block is for dealer field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockIsForDealerFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block is for customer field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block is for customer field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockIsForCustomerFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block is important field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block is important field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockIsImportantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * Resolves toc text block formatted text field permission level
	 *
	 * @param aSessionUser session user
	 * @param aTocTextBlockId toc text block id
	 * @return toc text block formatted text field permission level
	 */
	BCnPermissionLevel resolveTocTextBlockFormattedTextFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/* Toc text block promote action */

	/**
	 * resolves TocTextBlockPromoteActionListViewingPermissionLevel
	 *
	 * @param aSessionUser aSessionUser
	 * @param aTocTextBlockId aTocTextBlockId
	 * @return TocTextBlockPromoteActionListViewingPermissionLevel
	 */
	BCnPermissionLevel resolveTocTextBlockPromoteActionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

	/**
	 * resolves TocTextBlockPromoteActionListExportPermissionLevel
	 *
	 * @param aSessionUser aSessionUser
	 * @param aTocTextBlockId aTocTextBlockId
	 * @return TocTextBlockPromoteActionListExportPermissionLevel
	 */
	BCnPermissionLevel resolveTocTextBlockPromoteActionListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId);

}

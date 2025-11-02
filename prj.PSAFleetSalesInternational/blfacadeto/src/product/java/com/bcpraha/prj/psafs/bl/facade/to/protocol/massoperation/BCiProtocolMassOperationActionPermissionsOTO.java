package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationActionPermissionsOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification action permission data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2024 15:14
 */
@PlTO
public interface BCiProtocolMassOperationActionPermissionsOTO extends BCiOutputDataObject {

	/* Common operation permission actions */

	/**
	 * Indicates whether "protocol mass operation" can be deleted or not
	 *
	 * @return permission level for the "protocol mass operation" deletion
	 */
	BCnPermissionLevel getProtocolMassOperationDeletionPermissionLevel();

	/**
	 * Indicates whether "protocol mass operation as ready for execution" can be mark or not
	 *
	 * @return permission level for the "protocol mass operation as ready for execution" marking
	 */
	BCnPermissionLevel getProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel();

	/**
	 * Indicates whether "protocol mass operation as ready for execution" can be unmark or not
	 *
	 * @return permission level for the "protocol mass operation as ready for execution" unmarking
	 */
	BCnPermissionLevel getProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassOperationRejectionPermissionLevel();

	/**
	 * Indicates whether "protocol mass operation " can be executed or not
	 *
	 * @return permission level for the "protocol mass operation" execution
	 */
	BCnPermissionLevel getProtocolMassOperationExecutionPermissionLevel();

	/**
	 * Indicates whether a "scheduled protocol mass operation execution" can be cancelled or not
	 *
	 * @return permission level for the "scheduled protocol mass operation execution" canceling
	 */
	BCnPermissionLevel getScheduledProtocolMassOperationExecutionCancelingPermissionLevel();

	/* Creation operation permission actions */

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassCreationDataImportTemplateGenerationPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassCreationDataImportPermissionLevel();

	/**
	 * @return permission level
	 */
	BCnPermissionLevel getProtocolMassOperationListViewingPermissionLevel();


	/* Modification operation permission actions */

	/**
	 * Indicates whether "protocol mass modification internal comment" can be viewed or not
	 *
	 * @return permission level for the "protocol mass modification internal comment" viewing
	 */
	BCnPermissionLevel getProtocolMassModificationInternalCommentViewingPermissionLevel();

	/**
	 * Indicates whether a new "protocol modification descriptor" can be created or not
	 *
	 * @return permission level for the"protocol modification descriptor" creation
	 */
	BCnPermissionLevel getProtocolModificationDescriptorsCreationPermissionLevel();

	/**
	 * Indicates whether a "protocol modification descriptor" can be deleted or not
	 *
	 * @return permission level for the"protocol modification descriptor" deletion
	 */
	BCnPermissionLevel getProtocolModificationDescriptorsDeletionPermissionLevel();

	/**
	 * Indicates whether a "protocol modification car models" list can be viewed or not
	 *
	 * @return permission level for the "protocol modification car model" list viewing
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelListViewingPermissionLevel();

	/**
	 * @return protocol modification descriptor car model list viewing permission level
	 */
	BCnPermissionLevel getProtocolModificationDescriptorCarModelListViewingPermissionLevel();

	/**
	 * @return protocol modification descriptor selection modification permission level
	 */
	BCnPermissionLevel getProtocolModificationDescriptorSelectionModificationPermissionLevel();
}

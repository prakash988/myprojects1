package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationDetailOTO}
 * </p>
 * <p>
 * Description: Protocol mass operation detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 10:58
 */
@PlTO
public interface BCiProtocolMassOperationDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return mass operation id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return mass operation name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_NULLABLE)
	String getOperationName();

	/**
	 * @return operation state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_NULLABLE)
	BCnProtocolMassOperationState getOperationState();

	/**
	 * @return operation type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_TYPE_NULLABLE)
	BCnProtocolMassOperationType getOperationType();

	/**
	 * @return the created by username
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return the executedBy
	 */
	String getExecutedByUserName();

	/**
	 * @return the executedAt
	 */
	Date getExecutedAt();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#PROTOCOL_CREATION_FOR_CUSTOMER}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassCreationForCustomerDataOTO getCreationForCustomerData();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#PROTOCOL_VALIDITY_UPDATE}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationProtocolValidityUpdateDataOTO getProtocolValidityUpdateData();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#ADD_LEASERS}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationAddLeasersDataOTO getAddLeasersData();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#PROTOCOL_UPDATE}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationProtocolUpdateDataOTO getProtocolUpdateData();

	/**
	 * @return process info
	 */
	@Valid
	BCiProtocolMassOperationProcessInfoOTO getProcessInfo();

	/* Action permissions */

	/**
	 * @return permission level for protocol creation descriptor list
	 */
	BCnPermissionLevel getViewProtocolCreationDescriptorListPermissionLevel();

	/**
	 * @return permission level for protocol modification descriptor list
	 */
	BCnPermissionLevel getViewProtocolModificationDescriptorListPermissionLevel();

}

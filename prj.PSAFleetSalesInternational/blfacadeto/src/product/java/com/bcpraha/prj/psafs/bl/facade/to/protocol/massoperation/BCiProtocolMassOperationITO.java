package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationITO}
 * </p>
 * <p>
 * Description: Protocol mass modification detail OTO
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
public interface BCiProtocolMassOperationITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return mass operation id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return operation name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_LENGTH)
	String getOperationName();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#PROTOCOL_VALIDITY_UPDATE}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationProtocolValidityUpdateDataITO getProtocolValidityUpdateData();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#ADD_LEASERS}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationAddLeasersDataITO getAddLeasersData();

	/**
	 * @return the data for {@link BCnProtocolMassOperationType#PROTOCOL_UPDATE}, otherwise NULL
	 */
	@Valid
	BCiProtocolMassModificationProtocolUpdateDataITO getProtocolUpdateData();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;

/**
 * <p>
 * Title: {@link BCiProtocolTypeDetailOTO}
 * </p>
 * <p>
 * Description: protocol type detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/14/2020 11:39 AM
 */
@PlTO
@BlTO
public interface BCiProtocolTypeDetailOTO
		extends BCiProtocolBehaviorInfoOTO, BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the protocol type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

	/**
	 * @return the protocol type code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_CODE_LENGTH)
	String getProtocolTypeCode();

	/**
	 * @return the protocol type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_NAME_LENGTH)
	String getProtocolTypeName();

	/**
	 * @return the protocol level
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE)
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return the protocol buyback type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE)
	BCnProtocolBuybackType getProtocolBuybackType();

	/**
	 * @return is active
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.ACTIVE_NULLABLE)
	boolean isActive();

	/**
	 * @return the state of the protocol type
	 */
	@NotNull
	BCnDataLifecycleState getState();

	/* Action securities */

	/**
	 * Indicates whether "protocol level" field can be modified or not
	 *
	 * @return permission level for protocol level field modification
	 */
	BCnPermissionLevel getProtocolLevelFieldPermissionLevel();

	/**
	 * Indicates whether "protocol sales type" field can be modified or not
	 *
	 * @return permission level for protocol sales type field modification
	 */
	BCnPermissionLevel getProtocolSalesTypeFieldPermissionLevel();

	/**
	 * Indicates whether "protocol buyback type" field can be modified or not
	 *
	 * @return permission level for protocol buyback type field modification
	 */
	BCnPermissionLevel getProtocolBuybackTypeFieldPermissionLevel();

	/**
	 * Indicates whether behavior fields can be modified or not
	 *
	 * @return permission level for behavior fields modification
	 */
	BCnPermissionLevel getProtocolBehaviorFieldsPermissionLevel();

	/**
	 * Indicates whether "protocol type" can be modified or not
	 *
	 * @return permission level for the "protocol type" modification
	 */
	BCnPermissionLevel getProtocolTypeModificationPermissionLevel();

	/**
	 * Indicates whether "protocol type" can be modified or not
	 *
	 * @return permission level for the "protocol type" modification
	 */
	BCnPermissionLevel getProtocolTypeDeletionPermissionLevel();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolTypeITO}
 * </p>
 * <p>
 * Description: protocol type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/14/2020 12:07 PM
 */
@PlTO
public interface BCiProtocolTypeITO extends BCiInputDataObject {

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
	 * @return the car model set type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE)
	BCnProtocolCarModelSetType getCarModelSetType();

	/**
	 * @return the protocol creation strategy
	 */
	BCnProtocolCreationStrategy getProtocolCreationStrategy();

	/**
	 * @return is imported car model supported
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_IMPORTED_CAR_MODEL_SUPPORTED_NULLABLE)
	boolean isImportedCarModelSupported();

	/**
	 * @return is custom car model supported
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CUSTOM_CAR_MODEL_SUPPORTED_NULLABLE)
	boolean isCustomCarModelSupported();

	/**
	 * @return is car count required
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE)
	boolean isCarCountRequired();

	/**
	 * @return is active
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.ACTIVE_NULLABLE)
	boolean isActive();

}

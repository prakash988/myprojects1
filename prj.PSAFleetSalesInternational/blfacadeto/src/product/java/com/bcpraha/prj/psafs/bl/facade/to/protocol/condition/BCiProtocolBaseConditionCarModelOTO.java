package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelOTO}
 * </p>
 * <p>
 * Description: The protocol base condition car model OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 08.11.2020 22:57
 */
@PlTO
public interface BCiProtocolBaseConditionCarModelOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the identifier of the protocol base condition car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return carModelCode
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	String getCarModelCode();

	/**
	 * @return the name of the car model
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	String getCarModelName();

	/**
	 * @return the car model version code
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE)
	String getCarModelVersionCode();

	/**
	 * @return carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return car utilization code
	 */
	String getCarUtilizationCode();

	/**
	 * @return the default discount
	 */
	BigDecimal getDefaultDiscount();

	/**
	 * @return the start date of protocol base condition validity period
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of protocol base condition validity period
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return is selectable
	 */
	boolean isSelectable();

	/**
	 * @return is selected
	 */
	boolean isSelected();

}

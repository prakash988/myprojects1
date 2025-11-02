package com.bcpraha.prj.sdbp.bl.facade.to.car;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFuelType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBasicDataOTO}
 * </p>
 * <p>
 * Description: The car basic data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/31/2021 9:57 AM
 */
@PlTO(idProperty = "carId")
public interface BCiCarBasicDataOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_ID_NULLABLE)
	BCcDataId getCarId();

	/**
	 * @return the VIN
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.VIN_LENGTH)
	String getVin();

	/**
	 * @return the commission number
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_NUMBER_LENGTH)
	String getCommissionNumber();

	/**
	 * @return the commission year
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.COMMISSION_YEAR_NULLABLE)
	Integer getCommissionYear();

	/**
	 * @return the code of the car line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_CODE_LENGTH)
	String getCarLineCode();

	/**
	 * @return the name of the car line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_NAME_LENGTH)
	String getCarLineName();

	/**
	 * @return the name of the car line group
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_LINE_GROUP_NAME_LENGTH)
	String getCarLineGroupName();

	/**
	 * @return the code of the car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_CODE_LENGTH)
	String getCarModelCode();

	/**
	 * @return the name of the car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_NAME_LENGTH)
	String getCarModelName();

	/**
	 * @return the car model year
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MODEL_YEAR_LENGTH)
	String getCarModelYear();

	/**
	 * @return the name of the car colour
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_COLOR_CODE_LENGTH)
	String getCarColorCode();

	/**
	 * @return the name of the car colour
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_COLOR_NAME_LENGTH)
	String getCarColorName();

	/**
	 * @return the name of the special car model
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.SPECIAL_CAR_MODEL_NAME_LENGTH)
	String getSpecialCarModelName();

	/**
	 * @return the name of the car equipment line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_CODE_LENGTH)
	String getCarEquipmentLineCode();

	/**
	 * @return the name of the car equipment line
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_EQUIPMENT_LINE_NAME_LENGTH)
	String getCarEquipmentLineName();

	/**
	 * @return the name of the car motor
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MOTOR_CODE_LENGTH)
	String getCarMotorCode();

	/**
	 * @return the name of the car motor
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_MOTOR_NAME_LENGTH)
	String getCarMotorName();

	/**
	 * @return the type of the fuel
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.CAR_FUEL_TYPE_NULLABLE)
	BCnCarFuelType getCarFuelType();

	/**
	 * @return transship point name
	 */
	@Nullable(BCcgTOConstraintMetadata.DCA_CAR_ENTITY.TRANSSHIP_POINT_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_TRANSSHIP_POINT_ENTITY.TRANSSHIP_POINT_NAME_LENGTH)
	String getTransshipPointName();

	/**
	 * @return nadin actions
	 */
	String getNadinActions();

	/**
	 * @return pr codes
	 */
	String getPrCodes();

}

package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelITO}
 * </p>
 * <p>
 * Description: Car model ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:49
 */
@PlTO
@BlTO
public interface BCiCarModelITO extends BCiInputDataObject {

	/**
	 * @return car line code
	 */
	@NotNull
	BCcDataId getCarLineId();

	/**
	 * @return car utilization
	 */
	@NotNull
	String getCarUtilization();

	/**
	 * @return year
	 */
	@Nullable(value = true /*BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.YEAR_NULLABLE*/)
	Integer getYear();
	/* HPTASK simon.kohout 02.08.2018 14:02  */

	/**
	 * @return the carModelSetName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	String getCarModelName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return car body
	 */
	@Valid
	BCiCarModelAttributeITO getCarBody();

	/**
	 * @return car design
	 */
	@Valid
	BCiCarModelAttributeITO getCarDesign();

	/**
	 * @return car engine
	 */
	@Valid
	BCiCarModelAttributeITO getCarEngine();

	/**
	 * @return car gear box
	 */
	@Valid
	BCiCarModelAttributeITO getCarGearBox();

	/**
	 * @return car country
	 */
	@Valid
	BCiCarModelAttributeITO getCarCountry();

	/**
	 * @return car customer segment
	 */
	@Valid
	BCiCarModelAttributeITO getCarCustomerSegment();

	/**
	 * @return car country
	 */
	@Valid
	BCiCarModelAttributeITO getCarModelYear();

	/**
	 * @return car fuel
	 */
	@Valid
	BCiCarModelAttributeITO getCarFuel();

	/**
	 * @return commercial car model
	 */
	@Valid
	BCiCarModelAttributeITO getCommercialCarModel();

	/**
	 * @return commercial car model version
	 */
	@Valid
	BCiCarModelAttributeITO getCommercialCarModelVersion();

	/**
	 * @return logistic car model version
	 */
	@Valid
	BCiCarModelAttributeITO getLogisticCarModelVersion();

	/**
	 * @return car serie
	 */
	@Valid
	BCiCarModelAttributeITO getCarSerie();

	/**
	 * @return car special serie
	 */
	@Valid
	BCiCarModelAttributeITO getCarSpecialSerie();

}

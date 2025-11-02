package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelSetITO}
 * </p>
 * <p>
 * Description: Car model set
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:22
 */
@PlTO
@BlTO
public interface BCiCarModelSetITO extends BCiInputDataObject {

	/**
	 * @return year
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	Integer getYear();

	/**
	 * @return the carModelSetName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_LENGTH)
	String getCarModelSetName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList();

}

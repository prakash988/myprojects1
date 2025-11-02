package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelOptionItemOTO}
 * </p>
 * <p>
 * Description: External FPC car model option item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.01.2023 11:04
 */
@BlTO
public interface BCiExternalFpcCarModelOptionItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model option code
	 */
	String getCarModelOptionCode();

	/**
	 * @return car model option name
	 */
	String getCarModelOptionName();

	/**
	 * @return external option category id
	 */
	BCcDataId getExternalOptionCategoryId();

	/**
	 * @return optional category code
	 */
	String getOptionalCategoryCode();

	/**
	 * @return description type ext color
	 */
	String getDescriptionTypeExtColor();

}

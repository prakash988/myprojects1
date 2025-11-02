package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelOptionCategoryItemOTO}
 * </p>
 * <p>
 * Description: FPC car model option category
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2023 15:26
 */
@BlTO
public interface BCiExternalFpcCarModelOptionCategoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return the carModelOptionCategoryCode
	 */
	String getCarModelOptionCategoryCode();

	/**
	 * @return the carModelOptionCategoryName
	 */
	String getCarModelOptionCategoryName();

}

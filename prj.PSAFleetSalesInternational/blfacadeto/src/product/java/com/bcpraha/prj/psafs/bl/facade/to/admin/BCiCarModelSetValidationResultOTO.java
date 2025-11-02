package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetValidationResultOTO}
 * </p>
 * <p>
 * Description: Car model set validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.06.2018 12:01
 */
@PlTO
public interface BCiCarModelSetValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is valid
	 */
	boolean isValid();

	/**
	 * @return invalid car model id list
	 */
	List<BCcDataId> getInvalidCarModelIdList();

	/**
	 * @return message
	 */
	@Valid
	BCiMessageOTO getMessage();

}

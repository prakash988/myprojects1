package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeITO}
 * </p>
 * <p>
 * Description: Car model attriubte ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2018 13:04
 */
@PlTO
public interface BCiCarModelAttributeITO extends BCiInputDataObject {

	/**
	 * @return car model attribute assignment type
	 */
	@NotNull
	BCnCarModelAttributeAssignmentType getCarModelAttributeAssignmentType();

	/**
	 * @return value list
	 */
	List<String> getValueList();

}

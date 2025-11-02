package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeTestParameter}
 * </p>
 * <p>
 * Description: Car model attribute test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.07.2018 12:11
 */
public interface BCiCarModelAttributeTestParameter {

	/**
	 * @return assignment type
	 */
	BCnCarModelAttributeAssignmentType getAssignmentType();

	/**
	 * @return attribute type
	 */
	BCnCarModelAttributeType getCarModelAttributeType();

	/**
	 * @return value list
	 */
	List<String> getValueList();

}

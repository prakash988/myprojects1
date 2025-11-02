package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;

/**
 * <p>
 * Title: {@link BCcCarModelAttributeTestParameter}
 * </p>
 * <p>
 * Description: car model attribute test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.07.2018 12:15
 */
public class BCcCarModelAttributeTestParameter implements BCiCarModelAttributeTestParameter {

	private final BCnCarModelAttributeAssignmentType assignmentType;
	private final BCnCarModelAttributeType carModelAttributeType;
	private final List<String> valueList;

	/**
	 * Car model attriubte test parameter
	 *
	 * @param aAssignmentType assignment type
	 * @param aCarModelAttributeType attribute type
	 * @param aValueList value list
	 */
	public BCcCarModelAttributeTestParameter(
			BCnCarModelAttributeAssignmentType aAssignmentType,
			BCnCarModelAttributeType aCarModelAttributeType,
			List<String> aValueList) {

		assignmentType = aAssignmentType;
		carModelAttributeType = aCarModelAttributeType;
		valueList = aValueList;
	}

	/**
	 * Car model attriubte test parameter
	 *
	 * @param aAssignmentType assignment type
	 * @param aCarModelAttributeType attribute type
	 * @param aValues value list
	 */
	public BCcCarModelAttributeTestParameter(
			BCnCarModelAttributeAssignmentType aAssignmentType,
			BCnCarModelAttributeType aCarModelAttributeType,
			String... aValues) {

		assignmentType = aAssignmentType;
		carModelAttributeType = aCarModelAttributeType;

		if (aValues != null && aValues.length > 0) {
			valueList = Arrays.asList(aValues);
		}
		else {
			valueList = Collections.emptyList();
		}
	}

	/**
	 * Gets assignmentType
	 *
	 * @return value of assignmentType
	 */
	@Override
	public BCnCarModelAttributeAssignmentType getAssignmentType() {
		return assignmentType;
	}

	/**
	 * Gets carModelAttributeType
	 *
	 * @return value of carModelAttributeType
	 */
	@Override
	public BCnCarModelAttributeType getCarModelAttributeType() {
		return carModelAttributeType;
	}

	/**
	 * Gets valueList
	 *
	 * @return value of valueList
	 */
	@Override
	public List<String> getValueList() {
		return valueList;
	}
}

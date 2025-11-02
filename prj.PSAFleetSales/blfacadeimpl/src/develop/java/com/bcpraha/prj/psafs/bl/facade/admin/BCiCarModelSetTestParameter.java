package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarModelSetTestParameter}
 * </p>
 * <p>
 * Description: Car model test parameter.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 1.6.2018 13:29
 */
public interface BCiCarModelSetTestParameter extends BCiExpectedExceptionsProvider<BCiCarModelSetExpectedExceptions> {

	/**
	 * @return expected car model set count
	 */
	Integer getExpectedCarModelSetCount();

	/**
	 * @return car model set ID
	 */
	BCcDataId getCarModelSetId();

	/**
	 * @return car model set code
	 */
	String getExpectedCarModelSetCodeForCreation();

	/**
	 * @return car model set code
	 */
	String getExpectedCarModelSetCodeForModification();

	/**
	 * @return car model ID List
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * @return if car model Id list is valid for this set
	 */
	boolean getExpectedCarModelSetIsValid();

	/**
	 * @return invalid car model Id list for validation
	 */
	List<BCcDataId> getExpectedInvalidCarModelIdList();

	/**
	 * @return condition template test parameter
	 */
	BCiCarModelSetConditionTemplateTestParameter getCarModelSetConditionTemplateTestParameter();
}

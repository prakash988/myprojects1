package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarModelTestParameter}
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
 * @date 31.5.2018 12:43
 */
public interface BCiCarModelTestParameter extends BCiExpectedExceptionsProvider<BCiCarModelExpectedExceptions> {

	/**
	 * @return validate car model set test parameter
	 */
	BCiValidateCarModelSetTestParameter getValidateCarModelSetTestParameter();

	/**
	 * @return expected car model count
	 */
	Integer getExpectedCarModelCount();

	/**
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car line id
	 */
	BCcDataId getCarLineId();

	/**
	 * @return car model attribute test paramter list
	 */
	List<BCiCarModelAttributeTestParameter> getCarModelAttributeTestParameterList();

	/**
	 * @return car model code
	 */
	String getExpectedCarModelCodeForCreation();

	/**
	 * @return car model code
	 */
	String getExpectedCarModelCodeForModification();

}

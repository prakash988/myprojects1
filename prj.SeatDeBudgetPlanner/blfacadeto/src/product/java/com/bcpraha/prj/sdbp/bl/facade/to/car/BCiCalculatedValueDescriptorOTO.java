package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCalculatedValueDescriptorOTO}
 * </p>
 * <p>
 * Description: Calculated value descriptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 20:23
 */
@PlTO
public interface BCiCalculatedValueDescriptorOTO extends BCiOutputDataObject {

	/**
	 * @return initial value
	 */
	String getInitialValue();

	/**
	 * @return result value
	 */
	String getResultValue();

	/**
	 * @return calculation step list
	 */
	@Valid
	List<BCiCalculationFormulaStepOTO> getCalculationFormulaStepList();

}

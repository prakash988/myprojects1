package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolBaseConditionCarModelDetailOTO}
 * </p>
 * <p>
 * Description: Available protocol base condition car model detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2022 17:07
 */
@PlTO
public interface BCiAvailableProtocolBaseConditionCarModelDetailOTO extends BCiOutputDataObject {

	/**
	 * @return car model list
	 */
	List<BCiProtocolBaseConditionCarModelOTO> getAvailableProtocolBaseConditionCarModelList();

}

package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionCommonConditionITO}
 * </p>
 * <p>
 * Description: Common promote action condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.05.2020 13:53
 */
@PlTO
public interface BCiPromoteActionCommonConditionITO<T> extends BCiInputDataObject {

	/**
	 * @return attribute data list
	 */
	List<T> getConditionItemList();

}

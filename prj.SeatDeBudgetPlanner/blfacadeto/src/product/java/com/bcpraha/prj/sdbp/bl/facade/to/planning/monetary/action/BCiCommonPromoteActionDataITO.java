package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonPromoteActionDataITO}
 * </p>
 * <p>
 * Description: Promote action data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.02.2020 15:36
 */
public interface BCiCommonPromoteActionDataITO<T extends BCiPromoteActionITO, S extends BCiPromoteActionVersionITO>
		extends BCiInputDataObject {

	/**
	 * @return promote action
	 */
	@Valid
	@NotNull
	T getPromoteAction();

	/**
	 * @return promote action version OTO
	 */
	@Valid
	@NotNull
	S getPromoteActionVersion();

}

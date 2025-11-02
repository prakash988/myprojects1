package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiTocContextDataOTO}
 * </p>
 * <p>
 * Description: Term of conditions context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 14:26
 */
@PlTO
public interface BCiTocContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return agreement code
	 */
	@NotNull
	String getTocCode();

}

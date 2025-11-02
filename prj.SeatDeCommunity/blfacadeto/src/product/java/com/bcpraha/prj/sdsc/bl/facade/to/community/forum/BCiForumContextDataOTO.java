package com.bcpraha.prj.sdsc.bl.facade.to.community.forum;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiForumContextDataOTO}
 * </p>
 * <p>
 * Description: Forum context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.12.2018 16:20
 */
@PlTO
public interface BCiForumContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return forum id
	 */
	@NotNull
	BCcDataId getForumId();
}

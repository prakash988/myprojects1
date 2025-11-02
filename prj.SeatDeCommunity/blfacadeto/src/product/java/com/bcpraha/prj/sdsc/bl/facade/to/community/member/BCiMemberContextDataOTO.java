package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiMemberContextDataOTO}
 * </p>
 * <p>
 * Description: The member context OTO (for view or widget)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.12.2018 19:52
 */
@PlTO
public interface BCiMemberContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the member
	 */
	@NotNull
	BCcDataId getMemberId();

}

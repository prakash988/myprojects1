package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiActivityContextDataOTO}
 * </p>
 * <p>
 * Description: Member activity context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.05.2019 9:47
 */
@PlTO
public interface BCiActivityContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the member
	 */
	BCcDataId getMemberId();

}

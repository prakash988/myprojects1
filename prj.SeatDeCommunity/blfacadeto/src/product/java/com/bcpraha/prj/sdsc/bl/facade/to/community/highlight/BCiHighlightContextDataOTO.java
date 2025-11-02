package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiHighlightContextDataOTO}
 * </p>
 * <p>
 * Description: Highlight context data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.03.2019 10:41
 */
@PlTO
public interface BCiHighlightContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the highlight
	 */
	@NotNull
	BCcDataId getHighlightId();

}

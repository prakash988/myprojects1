package com.bcpraha.prj.sdsc.bl.facade.to.community.highlight;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.community.highlight.BCiHighlightItemOTO;

/**
 * <p>
 * Title: {@link BCiHighlightBrowseViewOTO}
 * </p>
 * <p>
 * Description: Highlight browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 9:38
 */
@PlTO
public interface BCiHighlightBrowseViewOTO extends BCiBaseDataListOTO<BCiHighlightItemOTO> {

	/* Action permissions */

	/**
	 * @return highlight creation permission level
	 */
	BCnPermissionLevel getHighlightCreationPermissionLevel();
}

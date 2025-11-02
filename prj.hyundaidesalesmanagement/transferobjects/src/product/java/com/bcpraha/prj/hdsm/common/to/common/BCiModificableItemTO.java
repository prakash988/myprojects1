package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.grid.enums.BCnListItemState;

/**
 * <p>
 * Title: {@link BCiModificableItemTO}
 * </p>
 * <p>
 * Description: BCiModificableItemTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 12:47
 */
@PlTO
public interface BCiModificableItemTO extends BCiSmartDataObject {
	/**
	 * @return state of list item (flag if the object (in the list) was created, updated, deleted or
	 *         unchanged)
	 */
	BCnListItemState getObjectState();
}

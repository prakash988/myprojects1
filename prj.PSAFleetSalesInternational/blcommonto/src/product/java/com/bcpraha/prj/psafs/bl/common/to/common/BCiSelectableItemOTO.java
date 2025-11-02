package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSelectableItemOTO}
 * </p>
 * <p>
 * Description: Selectable item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.06.2019 9:51
 */
@BlTO
@PlTO
public interface BCiSelectableItemOTO extends BCiOutputDataObject {

	/**
	 * @return <code>true</code> if the item is selected in the grid
	 */
	Boolean getIsSelected();

}

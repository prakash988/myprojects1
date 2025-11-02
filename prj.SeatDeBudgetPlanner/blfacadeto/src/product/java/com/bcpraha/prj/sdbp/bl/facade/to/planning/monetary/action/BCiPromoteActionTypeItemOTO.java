package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionTypeItemOTO}
 * </p>
 * <p>
 * Description: Promote action type item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.02.2020 15:47
 */
@PlTO
public interface BCiPromoteActionTypeItemOTO extends BCiOutputDataObject {

	/**
	 * @return promote action type id
	 */
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return promote action type name
	 */
	String getPromoteActionTypeName();

}

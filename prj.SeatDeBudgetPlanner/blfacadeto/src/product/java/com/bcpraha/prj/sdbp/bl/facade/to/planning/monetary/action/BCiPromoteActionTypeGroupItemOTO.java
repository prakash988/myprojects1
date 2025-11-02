package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionTypeGroupItemOTO}
 * </p>
 * <p>
 * Description: Promote action group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.02.2020 15:45
 */
@PlTO
public interface BCiPromoteActionTypeGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return promote action group code
	 */
	String getPromoteActionGroupCode();

	/**
	 * @return promote action group name
	 */
	String getPromoteActionGroupName();

	/**
	 * @return promote action type list
	 */
	@Valid
	List<BCiPromoteActionTypeItemOTO> getPromoteActionTypeList();

}

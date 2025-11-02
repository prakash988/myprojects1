package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPublishedPromoteActionFilterITO}
 * </p>
 * <p>
 * Description: the published promote action filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.10.2023
 */
@PlTO
public interface BCiPublishedPromoteActionFilterITO extends BCiInputDataObject {

	/**
 	 * @return the start date of the "published date" filter
	 */
	@NotNull
	Date getPublishedSince();

	/**
	 * @return the end date of the "published date" filter
	 */
	@NotNull
	Date getPublishedUntil();

}

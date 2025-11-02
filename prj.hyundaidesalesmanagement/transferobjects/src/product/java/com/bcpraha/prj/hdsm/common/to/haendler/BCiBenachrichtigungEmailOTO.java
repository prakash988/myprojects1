package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailOTO}
 * </p>
 * <p>
 * Description: BCiSMPEmailOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 8:47
 */
public interface BCiBenachrichtigungEmailOTO extends BCiOutputDataObject {
	/**
	 * @return the list of haendlers
	 */
	List<BCiBenachrichtigungEmailRegionOTO> getRegionList();
}

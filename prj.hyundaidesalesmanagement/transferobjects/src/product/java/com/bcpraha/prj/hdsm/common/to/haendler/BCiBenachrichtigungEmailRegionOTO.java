package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailRegionOTO}
 * </p>
 * <p>
 * Description: BCiSMPEmailRegionOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 8:39
 */
@BlTO
public interface BCiBenachrichtigungEmailRegionOTO extends BCiOutputDataObject {
	/**
	 * Gets regionId
	 *
	 * @return id region
	 */
	Long getIdRegion();

	/**
	 * @return the region name
	 */
	String getRegion();

	/**
	 * @return the region emails
	 */
	List<String> getRegionEmails();

	/**
	 * @return the list of haendlers
	 */
	List<BCiBenachrichtigungEmailDistriktOTO> getDistriktList();
}

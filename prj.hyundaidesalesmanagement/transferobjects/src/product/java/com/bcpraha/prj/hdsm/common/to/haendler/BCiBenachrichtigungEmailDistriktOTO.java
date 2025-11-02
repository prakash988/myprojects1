package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailDistriktOTO}
 * </p>
 * <p>
 * Description: BCiSMPEmailDistriktOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 8:36
 */
@BlTO
public interface BCiBenachrichtigungEmailDistriktOTO extends BCiOutputDataObject {

	/**
	 * Gets regionId
	 *
	 * @return id distrikt
	 */
	Long getIdDistrikt();

	/**
	 * @return the distrikt coe
	 */
	String getDistriktCode();

	/**
	 * @return the distrikt emails
	 */
	List<String> getDistriktEmails();

	/**
	 * @return the list of haendlers
	 */
	List<BCiBenachrichtigungEmailHaendlerOTO> getHaendlerList();
}

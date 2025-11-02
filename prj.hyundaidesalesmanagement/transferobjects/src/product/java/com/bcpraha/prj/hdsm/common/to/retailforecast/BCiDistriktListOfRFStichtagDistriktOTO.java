package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;

/**
 * <p>
 * Title: {@link BCiDistriktListOfRFStichtagDistriktOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.02.2021 17:21
 */
public interface BCiDistriktListOfRFStichtagDistriktOTO extends BCiOutputDataObject {
	/**
	 * @return status
	 */
	BCnRFStichtagDistriktStatus getStatus();

	/**
	 * @return distrikt code
	 */
	String getCode();

	/**
	 * @return ConfirmationDate
	 */
	Date getConfirmationDate();

	/**
	 * @return Username
	 */
	String getUsername();

	/**
	 * @return IdDistrikt
	 */
	Long getIdDistrikt();

	/**
	 * @return IdRegion
	 */
	Long getIdRegion();
}

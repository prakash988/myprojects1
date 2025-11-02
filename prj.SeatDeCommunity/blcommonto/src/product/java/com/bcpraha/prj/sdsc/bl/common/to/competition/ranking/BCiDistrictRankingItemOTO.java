package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDistrictRankingItemOTO}
 * </p>
 * <p>
 * Description: District ranking item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 15:54
 */
@PlTO(idProperty = "districtId")
@BlTO
public interface BCiDistrictRankingItemOTO extends BCiCommonRankingItemOTO {

	/**
	 * Gets identifier of the district
	 *
	 * @return identifier of the district
	 */
	BCcDataId getDistrictId();

	/**
	 * Gets district name
	 *
	 * @return district name
	 */
	String getDistrictName();

	/**
	 * Gets region name
	 *
	 * @return region name
	 */
	String getRegionName();

	/**
	 * Gets salesmen count in the district
	 *
	 * @return salesmen count in the district
	 */
	Integer getSalesmenCount();

}

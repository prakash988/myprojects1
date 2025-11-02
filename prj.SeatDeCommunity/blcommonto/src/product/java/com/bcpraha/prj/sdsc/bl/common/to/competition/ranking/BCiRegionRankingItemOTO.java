package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiRegionRankingItemOTO}
 * </p>
 * <p>
 * Description: Region ranking item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 15:56
 */
@PlTO(idProperty = "regionId")
@BlTO
public interface BCiRegionRankingItemOTO extends BCiCommonRankingItemOTO {

	/**
	 * Gets identifier of the region
	 *
	 * @return identifier of the region
	 */
	BCcDataId getRegionId();

	/**
	 * Gets region name
	 *
	 * @return region name
	 */
	String getRegionName();

	/**
	 * Gets salesmen count in the region
	 *
	 * @return salesmen count in the region
	 */
	Integer getSalesmenCount();

}

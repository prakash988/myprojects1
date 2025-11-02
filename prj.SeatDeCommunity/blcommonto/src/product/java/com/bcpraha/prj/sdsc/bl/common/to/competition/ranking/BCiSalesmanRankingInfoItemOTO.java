package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiSalesmanRankingInfoItemOTO}
 * </p>
 * <p>
 * Description: Salesman ranking info item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.12.2018 10:31
 */
@BlTO
public interface BCiSalesmanRankingInfoItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the salesman
	 *
	 * @return identifier of the salesman
	 */
	BCcDataId getSalesmanId();

	/**
	 * Gets current total points
	 *
	 * @return current total points
	 */
	Integer getTotalPoints();

}

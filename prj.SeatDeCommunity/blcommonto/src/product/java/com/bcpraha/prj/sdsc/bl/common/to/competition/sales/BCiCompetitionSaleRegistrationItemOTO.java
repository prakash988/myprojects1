package com.bcpraha.prj.sdsc.bl.common.to.competition.sales;

import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;

/**
 * <p>
 * Title: {@link BCiCompetitionSaleRegistrationItemOTO}
 * </p>
 * <p>
 * Description: Salesman sale registration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:47
 */
@BlTO
@PlTO(idProperty = "saleRegistrationId")
public interface BCiCompetitionSaleRegistrationItemOTO extends BCiSaleRegistrationItemOTO {

	/**
	 * Gets current total points
	 *
	 * @return current total points
	 */
	Integer getPoints();

	/**
	 * Gets the current total number of coins
	 *
	 * @return the current total number of coins
	 */
	Integer getCoins();

}

package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiSaleRegistrationStatisticsItemOTO}</p>
 * <p>Description: Sale registration statistics item TO</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2620 $
 * @date 23.1.2011 23:35:23
 */

@PlTO
public interface BCiSaleRegistrationStatisticsItemOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * Name of the sales competition
	 *
	 * @return name of the sales competition
	 */
	String getCompetitionName();

	/**
	 * Gets state of the sale registration
	 *
	 * @return state of the sale registration
	 */
	BCnSaleRegistrationEvaluationState getSaleRegistrationEvaluationState();

	/**
	 * Gets points in case of state {@link BCnSaleRegistrationEvaluationState#VALID_WITH_ASSIGNED_POINTS}. Otherwise returns <code>null</code>.
	 *
	 * @return Points for the sale registration in the context of the sales competition
	 */
	Integer getPoints();

	/**
	 * Gets list of all reasons why the registration is invalid or why the points can not be assigned. Returns <code>null</code> when the state is
	 * {@link BCnSaleRegistrationEvaluationState#VALID_WITH_ASSIGNED_POINTS}
	 *
	 * @return Array of all reasons
	 */
	String[] getReasons();

}

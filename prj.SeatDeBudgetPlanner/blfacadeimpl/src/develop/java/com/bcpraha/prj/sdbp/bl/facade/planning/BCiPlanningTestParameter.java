package com.bcpraha.prj.sdbp.bl.facade.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;

/**
 * <p>
 * Title: {@link BCiPlanningTestParameter}
 * </p>
 * <p>
 * Description: promote action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2019 11:41 AM
 */
public interface BCiPlanningTestParameter extends BCiCommonTestParameter {

	/**
	 * @return monthly planning instrument id
	 */
	BCcDataId getMonthlyPlanningInstrumentId();

	/**
	 * @return monthly planning instrument input id
	 */
	BCcDataId getMonthlyPlanningInstrumentInputId();

	/**
	 * @return forecast planning instrument id
	 */
	BCcDataId getForecastPlanningInstrumentId();

	/**
	 * @return forecast planning instrument input id
	 */
	BCcDataId getForecastPlanningInstrumentInputId();

	/**
	 * @return planning sheet id
	 */
	BCcDataId getPlanningSheetId();

	/**
	 * @return planning item type
	 */
	BCnPlanningItemType getPlanningItemType();

	/**
	 * @return planning item id
	 */
	BCcDataId getPlanningItemId();

	/**
	 * @return expected planning year count
	 */
	int getExpectedPlanningYearCount();

	/**
	 * @return expected planning item count
	 */
	int getExpectedPlanningItemCount();

	/**
	 * @return planning expected exceptions
	 */
	BCiPlanningExpectedExceptions getExpectedExceptions();
}

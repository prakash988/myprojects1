package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestOverviewOTO}
 * </p>
 * <p>
 * Description: Protocol request overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.02.2021 13:07
 */
@PlTO
public interface BCiProtocolRequestOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return owner assigment filter
	 */
	BCiOwnerAssignmentFilterOTO getOwnerAssignmentFilter();

	/**
	 * @return one day old protocol requests
	 */
	@Valid
	BCiProtocolRequestOverviewItemOTO getOneDayOldProtocolRequests();

	/**
	 * @return two days old protocol requests
	 */
	@Valid
	BCiProtocolRequestOverviewItemOTO getTwoDaysOldProtocolRequests();

	/**
	 * @return three days old protocol requests
	 */
	@Valid
	BCiProtocolRequestOverviewItemOTO getThreeDaysOldProtocolRequests();

	/**
	 * @return more days old protocol requests
	 */
	@Valid
	BCiProtocolRequestOverviewItemOTO getMoreDaysOldProtocolRequests();

	/**
	 * @return status dependent overview items
	 */
	@Valid
	List<BCiProtocolRequestOverviewItemOTO> getProtocolRequestStatusOverviewList();

	/**
	 * @return permission level for accessing protocol request list
	 */
	BCnPermissionLevel getViewProtocolRequestListPermissionLevel();

}

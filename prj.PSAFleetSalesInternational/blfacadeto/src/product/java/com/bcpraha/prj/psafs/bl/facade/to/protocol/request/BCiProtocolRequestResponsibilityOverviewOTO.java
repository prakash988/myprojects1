package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolRequestResponsibilityOverviewOTO}
 * </p>
 * <p>
 * Description: Protocol request responsibility overview OTO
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
public interface BCiProtocolRequestResponsibilityOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return owner user
	 */
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * @return one day old protocol requests
	 */
	@Valid
	BCiProtocolRequestResponsibilityOverviewItemOTO getOneDayOldProtocolRequests();

	/**
	 * @return two days old protocol requests
	 */
	@Valid
	BCiProtocolRequestResponsibilityOverviewItemOTO getTwoDaysOldProtocolRequests();

	/**
	 * @return three days old protocol requests
	 */
	@Valid
	BCiProtocolRequestResponsibilityOverviewItemOTO getThreeDaysOldProtocolRequests();

	/**
	 * @return more days old protocol requests
	 */
	@Valid
	BCiProtocolRequestResponsibilityOverviewItemOTO getMoreDaysOldProtocolRequests();

	/**
	 * @return permission level for accessing protocol request list
	 */
	BCnPermissionLevel getViewProtocolRequestListPermissionLevel();

}

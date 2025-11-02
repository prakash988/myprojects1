package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisFilterOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis filter OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.11.2023 23:20
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisFilterOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO {

	/**
	 * @return the scoring group
	 */
	BCiKeyValueOTO<BCcDataId, String> getScoringGroup();

	/**
	 * @return the associated car model set with the selected scoring group
	 */
	String getCarModelSetName();

	/**
	 * @return scoring group change request id
	 */
	BCcDataId getScoringGroupChangeRequestId();

	/**
	 * Gets change timestamp
	 *
	 * @return change timestamp
	 */
	Long getScoringGroupChangeRequestChangeTimestamp();

	/**
	 * @return number of days the current base conditions are active
	 */
	Integer getCurrentBaseConditionsActiveInDays();

	/**
	 * @return show warning
	 */
	boolean isCurrentBaseConditionsActiveInDaysWarning();

	/**
	 * @return scoring group splitted by user name
	 */
	String getScoringGroupSplittedByUserName();

	/**
	 * @return scoring group splitted at
	 */
	Date getScoringGroupSplittedAt();

	/**
	 * @return next base condition valid since
	 */
	Date getFollowupProtocolBaseConditionValidSince();

	/**
	 * @return show warning
	 */
	boolean isCurrentScoringGroupAlreadySplittedWarning();

	/* Permissions */

	/**
	 * @return permission level for "scoring group change request viewing"
	 */
	BCnPermissionLevel getScoringGroupChangeRequestViewingPermissionLevel();

	/**
	 * @return permission level for "scoring group change request creation"
	 */
	BCnPermissionLevel getScoringGroupChangeRequestCreationPermissionLevel();

	/**
	 * @return permission level for "scoring group change request execution"
	 */
	BCnPermissionLevel getScoringGroupChangeRequestExecutionPermissionLevel();

	/**
	 * @return permission level for "scoring group change request cancellation"
	 */
	BCnPermissionLevel getScoringGroupChangeRequestCancellationPermissionLevel();

	/**
	 * @return permission level for "protocol solicitation analysis tree data viewing"
	 */
	BCnPermissionLevel getProtocolSolicitationAnalysisTreeDataViewingPermissionLevel();
}

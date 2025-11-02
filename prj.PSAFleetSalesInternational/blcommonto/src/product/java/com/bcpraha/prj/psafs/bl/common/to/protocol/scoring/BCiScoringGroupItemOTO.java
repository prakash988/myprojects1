package com.bcpraha.prj.psafs.bl.common.to.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiScoringGroupItemOTO}
 * </p>
 * <p>
 * Description: Scoring group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 9:52
 */
@BlTO
@PlTO(idProperty = "scoringGroupId")
public interface BCiScoringGroupItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the scoringGroupCode
	 */
	String getScoringGroupCode();

	/**
	 * @return the scoringGroupName
	 */
	String getScoringGroupName();

	/**
	 * @return the carModelSetCode
	 */
	String getCarModelSetCode();

	/**
	 * @return the carModelSetName
	 */
	String getCarModelSetName();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the state
	 */
	BCnScoringGroupState getState();

	/**
	 * @return the protocolTypeCount
	 */
	Integer getProtocolTypeCount();

	/**
	 * @return the automaticScoringAllowed
	 */
	boolean isAutomaticScoringAllowed();

	/**
	 * @return the defaultProtocolValidityType
	 */
	BCnProtocolValidityType getDefaultProtocolValidityType();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();
}

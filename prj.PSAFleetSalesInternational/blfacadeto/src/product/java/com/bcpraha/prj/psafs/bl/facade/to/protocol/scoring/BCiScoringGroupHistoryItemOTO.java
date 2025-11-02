package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;

/**
 * <p>
 * Title: {@link BCiScoringGroupHistoryItemOTO}
 * </p>
 * <p>
 * Description: Scoring group history item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2023 11:33
 */
@PlTO(idProperty = "scoringGroupHistoryId")
public interface BCiScoringGroupHistoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return scoring group history id
	 */
	BCcDataId getScoringGroupHistoryId();

	/**
	 * @return scoring group name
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
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return scoring group state
	 */
	BCnScoringGroupState getScoringGroupState();

	/**
	 * @return solicitation order
	 */
	Integer getSolicitationOrder();

	/**
	 * @return is automatic scoring allowed
	 */
	boolean isAutomaticScoringAllowed();

	/**
	 * @return is automatic scoring allowed for default level
	 */
	boolean isAutomaticProtocolApprovalForDefaultLevelAllowed();

	/**
	 * @return the min forced manual solicitation scoring point threshold
	 */
	BigDecimal getMinForcedManualSolicitationScoringPointThreshold();

	/**
	 * @return promo code selection type list
	 */
	BCnScoringGroupPromoCodeSelectionType getPromoCodeSelectionType();

	/**
	 * @return default protocol validity type
	 */
	BCnProtocolValidityType getDefaultProtocolValidityType();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/**
	 * @return protocol type name value map
	 */
	Map<String, String> getProtocolTypeNameValueMap();

	/**
	 * @return protocol type points from value map
	 */
	Map<String, BigDecimal> getProtocolTypePointsFromValueMap();

}

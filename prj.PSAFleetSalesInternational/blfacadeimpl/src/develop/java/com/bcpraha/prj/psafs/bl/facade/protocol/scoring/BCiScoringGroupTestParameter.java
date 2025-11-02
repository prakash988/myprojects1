package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;

/**
 * <p>
 * Title: {@link BCiScoringGroupTestParameter}
 * </p>
 * <p>
 * Description: BCiScoringGroupTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 14:44
 */
public interface BCiScoringGroupTestParameter extends BCiExpectedExceptionsProvider<BCiScoringGroupExpectedExceptions> {

	/**
	 * @return identifier of the scoring group
	 */
	BCcDataId getScoringGroupId();

	/**
	 * @return identifier of the market
	 */
	BCcDataId getMarketId();

	/**
	 * @return identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * @return identifier of the mandant
	 */
	BCcDataId getCarModelSetId();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return automatic scoring allowed
	 */
	boolean isAutomaticScoringAllowed();

	/**
	 * @return min forced manual solicitation scoring point threshold
	 */
	BigDecimal getMinForcedManualSolicitationScoringPointThreshold();

	/**
	 * @return scoring group promo code selection type
	 */
	BCnScoringGroupPromoCodeSelectionType getScoringGroupPromoCodeSelectionType();

	/**
	 * Gets the scoring group filtering condition
	 *
	 * @return the scoring group filtering condition
	 */
	BCcFilterBinaryCondition<?> getScoringGroupFilterCondition();

	/**
	 * @return protocol type id list
	 */
	List<BCcDataId> getProtocolTypeIdList();

	/**
	 * @return protocol base condition id list
	 */
	List<BCcDataId> getProtocolBaseConditionIdList();

	/**
	 * Gets expected number of found scoring groups
	 *
	 * @return expected number of found scoring groups
	 */
	Integer getExpectedScoringGroupCount();

	/**
	 * @return expected valid since
	 */
	Date getExpectedValidSince();

	/**
	 * @return expected valid until
	 */
	Date getExpectedValidUntil();

	/**
	 * @return expected car model set id
	 */
	BCcDataId getExpectedCarModelSetId();

	/**
	 * @return expected success
	 */
	boolean getExpectedSuccess();

	/**
	 * Gets expected number of availble protocol types
	 *
	 * @return expected number of availble protocol types
	 */
	Integer getExpectedProtocolTypeCount();

}

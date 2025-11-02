package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiScoringGroupChangeRequestTestParameter}
 * </p>
 * <p>
 * Description: Scoring group change request test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 22.11.2023 11:16
 */
public interface BCiScoringGroupChangeRequestTestParameter {

	/**
	 * Gets the market id
	 *
	 * @return the market id
	 */
	BCcDataId getMarketId();

	/**
	 * Gets the mandant id
	 *
	 * @return the mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * Gets the scoring group id
	 *
	 * @return the scoring group id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * Gets the scoring group protocol type id
	 *
	 * @return the scoring group protocol type id
	 */
	BCcDataId getScoringGroupProtocolTypeId();

	/**
	 * Gets the scoring level corresponding to the scoring group protocol type
	 *
	 * @return the scoring level
	 */
	Integer getScoringLevel();

	/**
	 * Gets the car model set id
	 *
	 * @return the car model set id
	 */
	BCcDataId getCarModelSetId();

	/**
	 * Gets the car model id
	 *
	 * @return the car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * Gets the discount
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * Gets expected exceptions
	 *
	 * @return expected exceptions
	 */
	BCiScoringGroupChangeRequestExpectedExceptions getExpectedExceptions();

}

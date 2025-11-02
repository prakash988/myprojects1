package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationExportType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationProtocolLevel;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationTestParameter}
 * </p>
 * <p>
 * Description: Protocol authorization test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:05 AM
 */
public interface BCiProtocolAuthorizationTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolAuthorizationExpectedExceptions> {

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
	 * @return protocol authorization type
	 */
	BCnProtocolAuthorizationType getProtocolAuthorizationType();

	/**
	 * @return the protocol authorization level
	 */
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return the protocol behavior
	 */
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return the protocol level
	 */
	BCnProtocolAuthorizationProtocolLevel getProtocolLevel();

	/**
	 * @return the type of the restriction value (percentage / amount)
	 */
	BCnProtocolAuthorizationRestrictionType getProtocolAuthorizationRestrictionType();

	/**
	 * @return true, if only active promo codes are considered
	 */
	boolean isOnlyActivePromoCodes();

	/**
	 * @return true, if unused promo codes are also considered
	 */
	boolean isUnusedPromoCodesIncluded();

	/**
	 * @return reference date
	 */
	Date getProtocolBaseConditionReferenceDate();

	/**
	 * @return export type
	 */
	BCnProtocolAuthorizationExportType getExportType();

	/**
	 * Gets expected number of found protocol authorization car models
	 *
	 * @return expected number of found protocol authorization car models
	 */
	Integer getExpectedProtocolAuthorizationCarModelCount();


	/* Protocol authorization restriction */

	/**
	 * Gets the protocol authorization restriction id
	 *
	 * @return the protocol authorization restriction id
	 */
	BCcDataId getProtocolAuthorizationRestrictionId();

	/**
	 * @return identifier of the protocol authorization car model
	 */
	BCcDataId getProtocolAuthorizationCarModelId();

	/**
	 * @return identifier of the promo code
	 */
	BCcDataId getPromoCodeId();

	/**
	 * @return restriction value type
	 */
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return the restriction value
	 */
	BigDecimal getRestrictionValue();

	/**
	 * @return if protocol authorization should be encoded (created) or not
	 */
	boolean encodeProtocolAuthorizationRestrictionId();

	/**
	 * Gets expected number of found protocol authorization restriction history items
	 *
	 * @return expected number of found protocol authorization restriction history items
	 */
	Integer getExpectedProtocolAuthorizationRestrictionHistoryCount();

	/**
	 * Gets expected number of found protocol authorization inconsistency items
	 *
	 * @return expected number of found protocol authorization inconsistency items
	 */
	Integer getExpectedProtocolAuthorizationInconsistencyCount();


	/* Protocol authorization data import */

	/**
	 * Gets protocol authorization data file name for import
	 *
	 * @return protocol authorization data file name
	 */
	String getImportProtocolAuthorizationDataFileName();

}

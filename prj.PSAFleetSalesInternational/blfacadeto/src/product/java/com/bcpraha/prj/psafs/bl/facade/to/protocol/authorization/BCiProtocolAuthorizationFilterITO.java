package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationFilterITO}
 * </p>
 * <p>
 * Description: The protocol authorization filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.10.2021 16:42
 */
@PlTO
public interface BCiProtocolAuthorizationFilterITO extends BCiInputDataObject {

	/**
	 * @return market id
	 */
	@NotNull
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@NotNull
	BCcDataId getMandantId();

	/**
	 * @return protocol authorization type
	 */
	@NotNull
	BCnProtocolAuthorizationType getProtocolAuthorizationType();

	/**
	 * @return the protocol authorization level
	 */
	@NotNull
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return the protocol behavior
	 */
	@NotNull
	BCnProtocolBehavior getProtocolBehavior();

	/**
	 * @return the protocol level
	 */
	@NotNull
	BCnProtocolAuthorizationProtocolLevel getProtocolLevel();

	/**
	 * @return the type of the restriction value (percentage / amount)
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionType getRestrictionType();

	/**
	 * @return true, if only active promo codes are considered
	 */
	boolean isOnlyActivePromoCodes();

	/**
	 * @return true, if unused promo codes are also considered
	 */
	boolean isUnusedPromoCodesIncluded();

	/**
	 * @return is protocol base condition filter active
	 */
	boolean isProtocolBaseConditionFilterActive();

	/**
	 * @return base condition reference date
	 */
	Date getProtocolBaseConditionReferenceDate();

	/**
	 * @return export type
	 */
	@NotNull
	BCnProtocolAuthorizationExportType getExportType();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationRestrictionConflictOTO}
 * </p>
 * <p>
 * Description: protocol authorization restriction conflict OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.10.2021 15:08
 */
@PlTO
public interface BCiProtocolAuthorizationRestrictionConflictOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol authorization level
	 */
	@NotNull
	BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel();

	/**
	 * @return the maximal value for the authorization level
	 */
	@NotNull
	/* HPTASK simon.kohout 29.04.2022 10:34 max/min? */
	BigDecimal getMaximalRestrictionValue();

	/**
	 * @return the restriction value type
	 */
	@NotNull
	BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();

	/**
	 * @return the currency symbol
	 */
	@NotNull
	String getCurrencySymbol();

}

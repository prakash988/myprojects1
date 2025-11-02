package com.bcpraha.prj.psafs.bl.common.to.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Market system configuration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 13:17
 */
@PlTO(idProperty = "marketId")
@BlTO
public interface BCiMarketSystemConfigurationItemOTO extends BCiOutputDataObject {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * Gets market code.
	 *
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets currency name.
	 *
	 * @return currency name
	 */
	String getCurrencyName();

	/**
	 * Gets preferred language name.
	 *
	 * @return preferred language name
	 */
	String getPreferredLanguageName();

	/**
	 * Gets time zone.
	 *
	 * @return time zone
	 */
	String getTimeZone();

	/**
	 * @return distance unit type
	 */
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * Gets is C1st customer management supported.
	 *
	 * @return is C1st customer management supported
	 */
	boolean isC1stCustomerManagementSupported();

	/**
	 * Gets is protocol management supported.
	 *
	 * @return is protocol management supported
	 */
	boolean isProtocolManagementSupported();

	/**
	 * Gets is financial approval supported.
	 *
	 * @return is financial approval supported
	 */
	boolean isFinancialApprovalSupported();

	/**
	 * Gets is login enabled.
	 *
	 * @return is login enabled
	 */
	boolean isLoginEnabled();
}

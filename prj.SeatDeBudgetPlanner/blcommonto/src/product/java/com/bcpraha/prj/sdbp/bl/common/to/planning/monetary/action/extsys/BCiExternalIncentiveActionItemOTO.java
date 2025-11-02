package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;

/**
 * <p>
 * Title: {@link BCiExternalIncentiveActionItemOTO}
 * </p>
 * <p>
 * Description: External incentive action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 14:01
 */
@BlTO
@PlTO(idProperty = "externalIncentiveActionId")
public interface BCiExternalIncentiveActionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external incentive action id
	 */
	BCcDataId getExternalIncentiveActionId();

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * @return action code
	 */
	String getActionCode();

	/**
	 * @return action name
	 */
	String getActionName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return action state
	 */
	BCnExternalIncentiveActionState getActionState();

	/**
	 * @return account name
	 */
	String getAccountName();

	/**
	 * @return budget name
	 */
	String getBudgetName();

	/**
	 * @return new application count
	 */
	Integer getNewApplicationCount();

	/**
	 * @return new application amount
	 */
	BigDecimal getNewApplicationAmount();

	/**
	 * @return exported application count
	 */
	Integer getExportedApplicationCount();

	/**
	 * @return exported application amount
	 */
	BigDecimal getExportedApplicationAmount();

	/**
	 * @return booked application count
	 */
	Integer getBookedApplicationCount();

	/**
	 * @return booked application amount
	 */
	BigDecimal getBookedApplicationAmount();

	/**
	 * @return declined application count
	 */
	Integer getDeclinedApplicationCount();

	/**
	 * @return declined application amount
	 */
	BigDecimal getDeclinedApplicationAmount();

}


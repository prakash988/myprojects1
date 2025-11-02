package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalBankActionItemOTO}
 * </p>
 * <p>
 * Description: External bank action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 15:27
 */
@BlTO
@PlTO(idProperty = "externalBankActionId")
public interface BCiExternalBankActionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external bank action id
	 */
	BCcDataId getExternalBankActionId();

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

	// external promotion type

	/**
	 * @return responsible user role name
	 */
	String getResponsibleUserRoleName();

	/**
	 * @return invoice recipient user role name
	 */
	String getInvoiceRecipientUserRoleName();

	/**
	 * @return invoice issuer name
	 */
	String getInvoiceIssuerName();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return amount
	 */
	BigDecimal getAmount();

}

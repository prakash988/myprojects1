package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolOverlappingFixReportItemOTO}
 * </p>
 * <p>
 * Description: Protocol overlapping fix result item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2022 16:13
 */
public interface BCiProtocolOverlappingFixReportItemOTO extends BCiOutputDataObject {

	/**
	 * Gets customer code.
	 *
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer legal name.
	 *
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * Gets protocol id.
	 *
	 * @return protocol id
	 */
	String getProtocolCode();

	/**
	 * @return promo codes
	 */
	String getPromoCodes();

	/**
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * Gets original protocol state.
	 *
	 * @return the original protocol state
	 */
	BCnProtocolState getOriginalProtocolState();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets original valid since.
	 *
	 * @return the original valid since
	 */
	Date getOriginalValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets original valid until.
	 *
	 * @return the original valid until
	 */
	Date getOriginalValidUntil();
}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerDataOTO}
 * </p>
 * <p>
 * Description: Protocol mass creation for customer data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2024 13:14
 */
@PlTO
public interface BCiProtocolMassCreationForCustomerDataOTO extends BCiOutputDataObject {

	/**
	 * @return the customer identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

}

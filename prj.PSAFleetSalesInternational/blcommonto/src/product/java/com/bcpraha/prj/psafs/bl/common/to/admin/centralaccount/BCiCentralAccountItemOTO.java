package com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCentralAccountItemOTO}
 * </p>
 * <p>
 * Description: Central account item oto
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.07.2024 10:23
 */
@PlTO(idProperty = "centralAccountId")
@BlTO
public interface BCiCentralAccountItemOTO extends BCiOutputDataObject {

	/**
	 * Retrieves the central account ID.
	 *
	 * @return central account id
	 */
	BCcDataId getCentralAccountId();

	/**
	 * Retrieves the name of the market.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Retrieves the mandant.
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Retrieves the RRDI number.
	 *
	 * @return RRDI number
	 */
	String getRrdiNumber();

	/**
	 * Retrieves the WebDAC number.
	 *
	 * @return WebDAC number
	 */
	String getWebdacNumber();

	/**
	 * Retrieves the name of the account.
	 *
	 * @return account name
	 */
	String getAccountName();

	/**
	 * Retrieves the type of actor.
	 *
	 * @return actor type
	 */
	String getActorType();

	/**
	 * Retrieves the city.
	 *
	 * @return city
	 */
	String getCity();

	/**
	 * Retrieves the zip code.
	 *
	 * @return zip code
	 */
	String getZip();

	/**
	 * Retrieves available sales types
	 *
	 * @return available sales types
	 */
	String getProtocolSalesTypes();

}

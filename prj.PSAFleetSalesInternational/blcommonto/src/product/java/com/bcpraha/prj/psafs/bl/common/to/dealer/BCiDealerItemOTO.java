package com.bcpraha.prj.psafs.bl.common.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiDealerItemOTO}
 * </p>
 * <p>
 * Description: Dealer item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 14:24:04
 */
@PlTO(idProperty = "dealerId")
@BlTO
public interface BCiDealerItemOTO extends BCiOutputDataObject {

	/**
	 * @return the dealerId
	 */
	BCcDataId getDealerId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the webDac
	 */
	String getWebDacNumber();

	/**
	 * @return the webDacOic
	 */
	String getWebDacOic();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 * @return the active flag
	 */
	Boolean getIsActive();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the salesAreaName
	 */
	String getSalesAreaName();

	/**
	 * @return the responsible zone manager user name
	 */
	String getResponsibleZoneManagerUserName();

	/**
	 * @return is scoring tool supported flag
	 */
	Boolean getIsScoringToolSupported();

}

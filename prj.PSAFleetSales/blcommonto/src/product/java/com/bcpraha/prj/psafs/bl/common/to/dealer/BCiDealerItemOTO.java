package com.bcpraha.prj.psafs.bl.common.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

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
 * @date 13.2.2013 14:24:04
 * @version $Rev$
 */
@PlTO(idProperty = "dealerId")
@BlTO
public interface BCiDealerItemOTO extends BCiOutputDataObject {

	/**
	 * @return the dealerId
	 */
	BCcDataId getDealerId();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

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
	 * @return kam sales area name
	 */
	String getKamSalesAreaName();

	/**
	 * @return the salesAreaName
	 */
	String getSalesAreaName();

	/**
	 * @return the responsibleSalesAreaKamUserName
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return the responsibleSalesAreaB2bUserName
	 */
	String getResponsibleSalesAreaB2bUserName();

	/**
	 * @return the usedCarDealerTypeName
	 */
	String getUsedCarDealerTypeName();

}

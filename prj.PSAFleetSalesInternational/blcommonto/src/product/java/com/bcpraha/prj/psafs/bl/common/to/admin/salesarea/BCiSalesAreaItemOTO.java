package com.bcpraha.prj.psafs.bl.common.to.admin.salesarea;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiSalesAreaItemOTO}
 * </p>
 * <p>
 * Description: Sales area item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.06.2021 10:29
 */
@PlTO(idProperty = "salesAreaId")
@BlTO
public interface BCiSalesAreaItemOTO extends BCiOutputDataObject {

	/**
	 * Gets kam district id.
	 *
	 * @return the kam district id
	 */
	BCcDataId getSalesAreaId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return sales area code
	 */
	String getSalesAreaCode();

	/**
	 * @return sales area name
	 */
	String getSalesAreaName();

	/**
	 * @return the business type
	 */
	BCnDealerBusinessType getBusinessType();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return region code
	 */
	String getRegionCode();

	/**
	 * @return region name
	 */
	String getRegionName();

	/**
	 * Gets responsible user name.
	 *
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * Gets is default for zone manager sales area
	 *
	 * @return is default
	 */
	Boolean getIsDefault();

	/**
	 * @return zone manager sales area name
	 */
	String getZoneManagerSalesAreaName();

	/**
	 * @return f2m leaser sales area name
	 */
	String getF2mLeaserSalesAreaName();

	/**
	 * @return slave sales area names
	 */
	String getDealerSalesAreaNames();
}

package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiDealerInfoOTO}
 * </p>
 * <p>
 * Description: Dealer info OTO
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
 * @date 14.2.2013 9:37:35
 */
@PlTO
public interface BCiDealerInfoOTO extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject {

	/**
	 * @return the dealerId
	 */
	BCcDataId getDealerId();

	/**
	 * @return the composite info about this dealer
	 */
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return the main dealer of this dealer. It returns <code>null</code> for "main" dealers
	 */
	BCiKeyValueOTO<BCcDataId, String> getMainDealer();

	/**
	 * @return the dealer activity
	 */
	boolean isActive();

	/**
	 * @return indicates whether the dealer represents the mandant (Peugeot or Citroen dealer) or not
	 */
	boolean isMandantDealer();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the webDac
	 */
	String getWebDacNumber();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	String getStreetNumber();

	/**
	 * @return the street and number
	 */
	String getStreetAndNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the zip and city
	 */
	String getZipAndCity();

	/**
	 * @return the phone
	 */
	String getPhone();

	/**
	 * @return the fax
	 */
	String getFax();

	/**
	 * @return the mobile
	 */
	String getMobile();

	/**
	 * @return the mail
	 */
	String getEmail();

	/**
	 * @return the web page
	 */
	String getWww();

	/**
	 * @return the salesArea
	 */
	BCiKeyValueOTO<BCcDataId, String> getSalesArea();

	/**
	 * @return the salesArea
	 */
	String getSalesAreaName();

	/**
	 * @return the responsible zone manager user id
	 */
	BCcDataId getResponsibleZoneManagerUserId();

	/**
	 * @return the responsible B2B user name
	 */
	String getResponsibleZoneManagerUserName();

	/**
	 * @return Name of the used car dealer type
	 */
	String getUsedCarDealerTypeName();

	/**
	 * Indicates whether the "usedCarDealerTypeName" can be shown or not
	 *
	 * @return permission level for showing the name of the used car dealer type
	 */
	BCnPermissionLevel getViewUsedCarDealerTypeNamePermissionLevel();

}

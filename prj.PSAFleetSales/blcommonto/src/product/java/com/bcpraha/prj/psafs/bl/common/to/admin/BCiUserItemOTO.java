package com.bcpraha.prj.psafs.bl.common.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiUserItemOTO}
 * </p>
 * <p>
 * Description: User item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.6.2013 10:08:31
 * @version $Rev$
 */

@PlTO(idProperty = "userId")
@BlTO
public interface BCiUserItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 * 
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * @return active
	 */
	Boolean getActive();

	/**
	 * Gets login name of the user
	 * 
	 * @return login name of the user
	 */
	String getLoginName();

	/**
	 * Gets first name
	 * 
	 * @return user's first name
	 */
	String getFirstName();

	/**
	 * Gets last name
	 * 
	 * @return user's last name
	 */
	String getLastName();

	/**
	 * Gets email
	 * 
	 * @return user's email
	 */
	String getEmail();

	/**
	 * @return the peugeotUserRole
	 */
	BCnUserRole getPeugeotUserRole();

	/**
	 * @return the peugeotSalesAreas
	 */
	String getPeugeotSalesAreas();

	/**
	 * @return peugeotExternalUserIdent
	 */
	String getPeugeotExternalUserIdent();

	/**
	 * @return peugeotRrdiNumber
	 */
	String getPeugeotRrdiNumber();

	/**
	 * @return peugeotDealerNumber
	 */
	String getPeugeotDealerNumber();

	/**
	 * @return peugeotDealerName
	 */
	String getPeugeotDealerName();

	/**
	 * @return the citroenUserRole
	 */
	BCnUserRole getCitroenUserRole();

	/**
	 * @return the citroenSalesAreas
	 */
	String getCitroenSalesAreas();

	/**
	 * @return the citroenExternalUserIdent
	 */
	String getCitroenExternalUserIdent();

	/**
	 * @return citroenRrdiNumber
	 */
	String getCitroenRrdiNumber();

	/**
	 * @return citroenDealerNumber
	 */
	String getCitroenDealerNumber();

	/**
	 * @return citroenDealerName
	 */
	String getCitroenDealerName();

	/**
	 * @return the dsUserRole
	 */
	BCnUserRole getDsUserRole();

	/**
	 * @return the dsSalesAreas
	 */
	String getDsSalesAreas();

	/**
	 * @return the dsExternalUserIdent
	 */
	String getDsExternalUserIdent();

	/**
	 * @return dsRrdiNumber
	 */
	String getDsRrdiNumber();

	/**
	 * @return dsDealerNumber
	 */
	String getDsDealerNumber();

	/**
	 * @return dsDealerName
	 */
	String getDsDealerName();

}

package com.bcpraha.prj.psafs.bl.common.to.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiDealerPersonItemOTO}</p>
 * <p>Description: Dealer person item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 5.6.2013 12:50:10
 * @version $Rev$
 *
 */

@PlTO(idProperty = "dealerPersonId")
@BlTO
public interface BCiDealerPersonItemOTO extends BCiOutputDataObject {

	/**
	 * @return the dealerPersonId
	 */
	BCcDataId getDealerPersonId();

	/**
	 * @return the salutation
	 */
	String getSalutation();

	/**
	 * @return the firstName
	 */
	String getFirstName();

	/**
	 * @return the lastName
	 */
	String getLastName();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the phone
	 */
	String getPhone();
	
	/**
	 * @return the mobile
	 */
	String getMobile();

	/**
	 * @return the activity flag
	 */
	Boolean getIsActive();
	
	/**
	 * @return SSO user ident
	 */
	String getSsoUserIdent();
	
	/**
	 * @return job name
	 */
	String getJobName();
}

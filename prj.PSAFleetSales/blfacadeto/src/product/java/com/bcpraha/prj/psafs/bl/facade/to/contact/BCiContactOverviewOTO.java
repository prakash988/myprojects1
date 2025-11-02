package com.bcpraha.prj.psafs.bl.facade.to.contact;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;


/**
 * <p>Title: {@link BCiContactOverviewOTO}</p>
 * <p>Description: Contact overview OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
public interface BCiContactOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets total contacts overview item
	 * @return total contacts overview item
	 */
	@Valid
	BCiContactOverviewItemOTO getTotalContacts(); 
	
	/**
	 * Gets green contacts overview item
	 * @return green contacts overview item
	 */
	@Valid
	BCiContactOverviewItemOTO getGreenContacts(); 
	
	/**
	 * Gets yellow contacts overview item
	 * @return yellow contacts overview item
	 */
	@Valid
	BCiContactOverviewItemOTO getYellowContacts();
	
	/**
	 * Gets red contacts overview item
	 * @return red contacts overview item
	 */
	@Valid
	BCiContactOverviewItemOTO getRedContacts(); 
	
	
	/* Action permissions */
	
	/**
	 * Indicates whether contact overview can be switched to the context of another user
	 * @return permission level for the contact overview
	 */
	BCnPermissionLevel getContactOverviewForOtherUsersPermissionLevel();
	
}

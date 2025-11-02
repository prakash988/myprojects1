package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiMandantUserInfoOTO}
 * </p>
 * <p>
 * Description: The user info for the mandant OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Simon Kohout
 * @date 14. 1. 2014 15:19:55
 * @version $Rev$
 */
@PlTO
public interface BCiMandantUserInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets mandant
	 * 
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets user ident
	 * 
	 * @return user ident
	 */
	String getSsoUserIdent();

	/**
	 * Gets customer name and number
	 * 
	 * @return customer name and number
	 */
	String getCustomerNameAndNumber();

	/**
	 * Gets dealer name and number
	 * 
	 * @return dealer name and number
	 */
	String getDealerNameAndNumber();

}

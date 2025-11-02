package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;


/**
 * <p>Title: {@link BCiUserRoleTO}</p>
 * <p>Description: User role TO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.2.2013 17:38:40
 * @version $Rev: 526 $
 *
 */
public interface BCiUserRoleTO extends BCiSmartDataObject {
	
	/**
	 * Gets user role
	 * @return user role
	 */
	BCnUserRole getUserRole();
	
	/**
	 * Gets mandant
	 * @return mandant
	 */
	BCnMandant getMandant();
	

}

package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;


/**
 * <p>Title: {@link BCiUserSalesAreaOTO}</p>
 * <p>Description: User sales area OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.2.2013 17:38:40
 * @version $Rev: 553 $
 *
 */

@PlTO
public interface BCiUserSalesAreaOTO extends BCiOutputDataObject {
	
	/**
	 * Gets sales area
	 * @return sales area
	 */
	BCiKeyValueOTO<BCcDataId, String> getSalesArea();
	
	/**
	 * Gets mandant
	 * @return mandant
	 */
	BCnMandant getMandant();

}

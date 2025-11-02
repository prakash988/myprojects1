package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;


/**
 * <p>Title: {@link BCiUserSalesAreaITO}</p>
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
public interface BCiUserSalesAreaITO extends BCiInputDataObject {
	
	/**
	 * Gets identifier of the sales area
	 * @return identifier of the sales area
	 */
	BCcDataId getSalesAreaId();
	
	/**
	 * Gets mandant
	 * @return mandant
	 */
	BCnMandant getMandant();

}

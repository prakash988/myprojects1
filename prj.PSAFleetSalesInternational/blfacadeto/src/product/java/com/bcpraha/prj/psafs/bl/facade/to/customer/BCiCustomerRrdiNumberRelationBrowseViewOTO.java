package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerRrdiNumberRelationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer RRDI number browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 22.10.2020 23:38:28
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerRrdiNumberRelationBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerRrdiNumberRelationItemOTO>  {


	/* Action permissions */

	/**
	 * Indicates whether a new "RRDI number relation" can be created or not
	 * 
	 * @return permission level for the "RRDI number relation" creation
	 */
	BCnPermissionLevel getCustomerRrdiNumberRelationCreationPermissionLevel();

	/**
	 * Indicates whether a customer RRDI number relation list can be exported
	 * 
	 * @return permission level for the RRDI number relation list export
	 */
	BCnPermissionLevel getCustomerRrdiNumberRelationListExportPermissionLevel();

}

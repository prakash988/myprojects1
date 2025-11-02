package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;

/**
 * <p>
 * Title: {@link BCiCustomerDocumentDetailOTO}
 * </p>
 * <p>
 * Description: Customer document detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 2, 2014 3:27:20 PM
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerDocumentDetailOTO extends BCiDataDocumentDetailOTO {

	/**
	 * @return <code>true</code> if the document cannot be seen by dealer users, <code>false</code>
	 *         otherwise.
	 */
	Boolean getIsInternal();

	/**
	 * @return permission level for customer document internality modification
	 */
	BCnPermissionLevel getCustomerDocumentInternalityModificationPermissionLevel();
}

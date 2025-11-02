package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractEmployeeCertificateItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 3.12.2015 16:17:34
 */
@PlTO
public interface BCiCustomerContractEmployeeCertificateBrowseViewOTO
		extends BCiBaseDataListOTO<BCiCustomerContractEmployeeCertificateItemOTO> {


	/* Action securities */

	/**
	 * Indicates whether a new "employee certificate" can be created or not
	 *
	 * @return permission level for the "employee certificate" creation
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateCreationPermissionLevel();

	/**
	 * @return the permission level for the customer contract employee certificate list exporting
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateListExportPermissionLevel();

}

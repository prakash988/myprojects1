package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeItemOTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTypeBrowseViewOTO}
 * </p>
 * <p>
 * Description: Payment term lead time type browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 13:08
 */
@PlTO
public interface BCiPaymentTermLeadTimeTypeBrowseViewOTO extends BCiBaseDataListOTO<BCiPaymentTermLeadTimeTypeItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new payment term lead time type can be created or not
	 *
	 * @return permission level for the payment term lead time type creation
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeCreationPermissionLevel();

	/**
	 * Indicates whether a list of payment term lead time types can be exported
	 *
	 * @return permission level for the payment term lead time type list exporting
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeListExportPermissionLevel();
}

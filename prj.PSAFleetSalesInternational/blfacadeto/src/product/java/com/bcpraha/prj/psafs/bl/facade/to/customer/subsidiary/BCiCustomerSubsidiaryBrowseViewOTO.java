package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.02.2022 11:22
 */
@PlTO
public interface BCiCustomerSubsidiaryBrowseViewOTO extends BCiBaseDataListOTO<BCiCustomerSubsidiaryItemOTO> {

	/**
	 * @return the permission level for the customer subsidiary list exporting
	 */
	BCnPermissionLevel getCustomerSubsidiaryListExportPermissionLevel();

	/**
	 * @return the permission level for creation of new subsidiary
	 */
	BCnPermissionLevel getCustomerSubsidiaryCreationPermissionLevel();

	/**
	 * @return the permission level for generation customer subsidiary data import template
	 */
	BCnPermissionLevel getCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel();

	/**
	 * @return the permission level for importing customer subsidiary data
	 */
	BCnPermissionLevel getCustomerSubsidiaryDataImportingPermissionLevel();
}

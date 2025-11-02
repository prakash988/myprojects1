package com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerBranchITO}
 * </p>
 * <p>
 * Description: Changed customer branch ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:22
 */
@PlTO
public interface BCiChangedCustomerBranchITO extends BCiCustomerBranchITO, BCiVersionable {

	/**
	 * Gets identifier of the customer branch
	 *
	 * @return identifier of the customer branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCcDataId getCustomerBranchId();

}

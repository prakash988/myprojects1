package com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCustomerBranchITO}
 * </p>
 * <p>
 * Description: New customer branch ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:21
 */
@PlTO
public interface BCiNewCustomerBranchITO extends BCiCustomerBranchITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

}

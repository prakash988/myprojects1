package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerCategoryStructureITO}
 * </p>
 * <p>
 * Description: Changed customer category structure ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/24/2023 1:23 PM
 */
@PlTO
public interface BCiChangedCustomerCategoryStructureITO extends BCiCustomerCategoryStructureITO, BCiVersionable {

	/**
	 * Gets customer category structure id.
	 *
	 * @return customer category structure id
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	BCcDataId getCustomerCategoryStructureId();

}

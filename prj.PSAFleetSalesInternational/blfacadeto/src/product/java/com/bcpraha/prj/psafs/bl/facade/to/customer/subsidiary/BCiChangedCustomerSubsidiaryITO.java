package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerSubsidiaryITO}
 * </p>
 * <p>
 * Description: New customer subsidiary ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2022 17:05
 */
@PlTO
public interface BCiChangedCustomerSubsidiaryITO extends BCiCustomerSubsidiaryITO, BCiVersionable {

	/**
	 * @return customer (master) customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_NULLABLE)
	BCcDataId getCustomerRelationId();

}

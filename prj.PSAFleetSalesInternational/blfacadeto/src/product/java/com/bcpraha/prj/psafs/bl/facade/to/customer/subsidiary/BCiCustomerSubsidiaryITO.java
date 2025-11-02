package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryITO}
 * </p>
 * <p>
 * Description: Customer subsidiary
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2022 17:04
 */
public interface BCiCustomerSubsidiaryITO extends BCiInputDataObject {

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

}

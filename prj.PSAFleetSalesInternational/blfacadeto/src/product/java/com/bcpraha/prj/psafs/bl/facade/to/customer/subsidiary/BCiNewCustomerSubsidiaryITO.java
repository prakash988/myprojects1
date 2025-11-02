package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCustomerSubsidiaryITO}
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
public interface BCiNewCustomerSubsidiaryITO extends BCiCustomerSubsidiaryITO {

	/**
	 * @return customer (master) customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return subsidiary (slave customer) ID
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_RELATION_ENTITY.SLAVE_CUSTOMER_ID_NULLABLE)
	BCcDataId getSubsidiaryId();

	/**
	 * @return reuse customer payment term
	 */
	Boolean getReuseCustomerPaymentTerm();

}

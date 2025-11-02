package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerDvlaITO}
 * </p>
 * <p>
 * Description: Customer DVLA ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.11.2021 15:59
 */
@PlTO
public interface BCiCustomerDvlaITO extends BCiInputDataObject {

	/**
	 * @return customer DVLA id
	 */
	@Nullable(true)
	BCcDataId getCustomerDvlaId();

	/**
	 * @return DVLA code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_LENGTH)
	String getDvlaCode();
}

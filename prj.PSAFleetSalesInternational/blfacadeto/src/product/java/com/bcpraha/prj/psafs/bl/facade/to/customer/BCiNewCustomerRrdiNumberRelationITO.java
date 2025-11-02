package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCustomerRrdiNumberRelationITO}
 * </p>
 * <p>
 * Description: The NEW customer RRDI number relation ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.10.2020 11:19
 */
@PlTO
public interface BCiNewCustomerRrdiNumberRelationITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the identifier of the mandant
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return the rrdiNumber
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_LENGTH)
	String getRrdiNumber();
}

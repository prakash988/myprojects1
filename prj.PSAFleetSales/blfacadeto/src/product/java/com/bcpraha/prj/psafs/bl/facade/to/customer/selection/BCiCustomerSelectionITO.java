package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionITO}
 * </p>
 * <p>
 * Description: Customer selection ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 14.8.2014 13:55:41
 * @version $Rev$
 */
public interface BCiCustomerSelectionITO extends BCiInputDataObject {

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_LENGTH)
	String getCustomerSelectionName();

}

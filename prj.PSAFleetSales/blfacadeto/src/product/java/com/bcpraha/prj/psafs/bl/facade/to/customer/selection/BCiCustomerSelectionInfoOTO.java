package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionInfoOTO}
 * </p>
 * <p>
 * Description: The customer selection info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 14. 8. 2014 11:05:04
 * @version $Rev$
 */
public interface BCiCustomerSelectionInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the customer selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_NULLABLE)
	BCcDataId getCustomerSelectionId();

	/**
	 * @return the identifier of the customer selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_NAME_LENGTH)
	String getCustomerSelectionName();

}

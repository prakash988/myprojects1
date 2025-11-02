package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiChangedCustomerSelectionITO}</p>
 * <p>Description: The changed customer selection ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 14. 8. 2014 13:58:50
 * @version $Rev$
 *
 */
@PlTO
public interface BCiChangedCustomerSelectionITO extends BCiCustomerSelectionITO, BCiVersionable {

	/**
	 * @return the identifier of the customer selection
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_NULLABLE)
	BCcDataId getCustomerSelectionId();
	
}

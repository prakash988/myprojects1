package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiChangedDataDocumentITO;

/**
 * <p>
 * Title: {@link BCiChangedCustomerDocumentITO}
 * </p>
 * <p>
 * Description: Changed customer document ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 2, 2014 3:29:59 PM
 * @version $Rev$
 */
@PlTO
public interface BCiChangedCustomerDocumentITO extends BCiChangedDataDocumentITO {

	/**
	 * @return <code>true</code> if the document cannot be seen by dealer users, <code>false</code>
	 *         otherwise.
	 */
	@Nullable(value=BCcgTOConstraintMetadata.DCU_CUSTOMER_DOCUMENT_ENTITY.IS_INTERNAL_NULLABLE)
	Boolean getIsInternal();
}

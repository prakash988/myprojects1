package com.bcpraha.prj.psafs.bl.common.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDataDocumentItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerDocumentItemOTO}
 * </p>
 * <p>
 * Description: CUstomer document item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 2, 2014 3:18:46 PM
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiCustomerDocumentItemOTO extends BCiDataDocumentItemOTO, BCiOutputDataObject {

	/**
	 * @return <code>true</code> if the document cannot be seen by dealer users, <code>false</code>
	 *         otherwise.
	 */
	Boolean getIsInternal();
}

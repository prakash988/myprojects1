package com.bcpraha.prj.sdbp.bl.facade.to.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiStartTransactionResultOTO}
 * </p>
 * <p>
 * Description: The result for the start transaction operation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 7. 2016 12:52:10
 */
@PlTO(idProperty = "transactionId")
public interface BCiStartTransactionResultOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the started transaction
	 */
	BCcDataId getTransactionId();

	/**
	 * @return <code>true</code> if the reload of the data (grid, detail, ..) is necessary after starting the transaction; <code>false</code>
	 * 		otherwise
	 */
	boolean isReloadRequired();

}

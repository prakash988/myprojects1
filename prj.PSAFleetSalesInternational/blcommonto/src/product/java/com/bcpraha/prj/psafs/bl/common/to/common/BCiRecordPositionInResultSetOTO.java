package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiRecordPositionInResultSetOTO}
 * </p>
 * <p>
 * Description: This is common TO describing a position in a result set. The concrete numbers are
 * calculated according to a given configuration.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev:$
 * @date 18.2.2013 13:15:53
 */
@PlTO
public interface BCiRecordPositionInResultSetOTO extends BCiOutputDataObject {

	/** Record Id
	 *
	 *
	 * @return record id
	 */
	BCcDataId getRecordId();

	/**
	 * Gets number of page where the record was found. The first page is indicated as "1"
	 *
	 * @return number of page
	 */
	int getPage();

	/**
	 * Gs row index on the page where the record was found. The first row is indicated as "0"
	 *
	 * @return row index on the page
	 */
	int getRowIndex();

	/**
	 * @return <code>true</code> when record was found at all, otherwise <code>false</code> is
	 * 		returned
	 */
	boolean getIsRecordFound();

}

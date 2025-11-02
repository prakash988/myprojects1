package com.bcpraha.prj.psafs.pl.to.common;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiPageableDataListOTO}</p>
 * <p>Description: Extending interface about the paging information</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 24. 3. 2014 13:32:45
 * @version $Rev$
 *
 */
@PlTO
public interface BCiPageableDataListOTO extends BCiSmartDataObject {
	
	/**
	 * @return number of page where the record was found
	 */
	int getPage();

	/**
	 * @return get row index on the page where the record was found
	 */
	int getRowIndex();

}

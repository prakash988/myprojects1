package com.bcpraha.prj.sdbp.dal.eo.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiLibraryItemEO}
 * </p>
 * <p>
 * Description: Library item EO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 24.9.2013 23:16:10
 * @version $Rev: 100 $
 */
public interface BCiLibraryItemEO {

	/**
	 * @return the identifier of the item
	 */
	BCcDataId getItemId();

	/**
	 * @return the code of the item
	 */
	String getItemCode();

	/**
	 * @return the name of the item
	 */
	String getItemName();

}

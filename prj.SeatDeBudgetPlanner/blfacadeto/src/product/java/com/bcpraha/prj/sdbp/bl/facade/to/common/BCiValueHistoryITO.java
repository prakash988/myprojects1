package com.bcpraha.prj.sdbp.bl.facade.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiValueHistoryITO}
 * </p>
 * <p>
 * Description: The value history ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 3. 11. 2014 10:44:17
 * @version $Rev$
 */
@PlTO
public interface BCiValueHistoryITO<T> extends BCiInputDataObject {

	/**
	 * @return the value
	 */
	T getValue();
	
	/**
	 * @return the description of the value change
	 */
	String getDescription();

}

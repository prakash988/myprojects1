package com.bcpraha.prj.psafs.bl.common.to.extsys;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOpvRequestValidationResultOTO}
 * </p>
 * <p>
 * Description: The OPV request validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20. 1. 2016 14:27:46
 * @version $Rev$
 */
public interface BCiOpvRequestValidationResultOTO extends BCiOutputDataObject {

	/**
	 * Identifies whether the POST method must have been used
	 * 
	 * @return <code>true</code> if the POST request is required
	 */
	boolean isPostRequired();

	/**
	 * Gets the URL for redirection
	 * 
	 * @return the URL for redirection
	 */
	String getRedirectUrl();

}

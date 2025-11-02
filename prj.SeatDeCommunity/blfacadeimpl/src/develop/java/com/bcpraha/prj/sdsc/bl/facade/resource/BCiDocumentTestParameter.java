package com.bcpraha.prj.sdsc.bl.facade.resource;

import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiDocumentTestParameter}
 * </p>
 * <p>
 * Description: Document test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.6.2016 11:46:26
 * @version $Rev: 403 $
 */
public interface BCiDocumentTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets document data
	 * 
	 * @return document data
	 */
	byte[] getDocumentData();

	/**
	 * Gets name of the document
	 * 
	 * @return name of the document
	 */
	String getDocumentName();

}

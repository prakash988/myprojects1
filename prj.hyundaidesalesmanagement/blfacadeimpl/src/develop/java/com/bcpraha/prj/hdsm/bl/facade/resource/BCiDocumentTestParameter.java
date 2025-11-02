package com.bcpraha.prj.hdsm.bl.facade.resource;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;


/**
 * <p>Title: {@link BCiDocumentTestParameter}</p>
 * <p>Description: Document test parameter</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev: 403 $
 *
 */
public interface BCiDocumentTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets document data 
	 * @return document data
	 */
	byte[] getDocumentData();

	/**
	 * Gets name of the document
	 * @return name of the document
	 */
	String getDocumentName();
	
}

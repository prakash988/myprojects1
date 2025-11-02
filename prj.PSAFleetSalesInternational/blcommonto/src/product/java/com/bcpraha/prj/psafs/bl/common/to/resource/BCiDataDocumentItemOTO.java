package com.bcpraha.prj.psafs.bl.common.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiDataDocumentItemOTO}</p>
 * <p>Description: Data document item TO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 160 $
 * @date 2.5.2013 11:02:05
 */
@PlTO
@BlTO
public interface BCiDataDocumentItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the "data" document
	 */
	BCcDataId getDataDocumentId();

	/**
	 * @return the keyword
	 */
	String getKeyword();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return identifier of the document
	 */
	BCcDataId getDocumentId();

	/**
	 * @return name of the document
	 */
	String getDocumentName();

}

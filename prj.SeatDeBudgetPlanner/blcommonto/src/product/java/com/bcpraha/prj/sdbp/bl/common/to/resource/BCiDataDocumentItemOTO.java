package com.bcpraha.prj.sdbp.bl.common.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDataDocumentItemOTO}
 * </p>
 * <p>
 * Description: Data document item.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 28.2.2017 22:10:00
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiDataDocumentItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the "data" document
	 */
	BCcDataId getDataDocumentId();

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

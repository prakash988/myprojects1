package com.bcpraha.prj.psafs.bl.facade.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>Title: {@link BCiChangedDataDocumentITO}</p>
 * <p>Description: Changed data document ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 26. 11. 2013 21:19:27
 * @version $Rev$
 *
 */
@PlTO
public interface BCiChangedDataDocumentITO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the "data" document
	 */
	@Nullable(false)
	BCcDataId getDataDocumentId();
	
	/**
	 * @return the keyword
	 */
	@Nullable(false)
	String getKeyword();
	
	/**
	 * @return description
	 */
	@Nullable(true)
	String getDescription();
	
	/**
	 * @return identifier of the document 
	 */
	@Nullable(value = true)
	BCcDataId getDocumentId();
	
}

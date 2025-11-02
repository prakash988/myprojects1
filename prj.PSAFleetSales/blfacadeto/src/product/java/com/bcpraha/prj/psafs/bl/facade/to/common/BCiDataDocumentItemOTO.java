package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;


/**
 * <p>Title: {@link BCiDataDocumentItemOTO}</p>
 * <p>Description: Data document item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 11:08:08
 * @version $Rev$
 *
 */
@PlTO(idProperty = "dataDocumentId")
public interface BCiDataDocumentItemOTO extends BCiDataDocumentItemTO, BCiOutputDataObject {

	/* HPTASK simon.kohout 20.11.2017 8:32 ok?  */
	/**
	 * @return document descriptor
	 */
	//@Nullable(value = false)
	BCiKeyValueOTO<BCcDataId, String> getDocument();
	
}

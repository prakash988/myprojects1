package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiDataDocumentItemITO}</p>
 * <p>Description: Data document item ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 2.5.2013 11:08:08
 */
@PlTO
public interface BCiDataDocumentItemITO extends BCiDataDocumentItemTO, BCiInputDataObject {

	/**
	 * @return the identifier of the document
	 */
	@Nullable(value = true)
	BCcDataId getDocumentId();

}

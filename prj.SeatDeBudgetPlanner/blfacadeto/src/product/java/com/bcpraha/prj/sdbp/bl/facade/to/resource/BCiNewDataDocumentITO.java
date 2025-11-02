package com.bcpraha.prj.sdbp.bl.facade.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiNewDataDocumentITO}</p>
 * <p>Description: New data document ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 26. 11. 2013 21:19:27
 */
@PlTO
public interface BCiNewDataDocumentITO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the "data"
	 */
	@Nullable(false)
	BCcDataId getDataId();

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

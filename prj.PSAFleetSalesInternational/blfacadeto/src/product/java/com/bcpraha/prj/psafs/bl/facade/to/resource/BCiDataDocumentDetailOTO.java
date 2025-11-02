package com.bcpraha.prj.psafs.bl.facade.to.resource;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>Title: {@link BCiDataDocumentDetailOTO}</p>
 * <p>Description: Data document detail OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 26. 11. 2013 21:19:27
 * @version $Rev$
 *
 */

@PlTO
public interface BCiDataDocumentDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the "data" document
	 */
	@Nullable(true)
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
	 * @return document descriptor
	 */
	@Nullable(value = true)
	BCiKeyValueOTO<BCcDataId, String> getDocument();
	
	/* Action securities */

	/**
	 * Indicates whether "document for the data" can be modified or not
	 * 
	 * @return permission level for the "document for the data" modification
	 */
	BCnPermissionLevel getDataDocumentModificationPermissionLevel();

	/**
	 * Indicates whether "document for the data" can be deleted or not
	 * 
	 * @return permission level for the "document for the data" deletion
	 */
	BCnPermissionLevel getDataDocumentDeletionPermissionLevel();
	
}

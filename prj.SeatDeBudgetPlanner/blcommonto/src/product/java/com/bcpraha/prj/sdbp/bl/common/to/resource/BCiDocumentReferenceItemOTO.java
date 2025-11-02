package com.bcpraha.prj.sdbp.bl.common.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiDocumentReferenceItemOTO}
 * </p>
 * <p>
 * Description: document reference item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.11.2022 13:18
 */
@PlTO
@BlTO
public interface BCiDocumentReferenceItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the document
	 */
	BCcDataId getDocumentId();

	/**
	 * @return the identifier of the baseline budget
	 */
	BCcDataId getBaselineBudgetId();

	/**
	 * @return the identifier of the external system log
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return the identifier of the promote action document
	 */
	BCcDataId getPromoteActionDocumentId();

	/**
	 * @return the identifier of the promote action section document
	 */
	BCcDataId getPromoteActionSectionDocumentId();
}

package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiChangedDataDocumentITO;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionDocumentITO}
 * </p>
 * <p>
 * Description: changed promote action document ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/7/2020 11:28 AM
 */
@PlTO
public interface BCiChangedPromoteActionDocumentITO extends BCiChangedDataDocumentITO {

	/**
	 * @return promote action version id
	 */
	BCcDataId getPromoteActionVersionId();
}

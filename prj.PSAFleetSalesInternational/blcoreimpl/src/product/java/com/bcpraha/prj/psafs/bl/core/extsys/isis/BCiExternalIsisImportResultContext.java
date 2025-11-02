package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;

/**
 * <p>
 * Title: {@link BCiExternalIsisImportResultContext}
 * </p>
 * <p>
 * Description: external Isis import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:07 PM
 */
public interface BCiExternalIsisImportResultContext extends BCiExternalImportResultContext {

	/**
	 * @return data type
	 */
	BCnExternalIsisDataType getDataType();
}

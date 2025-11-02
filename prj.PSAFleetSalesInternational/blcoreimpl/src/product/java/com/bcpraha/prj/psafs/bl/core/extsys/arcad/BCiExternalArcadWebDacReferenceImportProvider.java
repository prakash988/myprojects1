package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiWebDacReference;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSimpleDataImportProvider;

/**
 * <p>
 * Title: {@link BCiExternalArcadWebDacReferenceImportProvider}
 * </p>
 * <p>
 * Description: BCiExternalArcadWebDacReferenceImportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.02.2023 11:15
 */
public interface BCiExternalArcadWebDacReferenceImportProvider extends
		BCiExternalSimpleDataImportProvider<BCiWebDacReference, BCiExternalImportResultContext, BCiExternalImportResult<BCiExternalImportResultContext>> {

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<BCiWebDacReference, ?> createCsvParser();
}

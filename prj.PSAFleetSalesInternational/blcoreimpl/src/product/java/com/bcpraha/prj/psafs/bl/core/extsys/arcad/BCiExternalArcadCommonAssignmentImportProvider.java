package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiCommonArcadAssigmentData;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSimpleDataImportProvider;

/**
 * <p>
 * Title: {@link BCiExternalArcadCommonAssignmentImportProvider}
 * </p>
 * <p>
 * Description: External arcad common assignment import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 13:57
 */
public interface BCiExternalArcadCommonAssignmentImportProvider<T extends BCiCommonArcadAssigmentData>
		extends BCiExternalSimpleDataImportProvider<T, BCiExternalArcadAssignmentImportResultContext, BCiExternalArcadAssignmentImportResult> {

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<T, ?> createCsvParser();

	/**
	 * @return data type
	 */
	BCnExternalArcadAssignmentDataType getDataType();

}

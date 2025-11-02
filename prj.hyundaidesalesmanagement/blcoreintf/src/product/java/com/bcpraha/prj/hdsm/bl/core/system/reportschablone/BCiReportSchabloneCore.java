package com.bcpraha.prj.hdsm.bl.core.system.reportschablone;

import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;

/**
 * <p>
 * Title: {@link BCiReportSchabloneCore}
 * </p>
 * <p>
 * Description: BCiReportSchabloneCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:37 PM
 */
public interface BCiReportSchabloneCore {
	/**
	 * @param aReportSchabloneProgramCode ProgramCode of the requested ReportSchablone
	 * @return ReportSchabloneEO having ProgramCode given by the parameter
	 */
	BCcReportSchabloneEO getReportSchabloneEO(BCnReportSchabloneProgramCode aReportSchabloneProgramCode);
}

package com.bcpraha.prj.hdsm.dal.system.reportschablone;

import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;

/**
 * <p>
 * Title: {@link BCiReportSchabloneDAO}
 * </p>
 * <p>
 * Description: Interface providing DAL methods for ReportSchablonen
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:12 PM
 */
public interface BCiReportSchabloneDAO {
	BCcReportSchabloneEO getReportSchabloneEO(BCnReportSchabloneProgramCode aReportSchabloneProgramCode);
}

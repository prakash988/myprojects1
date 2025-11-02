package com.bcpraha.prj.hdsm.bl.core.system.reportschablone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;
import com.bcpraha.prj.hdsm.dal.system.reportschablone.BCiReportSchabloneDAO;

/**
 * <p>
 * Title: {@link BCcReportSchabloneCore}
 * </p>
 * <p>
 * Description: Core implementation providing ReportSchablone (report templates)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 12:39 PM
 */
@Service
public class BCcReportSchabloneCore extends BCcAbstractCommonCore implements BCiReportSchabloneCore {
	@Autowired
	private BCiReportSchabloneDAO reportSchabloneDao;

	@Override
	public BCcReportSchabloneEO getReportSchabloneEO(BCnReportSchabloneProgramCode aReportSchabloneProgramCode) {
		return this.reportSchabloneDao.getReportSchabloneEO(aReportSchabloneProgramCode);
	}
}

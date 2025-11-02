package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.common.command.BCiConfirmTemporalDocumentCommand;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;

/**
 * <p>
 * Title: {@link BCiReportArchivCore}
 * </p>
 * <p>
 * Description: BCiReportArchivCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/2/2020 11:56 AM
 */
public interface BCiReportArchivCore {

	public BCcReportArchivEO createReportArchiv(
			Long aDocId,
			BCnReportTyp aReportTyp,
			Date aDatenstand,
			long aDauer,
			Integer aJahr,
			BCiConfirmTemporalDocumentCommand aTemporalDocHandlingCommand);

	public BCcReportArchivEO createReportArchiv(
			Long aDocId,
			BCnReportTyp aReportTyp,
			Date aDatenstand,
			long aDauer,
			String aParameter,
			String aParameterBeschreibung,
			BCiConfirmTemporalDocumentCommand aTemporalDocHandlingCommand);

}

package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import java.math.BigInteger;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.common.command.BCiConfirmTemporalDocumentCommand;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.reportarchiv.BCiReportArchivDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportArchivEO;
import com.bcpraha.prj.hdsm.dal.eo.reportarchiv.BCcReportTypEO;

/**
 * <p>
 * Title: {@link BCcReportArchivCore}
 * </p>
 * <p>
 * Description: BCcReportArchivCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 6/2/2020 11:54 AM
 */
@Service
public class BCcReportArchivCore implements BCiReportArchivCore {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSession session;


	/**
	 * Create report archiv
	 *
	 * @param aDocId document id
	 * @param aReportTyp report typ
	 * @param aDauer dauer
	 * @param aJahr jahr
	 * @param aTemporalDocHandlingCommand responsible for handling of temporal documents
	 * @return BCcReportArchivEO inserted
	 */
	@Override
	public BCcReportArchivEO createReportArchiv(
			Long aDocId,
			BCnReportTyp aReportTyp,
			Date aDatenstand,
			long aDauer,
			Integer aJahr,
			BCiConfirmTemporalDocumentCommand aTemporalDocHandlingCommand) {
		final String JAHR_PREFIX = "Jahr:";

		var parameter = String.valueOf(aJahr);
		var parameterBeschreibung = JAHR_PREFIX + aJahr;

		return createReportArchiv(aDocId, aReportTyp, aDatenstand, aDauer, parameter, parameterBeschreibung, aTemporalDocHandlingCommand);
	}

	@Override
	public BCcReportArchivEO createReportArchiv(
			Long aDocId,
			BCnReportTyp aReportTyp,
			Date aDatenstand,
			long aDauer,
			String aParameter,
			String aParameterBeschreibung,
			BCiConfirmTemporalDocumentCommand aTemporalDocHandlingCommand) {


   	BCnBenutzerRolle rolle = session.getSessionBenutzer().getCurrentBenutzerRole();

		BCiReportArchivDAO reportArchivDAO = daoManager.getReportArchivDAO();
		BCiBenutzerDAO benutzerDao = daoManager.getBenutzerDAO();

		BCcRolleEO rolleEO = benutzerDao.getBenutzerRolle(rolle);
		BCcReportTypEO reportArchivTypEO = reportArchivDAO.getReportTyp(aReportTyp);

		BCcReportArchivEO reportArchivEO = new BCcReportArchivEO();
		reportArchivEO.setDokument(aTemporalDocHandlingCommand.getConfirmedTemporalDocument(aDocId, true));
		reportArchivEO.setReportTyp(reportArchivTypEO);
		reportArchivEO.setBenutzerRolle(rolleEO);
		reportArchivEO.setBemerkung(null);
		reportArchivEO.setDauer(BigInteger.valueOf(aDauer));
		reportArchivEO.setDatenstandDatum(aDatenstand);
		reportArchivEO.setParameter(aParameter);
		reportArchivEO.setParameterBeschreibung(aParameterBeschreibung);
		return reportArchivDAO.insertReportArchiv(reportArchivEO);

	}
}

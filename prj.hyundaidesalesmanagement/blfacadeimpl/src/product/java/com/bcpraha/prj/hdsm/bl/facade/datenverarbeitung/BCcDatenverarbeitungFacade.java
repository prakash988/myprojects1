package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;

import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.common.facade.BCcAbstractCommonFacade;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungMeldungOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungMeldungOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungMeldungOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung.BCcDatenverarbeitungDAO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungMeldungEO;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungFacade}
 * </p>
 * <p>
 * Description: Abstract parent of all Datenverarbeitung facades.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04.2019 11:42:25
 */
public abstract class BCcDatenverarbeitungFacade extends BCcAbstractCommonFacade implements BCiDatenverarbeitungFacade {

	@Autowired BCcDatenverarbeitungDAO datenverarbeitungDAO;

	@Transactional
	@Override
	public Long createAndSaveDatenverarbeitung(final BCnDatenverarbeitungTyp aDatenverarbeitungTyp) {
		BCcDatenverarbeitungEO datenverarbeitungEO = new BCcDatenverarbeitungEO();
		datenverarbeitungEO.setAnzahlAlleWartende(0);
		datenverarbeitungEO.setAnzahlErfolgreichVerarbeitet(0);
		datenverarbeitungEO.setAnzahlIgnoriert(0);
		datenverarbeitungEO.setAnzahlFehlerhaft(0);
		datenverarbeitungEO.setDatenverarbeitungTyp(datenverarbeitungDAO.getDatenverarbeitungTypEO(aDatenverarbeitungTyp));
		datenverarbeitungEO.setDatumStart(Calendar.getInstance().getTime());
		datenverarbeitungEO.setDatumEnde(datenverarbeitungEO.getDatumStart());

		return datenverarbeitungDAO.insertDatenverarbeitung(datenverarbeitungEO);
	}

	/**
	 * A calling from NonTransactionalFacade works as a transactional. A calling from TransactionalService
	 * is not transactional. (It is a correct behavior that we need here.)
	 */
	@Transactional
	@Override
	public void updateDatenverarbeitung(final BCiDatenverarbeitungProgressInfoOTO aProgressInfo) {
		BCcDatenverarbeitungEO eo = datenverarbeitungDAO.getDatenverarbeitungEO(aProgressInfo.getIdDatenverarbeitung());
		eo.setAnzahlAlleWartende(aProgressInfo.getCountOfAllWaitingToProcess());
		eo.setAnzahlErfolgreichVerarbeitet(aProgressInfo.getCountOfAllManagedRecords());
		eo.setAnzahlIgnoriert(aProgressInfo.getCountOfIgnored());
		eo.setAnzahlFehlerhaft(aProgressInfo.getCountOfErrors());
		eo.setDatumEnde(Calendar.getInstance().getTime());
		datenverarbeitungDAO.updateDatenverarbeitung(eo);

		Iterator<BCiDatenverarbeitungMeldungOTO> iterator = aProgressInfo.getProcessTaskDataList().iterator();
		int countOfMeldungen = aProgressInfo.getProcessTaskDataList().size();

		int countOfSavedMeldungen = eo.getDatenverarbeitungMeldungList().size();

		// save DatenverarbeitungMeldungen records
		for (int i = 0; i < countOfMeldungen && iterator.hasNext(); i++) {
			BCiDatenverarbeitungMeldungOTO m = iterator.next();
			if (i >= countOfSavedMeldungen) {
				BCcDatenverarbeitungMeldungEO mEO = createDatenverarbeitungMeldungEOAccTO(eo, m);
				this.datenverarbeitungDAO.insertDatenverarbeitungMeldung(mEO);
			}
		}
	}

	@Transactional
	@Override
	public void addDatenverarbeitungMeldungAndActualizeCounters(
			final BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			final BCnDatenverarbeitungMeldungTyp aMeldungTyp,
			final String aMeldung) {

		BCigdDatenverarbeitungMeldungOTO m = new BCcgdDatenverarbeitungMeldungOTO();
		m.setTyp(aMeldungTyp);
		m.setMeldung(aMeldung);

		List<BCiDatenverarbeitungMeldungOTO> processTaskDataList = aProgressInfo.getProcessTaskDataList();
		processTaskDataList.add(m);

		if (aMeldungTyp == BCnDatenverarbeitungMeldungTyp.ERROR) {
			aProgressInfo.setCountOfErrors(aProgressInfo.getCountOfErrors() + 1);
		}
		else if (aMeldungTyp == BCnDatenverarbeitungMeldungTyp.IGNORED) {
			aProgressInfo.setCountOfIgnored(aProgressInfo.getCountOfIgnored() + 1);
		}
		else if (aMeldungTyp == BCnDatenverarbeitungMeldungTyp.WARNING) {
			// Currently no counter for warning messages
		}
		else {
			// do nothing for Infos, there is no counter for the Infos
			if (aMeldungTyp != BCnDatenverarbeitungMeldungTyp.INFO) {
				// It should never happen
				throw illegalStateException("An unknown BCnDatenverarbeitungMeldungTyp value '" + aMeldungTyp + "'", null);
			}
		}
	}

	@Transactional
	@Override
	public void finishDatenverarbeitung(final BCigdDatenverarbeitungProgressInfoOTO aProgressInfo) {

		// Create Meldung about finished Datenverarbeitung
		addDatenverarbeitungMeldungAndActualizeCounters(aProgressInfo, BCnDatenverarbeitungMeldungTyp.INFO,
				"Datenverarbeitung done");

		// Currently only ensure to update latest state of progress info object to DB
		updateDatenverarbeitung(aProgressInfo);
	}

	protected BCcDatenverarbeitungMeldungEO createDatenverarbeitungMeldungEOAccTO(
			final BCcDatenverarbeitungEO aDatenverarbeitungEO,
			final BCiDatenverarbeitungMeldungOTO aTO) {

		BCcDatenverarbeitungMeldungEO result = new BCcDatenverarbeitungMeldungEO();
		result.setTyp(aTO.getTyp());
		result.setMeldung(aTO.getMeldung());
		result.setDatenverarbeitung(aDatenverarbeitungEO);
		return result;
	}

	/**
	 * Message = Meldung used in Datenverarbeitung.
	 *
	 * @param aIdentifier some kind of identifier (Haendler Nummer,
	 * @param aMessage message format for string formater
	 * @param aMessageArgs message
	 * @return String meldung message
	 */
	protected static String buildMeldung(
			final String aIdentifier,
			final String aMessage,
			final Object... aMessageArgs) {

		String result;
		try {
			result = ((aIdentifier == null)
					? "" :
					String.format("<%s>:", aIdentifier))
					+ "<"
					+ String.format(aMessage, aMessageArgs)
					+ ">";
		}
		catch (Exception e) {
			result = String.format(aMessage, aMessageArgs);
		}
		return result;
	}

}

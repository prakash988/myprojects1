package com.bcpraha.prj.hdsm.bl.core.planer.cache;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCcPlanerModellSetCache}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 16.04.2020 11:17
 */
public class BCcPlanerModellSetCache implements BCiPlanerModellSetCache {

	private BCcModellSetEO modellSetEO;

	private List<BCiDatePeriod> modellSetTestPeriods;

	private BCiPlanerMinAnzahlOTO minAnzahlAccToStufen;

	private List<BCiPlanerItemOTO> planerItemList;

	private List<BCiPlanerEventForNotConsolidatedRichtlinieOTO> notConsolidatedRichtlinieEventWithDetailsList;

	private List<BCiPlanerEventOTO> consolidatedRichtlinieEventList;


//	private List<BCiPlanerSubTabDataOTO> planerSubTabData;

//	private int aktuelleMessungMinAnzahl;
//
//	private int aktuelleMessungAktuelleAnzahl;

	/**
	 * @return the modellSetEO
	 */
	@Override
	public BCcModellSetEO getModellSetEO() {
		return modellSetEO;
	}

	/**
	 * @param aModellSetEO the modellSetEO
	 */
	public void setModellSetEO(BCcModellSetEO aModellSetEO) {
		modellSetEO = aModellSetEO;
	}

	/**
	 * @return the modellSetTestPeriods
	 */
	@Override
	public List<BCiDatePeriod> getModellSetTestPeriods() {
		return modellSetTestPeriods;
	}

	/**
	 * @param aModellSetTestPeriods the modellSetTestPeriods
	 */
	public void setModellSetTestPeriods(List<BCiDatePeriod> aModellSetTestPeriods) {
		modellSetTestPeriods = aModellSetTestPeriods;
	}

	/**
	 * @return the minAnzahl
	 */
	@Override
	public BCiPlanerMinAnzahlOTO getMinAnzahlAccToStufen() {
		return minAnzahlAccToStufen;
	}

	/**
	 * @param aMinAnzahlAccToStufen the minAnzahl
	 */
	public void setMinAnzahlAccToStufen(BCiPlanerMinAnzahlOTO aMinAnzahlAccToStufen) {
		minAnzahlAccToStufen = aMinAnzahlAccToStufen;
	}

	/**
	 * @return the planerItemList
	 */
	@Override
	public List<BCiPlanerItemOTO> getPlanerItemList() {
		return planerItemList;
	}

	/**
	 * @param aPlanerItemList the planerItemList
	 */
	public void setPlanerItemList(List<BCiPlanerItemOTO> aPlanerItemList) {
		planerItemList = aPlanerItemList;
	}

	/**
	 * @return the not consolidated event list where events contains details
	 */
	@Override
	public List<BCiPlanerEventForNotConsolidatedRichtlinieOTO> getNotConsolidatedRichtlinieEventWithDetailsList() {
		return notConsolidatedRichtlinieEventWithDetailsList;
	}

	/**
	 * @param aNotConsolidatedRichtlinieEventWithDetailsList the not consolidated event list where events contains details
	 */
	public void setNotConsolidatedRichtlinieEventWithDetailsList(List<BCiPlanerEventForNotConsolidatedRichtlinieOTO> aNotConsolidatedRichtlinieEventWithDetailsList) {
		notConsolidatedRichtlinieEventWithDetailsList = aNotConsolidatedRichtlinieEventWithDetailsList;
	}

	/**
	 * @return the consolidated event list where events does not contain details how they were calculated
	 */
	@Override
	public List<BCiPlanerEventOTO> getConsolidatedRichtlinieEventList() {
		return consolidatedRichtlinieEventList;
	}

	/**
	 * @param aConsolidatedRichtlinieEventList the consolidated event list where events does not contain details how they were calculated
	 */
	public void setConsolidatedRichtlinieEventList(List<BCiPlanerEventOTO> aConsolidatedRichtlinieEventList) {
		consolidatedRichtlinieEventList = aConsolidatedRichtlinieEventList;
	}


	/* NPTASK ladislav.nagy 19.05.2020 21:46  Do I keep the "find" methods here or move them into AbstractCore and make a TO from this class? */

	@Override
	public BCiPlanerEventForNotConsolidatedRichtlinieOTO findNotConsolidatedRichtlinieEventWithDetailsForADate(Date aCalculationDate) {
		BCiPlanerEventForNotConsolidatedRichtlinieOTO result = null;
		for (BCiPlanerEventForNotConsolidatedRichtlinieOTO e : this.getNotConsolidatedRichtlinieEventWithDetailsList()) {
			if (aCalculationDate.compareTo(e.getDatumVon()) >= 0 && aCalculationDate.compareTo(e.getDatumBis()) <= 0) {
				result = e;
				break;
			}
		}
		if (result == null) {
			throw new IllegalStateException("No not consolidated RichtlinieEvent has been found for the requested ModellSet and Date."); // it should never happen
		}
		return result;
	}



//	/**
//	 * @return the planerSubTabData
//	 */
//	@Override
//	public List<BCiPlanerSubTabDataOTO> getPlanerSubTabData() {
//		return planerSubTabData;
//	}
//
//	/**
//	 * @param aPlanerSubTabData the planerSubTabData
//	 */
//	public void setPlanerSubTabData(List<BCiPlanerSubTabDataOTO> aPlanerSubTabData) {
//		planerSubTabData = aPlanerSubTabData;
//	}

//	/**
//	 * @return the aktuelleMessungMinAnzahl
//	 */
//	@Override
//	public int getAktuelleMessungMinAnzahl() {
//		return aktuelleMessungMinAnzahl;
//	}
//
//	/**
//	 * @param aAktuelleMessungMinAnzahl the aktuelleMessungMinAnzahl
//	 */
//	public void setAktuelleMessungMinAnzahl(int aAktuelleMessungMinAnzahl) {
//		aktuelleMessungMinAnzahl = aAktuelleMessungMinAnzahl;
//	}
//
//	/**
//	 * @return the aktuelleMessungAktuelleAnzahl
//	 */
//	@Override
//	public int getAktuelleMessungIstAnzahl() {
//		return aktuelleMessungAktuelleAnzahl;
//	}
//
//	/**
//	 * @param aAktuelleMessungAktuelleAnzahl the aktuelleMessungAktuelleAnzahl
//	 */
//	public void setAktuelleMessungAktuelleAnzahl(int aAktuelleMessungAktuelleAnzahl) {
//		aktuelleMessungAktuelleAnzahl = aAktuelleMessungAktuelleAnzahl;
//	}

}

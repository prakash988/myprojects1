package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.job;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiStichtagPeriodErgebnisData;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFilialenPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCcVfwFilialenPlanerStichtagPeriodeErgebnisService}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.03.2022 12:36
 */
public class BCcVfwFilialenPlanerStichtagPeriodeErgebnisService extends BCcPlanerStichtagPeriodeErgebnisService
		implements BCiVfwFilialenPlanerStichtagPeriodeErgebnisService {

	@Autowired
	private BCiVfwFillialenPlanerCore vfwPlanerCore;

	@Override
	@Transactional
	public void calculateStichtagPeriodErgebnis(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			Integer aJahr,
			Date aDatum,
			Long aModellSetGruppeId,
			Long aIdHaendler,
			BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO) {

		try {
			super.calculatePlanerStichtagPeriodErgebnisForData(aJahr, aIdHaendler, aPlanerStichtagPeriodeMessungEO, aDatum, aModellSetGruppeId, this);
		}
		catch (Exception e) {
			this.addDatenverarbeitungMeldungAndActualizeCounters(
					aProgressInfo,
					BCnDatenverarbeitungMeldungTyp.ERROR,
					buildMeldung(String.valueOf(aIdHaendler), "%s", "Could not calculate Stichtag Periode"));

			throw e;
		}

	}

	@Override
	@Transactional
	public void calculatePlanerStichtagPeriodErgebnisForData(
			int aJahr,
			Long aIdHaendler,
			BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung,
			Date aDatum,
			Long aIdModellSetGruppe,
			BCiPlanerStichtagPeriodeErgebnisService aErgebnisCore) {
		super.calculatePlanerStichtagPeriodErgebnisForData(
				aJahr,
				aIdHaendler,
				aPlanerStichtagPeriodeMessung,
				aDatum,
				aIdModellSetGruppe,
				aErgebnisCore);
	}

	@Override
	public BCiStichtagPeriodErgebnisData calculateStichtagPeriodErgebnisForHaendler(int aJahr, Date aDatum, Long aIdHaendler) {
		BCiPlanerCache planerInputData = vfwPlanerCore.getPlanerInputData(
				aJahr,
				aDatum,
				aIdHaendler);
		return calculateStichtagPeriodeErgebnis(planerInputData);
	}

	@Override
	@Transactional
	public void createStichtagMessungProtocolForAllHaendler(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Date aDatum, int aJahr) {
		List<BCcHaendlerEO> haendlerEO = haendlerDAO.getNeuwagenAktivAndJvzDefinedHaendlerEOList(aDatum, BCnJvzType.VFW, null);
		haendlerEO.forEach(aHaendlerEO -> createStichtagMessungProtocolForHaendler(aHaendlerEO, aPlanerStichtagPeriodeMessungEO, aDatum, aJahr, BCnModellSetGruppe.VFW_FILLIALEN));
	}
}

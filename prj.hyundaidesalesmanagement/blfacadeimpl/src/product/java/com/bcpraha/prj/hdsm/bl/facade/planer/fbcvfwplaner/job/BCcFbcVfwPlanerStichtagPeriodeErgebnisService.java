package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.job;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiStichtagPeriodErgebnisData;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerStichtagPeriodeErgebnisService}
 * </p>
 * <p>
 * Description: Class handling calculation of stichtag period ergebnis for VFW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 19.10.2021
 */
@Service
public class BCcFbcVfwPlanerStichtagPeriodeErgebnisService extends BCcPlanerStichtagPeriodeErgebnisService
		implements BCiFbcVfwPlanerStichtagPeriodeErgebnisService {

	@Autowired
	private BCiFbcVfwPlaner2021Core vfwPlanerCore;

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
		haendlerEO.forEach(aHaendlerEO -> createStichtagMessungProtocolForHaendler(aHaendlerEO, aPlanerStichtagPeriodeMessungEO, aDatum, aJahr, BCnModellSetGruppe.FBC_VFW));
	}
}

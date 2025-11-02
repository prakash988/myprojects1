package com.bcpraha.prj.hdsm.dal.dao.planer;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagDAO}
 * </p>
 * <p>
 * Description: Planer Stichtag DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/29/2019 8:50 AM
 */
@Repository
public class BCcPlanerStichtagDAO extends BCcCommonDAO implements BCiPlanerStichtagDAO {

	@Override
	public BCcPlanerStichtagPeriodeHaendlerStandEO insertHaendlerStandEO(BCcPlanerStichtagPeriodeHaendlerStandEO aPeriodeHaendlerStandEO) {
			return insertData(aPeriodeHaendlerStandEO, true);
	}

	@Override
	public BCcPlanerStichtagPeriodeErgebnisModellSetEO insertModellSetEO(BCcPlanerStichtagPeriodeErgebnisModellSetEO aPeriodeErgebnisModellSetEO) {

		return insertData(aPeriodeErgebnisModellSetEO, true);
	}

	@Override
	public List<BCcPlanerStichtagPeriodeErgebnisModellSetEO> getListOfPlanerStichtagPeriodeErgebnisModellSetEO(Long aIdPlanerStichtagPeriodeErgebnis) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeErgebnisModellSetEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET_EO.ID_PLANER_STICHTAG_PERIODE_ERGEBNIS, aIdPlanerStichtagPeriodeErgebnis));
		return findAll(criteria);
	}

	@Override
	public BCcPlanerStichtagPeriodeErgebnisBestellungEO insertBestellungEO(BCcPlanerStichtagPeriodeErgebnisBestellungEO aPeriodeErgebnisBestellungEO) {
		return insertData(aPeriodeErgebnisBestellungEO, true);
	}

	@Override
	public BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO insertErgebnisAusnahmegenehmigungEO(
			BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO aPeriodeErgebnisAusnahmegenehmigungEO) {
		return insertData(aPeriodeErgebnisAusnahmegenehmigungEO, true);
	}
}

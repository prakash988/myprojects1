package com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonCriteriaDAO;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungMeldungEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungTypEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVDatenstandEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcVExtImpImportLogSourceDataStateEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungDAO}
 * </p>
 * <p>
 * Description: DAL Implementation for Datenverarbeitung module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 00:38:27
 */
@Service
public class BCcDatenverarbeitungDAO extends BCcAbstractCommonCriteriaDAO implements BCiDatenverarbeitungDAO {

	@Override
	public BCcDatenverarbeitungEO getDatenverarbeitungEO(final Long aIdDatenverarbeitung) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDatenverarbeitungEO.class);
		criteria.add(Restrictions.idEq(aIdDatenverarbeitung));
		return this.findUniqueResult(criteria);
	}

	@Override
	public BCcDatenverarbeitungTypEO getDatenverarbeitungTypEO(BCnDatenverarbeitungTyp aDatenverarbeitungTypProgramCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDatenverarbeitungTypEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.DATENVERARBEITUNG_TYP_EO.PROGRAM_CODE, aDatenverarbeitungTypProgramCode));
		return this.findUniqueResult(criteria);
	}

	@Override
	@SuppressWarnings("ConstantConditions")
	public Long insertDatenverarbeitung(final BCcDatenverarbeitungEO aEO) {
		return (Long) this.getHibernateTemplate().save(aEO);
	}

	@Override
	@SuppressWarnings("ConstantConditions")
	public void updateDatenverarbeitung(final BCcDatenverarbeitungEO aEO) {
		this.getHibernateTemplate().update(aEO);
	}

	@Override
	@SuppressWarnings("ConstantConditions")
	public Long insertDatenverarbeitungMeldung(final BCcDatenverarbeitungMeldungEO aEO) {
		return (Long) this.getHibernateTemplate().save(aEO);
	}

	@Override
	public BCcDatenverarbeitungEO getLastDatenverarbeitungForImportDwhDatenPrgCode() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDatenverarbeitungEO.class, "d");
		criteria.createAlias(resolvePropertyName("d", BCcgEOMetadata.DATENVERARBEITUNG_EO.DATENVERARBEITUNG_TYP), "typ");
		criteria.addOrder(Order.desc(BCcgEOMetadata.DATENVERARBEITUNG_EO.ID));
		criteria.add(Restrictions.eq(resolvePropertyName("typ", BCcgEOMetadata.DATENVERARBEITUNG_TYP_EO.PROGRAM_CODE), BCnDatenverarbeitungTyp.IMPORT_DWH_DATEN));
		List<BCcDatenverarbeitungEO> datenverarbeitungList = findByCriteria(criteria, 0, 1);
		return !datenverarbeitungList.isEmpty() ? datenverarbeitungList.get(0) : null;
	}

	@Override
	public  BCcDatenverarbeitungEO getLastDatenverarbeitungForExportKAbFahrzeugePrgCode(){

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDatenverarbeitungEO.class, "d");
		criteria.createAlias(resolvePropertyName("d", BCcgEOMetadata.DATENVERARBEITUNG_EO.DATENVERARBEITUNG_TYP), "typ");
		criteria.addOrder(Order.desc(BCcgEOMetadata.DATENVERARBEITUNG_EO.ID));
		criteria.add(Restrictions.eq(resolvePropertyName("typ", BCcgEOMetadata.DATENVERARBEITUNG_TYP_EO.PROGRAM_CODE), BCnDatenverarbeitungTyp.EXPORT_KUNDANAUFTRAGSBANK_FAHRZEUG));
		List<BCcDatenverarbeitungEO> datenverarbeitungList = findByCriteria(criteria, 0, 1);
		return !datenverarbeitungList.isEmpty() ? datenverarbeitungList.get(0) : null;

	}

	@Override
	public BCcVExtImpImportLogSourceDataStateEO getVExtImpImportLogSourceDataState() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpImportLogSourceDataStateEO.class, "d");
		List<BCcVExtImpImportLogSourceDataStateEO> list = findByCriteria(criteria, 0, 1);
		return !list.isEmpty() ? list.get(0) : null;
	}

	@Override
	public BCcVDatenstandEO getCurrentDatenstandEO() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVDatenstandEO.class);

		// There should be always only one record in the result. But the code is here more robust to prevent unexpected data problems.
		List<BCcVDatenstandEO> result = findAll(criteria);
		if (result.isEmpty()) {
			return null;
		} else {
			return result.get(0);
		}
	}
}

package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungHistorieEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzVorschlagEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerJvzDAO}
 * </p>
 * <p>
 * Description: JVZ/MVZ for Haendler DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 18.05 00:41:16
 */
@Repository
public class BCcHaendlerJvzDAO extends BCcCommonDAO implements BCiHaendlerJvzDAO {

	@Override
	public BCcHaendlerJvzEinstufungEO getJvzEinstufung(Long aIdHaendler, Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzEinstufungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JAHR, aJahr));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerJvzEinstufungEO insertJvzEinstufung(BCcHaendlerJvzEinstufungEO aHaendlerJVZEinstufungEO) {
		return insertData(aHaendlerJVZEinstufungEO, true);
	}

	@Override
	public BCcHaendlerJvzEO getJvz(Long aIdHaendler, Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EO.JAHR, aJahr));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerJvzEinstufungHistorieEO insertJvzEinstufungHistory(BCcHaendlerJvzEinstufungHistorieEO aHaendlerJVZEinstufungEO) {
		return insertData(aHaendlerJVZEinstufungEO, true);
	}

	@Override
	public List<BCcHaendlerJvzEinstufungHistorieEO> getJvzEinstufungHistory(Long aIdHaendler, int aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzEinstufungHistorieEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_EO.JAHR, aJahr));
		return findAll(criteria);
	}

	@Override
	public Long getJvzEinstufungHistoryCount(Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzEinstufungHistorieEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_HISTORIE_EO.ID_HAENDLER, aIdHaendler));
		return this.getCount(criteria);
	}

	@Override
	public List<BCcHaendlerMvzEO> getHaendlerMvzList(Long aIdHaendler, Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerMvzEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_MVZ_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_MVZ_EO.JAHR, aJahr));
		return findAll(criteria);
	}

	@Override
	public BCcHaendlerJvzEO insertHaendlerJvz(BCcHaendlerJvzEO aHaendlerJvzEO) {
		return insertData(aHaendlerJvzEO, true);
	}

	@Override
	public void updateHaendlerJvz(BCcHaendlerJvzEO aHaendlerJvzEO) {
		updateData(aHaendlerJvzEO);
	}

	@Override
	public BCcHaendlerJvzEO getHaendlerJvzByIdHaendler(Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_EO.ID_HAENDLER, aIdHaendler));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerJvzVorschlagEO getHaendlerJvzVorschlagByIdHaendler(Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerJvzVorschlagEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_JVZ_VORSCHLAG_EO.ID_HAENDLER, aIdHaendler));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerMvzEO insertHaendlerMvz(BCcHaendlerMvzEO aHaendlerMvzEO) {
		return insertData(aHaendlerMvzEO, true);
	}

	@Override
	public void updateHaendlerMvz(BCcHaendlerMvzEO aHaendlerMvzEO) {
		updateData(aHaendlerMvzEO);
	}

	@Override
	public BCcHaendlerMvzEO getHaendlerMvz(Long aIdHaendler, Integer aJahr, Integer aMonat) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerMvzEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_MVZ_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_MVZ_EO.JAHR, aJahr));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_MVZ_EO.MONAT, aMonat));
		return findUniqueResult(criteria, false);
	}

	@Override
	public List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(Integer aJahr, String aHaendlerNummer) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerMvzEO.class);

		if (aJahr != null) {
			criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__JAHR, aJahr));
		}
		if (aHaendlerNummer != null) {
			criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__HAENDLER_NUMMER, aHaendlerNummer));
		}

		criteria.addOrder(Order.asc(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__HAENDLER_NUMMER));
		criteria.addOrder(Order.asc(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__JAHR));
		criteria.addOrder(Order.asc(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__MONAT));

		return findAll(criteria);
	}

	@Override
	public List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(){
		Query<BCcVExtImpHaendlerMvzEO> query = this.currentSession().createNamedQuery(BCsNamedQueries.NQ_GET_HAENDLER_MVZ_IMPORT, BCcVExtImpHaendlerMvzEO.class);
		return query.getResultList();
	}

	@Override
	public List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(String aNummer){
		return getHaendlerMvzKeyListToImport(null, aNummer);
	}

	@Override
	public List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport(int aJahr){
		return getHaendlerMvzKeyListToImport(aJahr, null);
	}

	@Override
	public List<Integer> getHaendlerMvzToImportJahre() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerMvzEO.class);
		criteria.setProjection( Projections.distinct(Projections.projectionList()
				.add(Projections.property(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__JAHR))));
		return findAll(criteria);
	}

	@Override
	public BCcVExtImpHaendlerMvzEO getHaendlerMvzToImport(String aHaendlerNummer, Integer aJahr, Integer aMonat) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerMvzEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__HAENDLER_NUMMER, aHaendlerNummer));
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__JAHR, aJahr));

		if (aMonat != null) {
			criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_MVZ_EO.EXT_IMP_HAENDLER_MVZ_P_K__MONAT, aMonat));
		}

		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcVExtImpHaendlerMvzEO getHaendlerMvzToImport(String aHaendlerNummer, Integer aJahr) {
		return getHaendlerMvzToImport(aHaendlerNummer, aJahr, null);
	}
}

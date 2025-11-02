package com.bcpraha.prj.hdsm.dal.dao.haendler;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.util.*;

import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCcgdHaendlerWithNameShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCsEOAliases;
import org.hibernate.criterion.*;
import org.hibernate.query.Query;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.hibernate.type.TextType;
import org.hibernate.type.Type;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4336 $
 * @date 10.2.2013 14:45:03
 */
@Repository
public class BCcHaendlerDAO extends BCcCommonDAO implements BCiHaendlerDAO {

	@Override
	public BCcHaendlerEO getHaendler(Long aHaendlerId) {
		return resolveData(BCcHaendlerEO.class, aHaendlerId);
	}

	@Override
	public List<BCcHaendlerEO> getHaendlerList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class);
		return findAll(criteria);
	}

	@Override
	public List<BCiHaendlerBrowseViewItemOTO> getHaendlerItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcHaendlerForGridCriteriaBuilder criteriaBuilder = createHaendlerForGridCriteriaBuilder();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdHaendlerBrowseViewItemOTO.class));
		List<BCiHaendlerBrowseViewItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getHaendlerItemCount(BCiDataFilterITO<?> aDataFilter) {

		BCcHaendlerForGridCriteriaBuilder criteriaBuilder = createHaendlerForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcHaendlerForGridCriteriaBuilder createHaendlerForGridCriteriaBuilder() {
		return new BCcHaendlerForGridCriteriaBuilder();
	}


	@Override
	public List<Long> getHaendlerListFromHaendlerStandWithPositiveWirdAusgewertet(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeHaendlerStandEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_EO.WIRD_AUSGEWERTET, true));
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_EO.PLANER_STICHTAG_PERIODE_MESSUNG,
				aPlanerStichtagPeriodeMessungEO));
		criteria.setProjection(Projections.distinct(Projections.projectionList()
				.add(Projections.property(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_EO.ID_HAENDLER_ALS_HAUPT_STATISTIK))));
		return findAll(criteria);
	}

	@Override
	public BCcHaendlerEO insertHaendler(BCcHaendlerEO aHaendlerEO) {
		return insertData(aHaendlerEO, true);
	}

	@Override
	public void updateHaendler(BCcHaendlerEO aHaendlerEO) {
		updateData(aHaendlerEO);
	}

	@Override
	public BCcHaendlerEO findHaendlerByNummer(String aNummer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_EO.NUMMER, aNummer));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerEO findHaendlerBySapNummer(String aSapNummer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_EO.SAP_NUMMER, aSapNummer));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcVExtImpHaendlerEO getHaendlerToImport(Integer aNummer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_EO.NUMMER, aNummer));
		return findUniqueResult(criteria, false);
	}

	@Override
	public List<BCcHaendlerArtEO> getHaendlerArtList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerArtEO.class);
		criteria.addOrder(Order.asc(BCcgEOMetadata.HAENDLER_ART_EO.BEZEICHNUNG));

		return findAll(criteria);
	}

	@Override
	public List<BCcVExtImpHaendlerEO> getHaendlerFromImplTable() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerEO.class);
		return findAll(criteria);
	}

	@Override
	public List<BCcHaendlerEO> findHaendlerListByCriteria(int aJahr, String aHaendlerLike) {
		return findHaendlerListByCriteria(aJahr, aHaendlerLike, null);
	}

	@Override
	public List<BCcHaendlerEO> findHaendlerListByCriteria(int aJahr, String aHaendlerLike, Long aIdHaendlerHauptStatistik) {

		DetachedCriteria detachedCriteria = createFindHaendlerDetachedCriteria(aHaendlerLike);

		if (aIdHaendlerHauptStatistik != null) {
			detachedCriteria.createAlias(resolvePropertyName("haendler", BCcgEOMetadata.HAENDLER_EO.HAENDLER_GRUPPES), "hg");
			detachedCriteria.add(Restrictions.eq(resolvePropertyName("hg", BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.JAHR), aJahr));
			detachedCriteria.add(Restrictions.eq(resolvePropertyName(
					"hg",
					BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER_ALS_HAUPT_STATISTIK), aIdHaendlerHauptStatistik));
		}

		return findAll(detachedCriteria);
	}

	@Override
	public List<BCcHaendlerEO> findHaendlerGruppeListByCriteria(int aJahr, String aHaendlerGruppeSearchingCondition) {
		DetachedCriteria detachedCriteria = createFindHaendlerDetachedCriteria(aHaendlerGruppeSearchingCondition);
		detachedCriteria.createAlias(resolvePropertyName("haendler", BCcgEOMetadata.HAENDLER_EO.HAENDLER_GRUPPES), "hg");
		detachedCriteria.add(Restrictions.eq(resolvePropertyName("hg", BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.JAHR), aJahr));
		detachedCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("hg", BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER_ALS_HAUPT_STATISTIK),
				resolvePropertyName("haendler", BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER)));
		return findAll(detachedCriteria);
	}

	@Override
	public List<String> getHaendlerNummerList(Integer aMaxResults) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class);
		criteria.setProjection(Projections.projectionList()
				.add(Projections.property(BCcgEOMetadata.HAENDLER_EO.NUMMER)));
		if (aMaxResults != null) {
			return findByCriteria(criteria, 0, aMaxResults);
		}
		return findAll(criteria);
	}

	@Override
	public List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGrpEntityList(Long aIdHaendlerHauptStatistik, Integer aJahr) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerInHaendlerGruppeEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER_ALS_HAUPT_STATISTIK, aIdHaendlerHauptStatistik));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.JAHR, aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER));

		return findAll(criteria);
	}

	@Override
	public List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGrpPoolingEntityList(Long aIdHaendlerHauptPooling, Integer aJahr) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerInHaendlerGruppeEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER_ALS_HAUPT_POOLING, aIdHaendlerHauptPooling));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.JAHR, aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER));

		return findAll(criteria);
	}

	@Override
	public BCcHaendlerInHaendlerGruppeEO getHaendlerInHaendlerGruppeEO(Long aIdHaendler, Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerInHaendlerGruppeEO.class);
		criteria.add(Restrictions.and(
				Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.ID_HAENDLER, aIdHaendler),
				Restrictions.eq(BCcgEOMetadata.HAENDLER_IN_HAENDLER_GRUPPE_EO.JAHR, aJahr)
				));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerInHaendlerGruppeEO insertHaendlerInHaendlerGruppeEO(BCcHaendlerInHaendlerGruppeEO aHaendlerInHaendlerGruppeEO) {
		return insertData(aHaendlerInHaendlerGruppeEO, true);
	}

	@Override
	public void updateHaendlerInHaendlerGruppeEO(BCcHaendlerInHaendlerGruppeEO aHaendlerInHaendlerGruppeEO) {
		updateData(aHaendlerInHaendlerGruppeEO);
	}

	@Override
	public List<Long> getNeuwagenBussinesCenterAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {
		return getMainHaendlerListThatHaveNeuwagenBussinesCenterAktivAndJvzDefined(aDatum, aJvzType, aIdHaendler);
	}

	@Override
	public List<Long> getNeuwagenAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {
		return getMainHaendlerListThatHaveNeuwagenAktivAndJvzDefined(aDatum, aJvzType, aIdHaendler);
	}

	@Override
	public List<Long> getVfwFilialenIdHaendlerList(Long aIdHaendler) {
		String idHaendlerCondition = aIdHaendler != null ? "idHaendler = :idH AND " : "";
		String hql = "SELECT DISTINCT idHaendlerAlsHauptStatistik "
				+ "FROM BCcVBdVfwFillialenPlanerEO "
				+ "WHERE " + idHaendlerCondition
				+ " istVfwMessung = :istVfwMessung "
				+ "ORDER BY idHaendlerAlsHauptStatistik";
		Query<Long> query = this.currentSession().createQuery(hql, Long.class);
		query.setParameter("istVfwMessung", true);
		if (aIdHaendler != null) {
			query.setParameter("idH", aIdHaendler);
		}

		return query.list();
	}

	@Override
	public List<Long> getVfwFilialenIdHaendlerFilialenList(Long aIdHaendler) {
		String idHaendlerCondition = aIdHaendler != null ? "idHaendlerAlsHauptStatistik = :idH AND idHaendler != :idH AND " : "";
		String hql = "SELECT DISTINCT idHaendler "
				+ "FROM BCcVBdVfwFillialenPlanerEO "
				+ "WHERE " + idHaendlerCondition
				+ " istVfwMessung = :istVfwMessung "
				+ "ORDER BY idHaendler";
		Query<Long> query = this.currentSession().createQuery(hql, Long.class);
		query.setParameter("istVfwMessung", true);
		if (aIdHaendler != null) {
			query.setParameter("idH", aIdHaendler);
		}

		return query.list();
	}


	@Override
	public List<BCiHaendlerWithNameShortInfoOTO> getHaendlerWithNameShortInfoListAccLike(
			String aHaendlerLike,
			boolean aUseGebitRestriction,
			boolean aUseRegionalRestriction,
			Long aIdHaendler) {

		DetachedCriteria criteria = this.resolveCommonCriteriaForIsActualUserAllowedToSeeDealerChecking(
				aUseGebitRestriction,
				aUseRegionalRestriction,
				aIdHaendler);

		if (StringUtils.hasText(aHaendlerLike)) {
			criteria.add(Restrictions.or(
							Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NUMMER, aHaendlerLike, MatchMode.START),
							Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NAME1 , aHaendlerLike, MatchMode.ANYWHERE),
							Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NAME2 , aHaendlerLike, MatchMode.ANYWHERE),
							Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NAME3 , aHaendlerLike, MatchMode.ANYWHERE)
					)
			);

		}


		criteria.addOrder(Order.asc(BCcgEOMetadata.HAENDLER_EO.NUMMER));
		criteria.setProjection(resolveProjectionList4HaendlerWithNameShortIntoOto());
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdHaendlerWithNameShortInfoOTO.class));

		List<BCcgdHaendlerWithNameShortInfoOTO> dealerList = this.findAll(criteria);
		List<BCiHaendlerWithNameShortInfoOTO> result = BCsObjectUtils.castObject(dealerList);

		return result;
	}


	public static ProjectionList resolveProjectionList4HaendlerWithNameShortIntoOto() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER),
				BCcgTOMetadata.ANFRAGE_HAENDLER_WITH_NAME_SHORT_INFO_OTO.ID_HAENDLER);
		projectionList.add(
				Projections.property(BCcgEOMetadata.HAENDLER_EO.NUMMER),
				BCcgTOMetadata.ANFRAGE_HAENDLER_WITH_NAME_SHORT_INFO_OTO.HNUMMER);


		projectionList.add(
				Projections.sqlProjection("({alias}." + BCcgDbMetadata.HAENDLER_ENTITY.NUMMER__NAME + " + ',' + ISNULL({alias}." + BCcgDbMetadata.HAENDLER_ENTITY.NAME_1__NAME +",''))"
						+ " AS " + BCcgTOMetadata.ANFRAGE_HAENDLER_WITH_NAME_SHORT_INFO_OTO.HAENDLER_NAME, new String[] {
						BCcgTOMetadata.ANFRAGE_HAENDLER_WITH_NAME_SHORT_INFO_OTO.HAENDLER_NAME
				}, new Type[] {
						TextType.INSTANCE
				}),
				BCcgTOMetadata.ANFRAGE_HAENDLER_WITH_NAME_SHORT_INFO_OTO.HAENDLER_NAME);

		return projectionList;
	}


	private DetachedCriteria resolveCommonCriteriaForIsActualUserAllowedToSeeDealerChecking(
			final boolean aUseGebietRestriction,
			final boolean aUseRegionRestriction,
			final Long aIdHaendeler) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class, BCsEOAliases.HAENDLER_ALIAS);

		if ((aUseGebietRestriction || aUseRegionRestriction)) {
			criteria.createAlias(BCcgEOMetadata.HAENDLER_EO.DISTRIKT, BCsEOAliases.GEBIET_ALIAS, JoinType.LEFT_OUTER_JOIN);
			if (aUseRegionRestriction) {
				criteria.createAlias(
						BCsEOAliases.GEBIET_ALIAS + "." + BCcgEOMetadata.DISTRIKT_EO.REGION,
						BCsEOAliases.REGION_ALIAS,
						JoinType.LEFT_OUTER_JOIN);
			}
		}

		if (aIdHaendeler != null) {
			criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER, aIdHaendeler));
		}

		return criteria;
	}
	@Override
	public List<BCcHaendlerEO> getNeuwagenAktivAndJvzDefinedHaendlerEOList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {

		List<Long> haendlerList = getMainHaendlerListThatHaveNeuwagenAktivAndJvzDefined(aDatum, aJvzType, aIdHaendler);
		if (haendlerList.isEmpty()) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class);
		criteria.addOrder(Order.asc(BCcgEOMetadata.HAENDLER_EO.NUMMER));
		criteria.add(
				Property.forName(BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER).in(haendlerList)
		);

		return findAll(criteria);
	}

	@Override
	public boolean isHaendlerNeuwagenVertragAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType) {
		List<Long> haendler = getMainHaendlerListThatHaveNeuwagenAktivAndJvzDefined(aDatum, aJvzType, aIdHaendler);
		return haendler != null && !haendler.isEmpty();
	}

	@Override
	public boolean isHaendlerNeuwagenBussinesCenterVertragAktivAndJvzDefined(Long aIdHaendler, Date aDatum, BCnJvzType aJvzType) {
		List<Long> haendler = getMainHaendlerListThatHaveNeuwagenBussinesCenterAktivAndJvzDefined(aDatum, aJvzType, aIdHaendler);
		return haendler != null && !haendler.isEmpty();
	}

	@Override
	public BCcPlanerStichtagPeriodeHaendlerStandEO getHaendlerStand(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeHaendlerStandEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_HAENDLER_STAND_EO.PLANER_STICHTAG_PERIODE_MESSUNG, aPlanerStichtagPeriodeMessungEO));
		return findUniqueResult(criteria, false);
	}

	@Override
	@Transactional
	public List<Integer> getHaendlerNummerListToImport(Integer aMaxResults) {
		Query<Object[]> query = this.currentSession().createNamedQuery(BCsNamedQueries.NQ_GET_HAENDLER_NUMMER_LIST_TO_IMPORT, Object[].class);
		if (aMaxResults != null) {
			query.setMaxResults(aMaxResults);
		}
		List<Integer> result = new ArrayList<>();
		List<Object[]> resultList = query.getResultList();
		for(Object[] row: resultList) {
			result.add((Integer) row[0]);
		}
		return result;
	}

	@Override
	public BCcHaendlerArtEO getHaendlerArt(String aBezeichnung, Integer aCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerArtEO.class);

		criteria.add(
				Restrictions.and(Restrictions.eq(BCcgEOMetadata.HAENDLER_ART_EO.CODE, aCode),
						Restrictions.and(Restrictions.eq(BCcgEOMetadata.HAENDLER_ART_EO.BEZEICHNUNG, aBezeichnung)
				))
		);
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcHaendlerArtEO insertHaendlerArt(BCcHaendlerArtEO aHaendlerArtEO) {
		return insertData(aHaendlerArtEO, true);
	}

	@Override
	public void updateHaendlerArt(BCcHaendlerArtEO aHaendlerArtEO) {
		updateData(aHaendlerArtEO);
	}

	@Override
	public BCcDistriktEO getDistrikt(String aCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDistriktEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.DISTRIKT_EO.CODE_NAME, aCode));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcRegionEO findRegion(Long aIdRegion) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.REGION_EO.ID_REGION, aIdRegion));
		return findUniqueResult(criteria, false);
	}

	/////////////////////////////////////////////////////////////////////////////
	// Internal routines
	/////////////////////////////////////////////////////////////////////////////

	/**
	 * Creates criteria condition to get only Haendler who has to be evaluated (VERTRAG_ART_ID = 1 is aktiv AND jvz is defined AND is HAUPT Haendler.
	 *
	 * @param aDatum date for which we test if Haendler is ready to be used in some Messung (LW, VFW, VB Monitor, Report, ...)
	 * @param aJvzType JVZ type
	 * @return DetachedCriteria
	 */
	private List<Long> getMainHaendlerListThatHaveNeuwagenAktivAndJvzDefined(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {

		String jvzEinstufungTyp = BCnJvzType.LW == aJvzType ? BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_LW
				: (BCnJvzType.VFW == aJvzType ?
						BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_VFW
						: BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_VB
				);

		String idHaendlerCondition = aIdHaendler != null ? "hihg.idHaendler = :idH AND " : "";
		String hql = "SELECT DISTINCT hihg.idHaendlerAlsHauptStatistik "
				+ "FROM BCcHaendlerInHaendlerGruppeEO hihg "
				+ "INNER JOIN BCcHaendlerVertragEO hv ON (hihg.idHaendlerAlsHauptStatistik = hv.idHaendler AND hv.vertragArtId = 1)"
				+ "LEFT JOIN BCcHaendlerJvzEinstufungEO jvze ON (hihg.idHaendlerAlsHauptStatistik = jvze.idHaendler AND jvze.jahr = :jahr)"
				+ "LEFT JOIN BCcHaendlerJvzEO jvz ON (hihg.idHaendlerAlsHauptStatistik = jvz.idHaendler AND jvz.jahr = :jahr)"
				+ "WHERE " + idHaendlerCondition
				+ " hihg.jahr = :jahr "
				+ "AND (jvze." + jvzEinstufungTyp + " IS NOT NULL OR jvz.jvz IS NOT NULL) "
				+ "AND ( hv.datumEnde IS NULL OR hv.datumEnde >= :datum) AND hv.datumBeginn <= :datum "
				+ "ORDER BY hihg.idHaendlerAlsHauptStatistik";
		Query<Long> query = this.currentSession().createQuery(hql, Long.class);
		query.setParameter("jahr", BCsCommonUtils.getYearFromDate(aDatum));
		query.setParameter("datum", aDatum);
		if (aIdHaendler != null) {
			query.setParameter("idH", aIdHaendler);
		}

		return query.list();
	}

	/**
	 * Creates criteria condition to get only Haendler who has to be evaluated (VERTRAG_ART_ID = 1 and  VERTRAG_ART_ID = 5 is aktiv AND jvz is defined AND is HAUPT Haendler.
	 *
	 * @param aDatum date for which we test if Haendler is ready to be used in some Messung (LW, VFW, VB Monitor, Report, ...)
	 * @param aJvzType JVZ type
	 * @return DetachedCriteria
	 */
	private List<Long> getMainHaendlerListThatHaveNeuwagenBussinesCenterAktivAndJvzDefined(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {
		String jvzEinstufungTyp = BCnJvzType.LW == aJvzType ? BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_LW
				: (BCnJvzType.VFW == aJvzType ?
						BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_VFW
						: BCcgEOMetadata.HAENDLER_JVZ_EINSTUFUNG_EO.JVZ_EINSTUFUNG_VB
				);

		String idHaendlerCondition = aIdHaendler != null ? "hihg.idHaendler = :idH AND " : "";
		String hql = "SELECT DISTINCT hihg.idHaendlerAlsHauptStatistik "
				+ "FROM BCcHaendlerInHaendlerGruppeEO hihg "
				+ "INNER JOIN BCcHaendlerVertragEO hv ON (hihg.idHaendlerAlsHauptStatistik = hv.idHaendler AND hv.vertragArtId = 1)"
				+ "INNER JOIN BCcHaendlerVertragEO hv2 ON (hihg.idHaendlerAlsHauptStatistik = hv2.idHaendler AND hv2.vertragArtId = 5)"
				+ "LEFT JOIN BCcHaendlerJvzEinstufungEO jvze ON (hihg.idHaendlerAlsHauptStatistik = jvze.idHaendler AND jvze.jahr = :jahr)"
				+ "LEFT JOIN BCcHaendlerJvzEO jvz ON (hihg.idHaendlerAlsHauptStatistik = jvz.idHaendler AND jvz.jahr = :jahr)"
				+ "WHERE " + idHaendlerCondition
				+ " hihg.jahr = :jahr "
				+ "AND (jvze." + jvzEinstufungTyp + " IS NOT NULL OR jvz.jvz IS NOT NULL) "
				+ "AND ( hv.datumEnde IS NULL OR hv.datumEnde >= :datum) AND hv.datumBeginn <= :datum "
				+ "AND ( hv2.datumEnde IS NULL OR hv2.datumEnde >= :datum) AND hv2.datumBeginn <= :datum "
				+ "ORDER BY hihg.idHaendlerAlsHauptStatistik";
		Query<Long> query = this.currentSession().createQuery(hql, Long.class);
		query.setParameter("jahr", BCsCommonUtils.getYearFromDate(aDatum));
		query.setParameter("datum", aDatum);
		if (aIdHaendler != null) {
			query.setParameter("idH", aIdHaendler);
		}

		return query.list();
	}

	/**
	 * Create find haendler detached criteria
	 *
	 * @param aHaendlerLike haendler like string
	 * @return DetachedCriteria
	 */
	private DetachedCriteria createFindHaendlerDetachedCriteria(String aHaendlerLike) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerEO.class, "haendler");
		if (StringUtils.hasText(aHaendlerLike)) {
			criteria.add(Restrictions.or(
					Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NUMMER, aHaendlerLike, MatchMode.START),
					Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.NAME1, aHaendlerLike, MatchMode.ANYWHERE),
					Restrictions.ilike(BCcgEOMetadata.HAENDLER_EO.ORT, aHaendlerLike, MatchMode.ANYWHERE))
			);
		}
		return criteria;
	}

}

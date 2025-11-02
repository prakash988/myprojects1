package com.bcpraha.prj.hdsm.dal.dao.planer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;
import static com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries.NQ_GET_MODELL_MATRIX_TO_IMPORT;
import static com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.MODELL_SET_GRUPPE_ENTITY;
import static com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_AUSNAHMEGENEHMIGUNG_ENTITY;
import static com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ENTITY;
import static com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY;
import static com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellMatrixEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeJvzStufeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppePlanerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetMinAnzahlEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcVExtImpModellMatrixEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcCommonPlanerDAO}
 * </p>
 * <p>
 * Description: Planer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 2/28/2019 2:26 PM
 */
@Repository
public class BCcCommonPlanerDAO extends BCcCommonDAO implements BCiCommonPlanerDAO {

	@Override
	public BCcModellSetEO getModellSetEO(Long aIdModellSet) {
		return resolveData(BCcModellSetEO.class, aIdModellSet);
	}

	@Override
	public List<BCcModellSetEO> getModellSetEOList(List<Long> aModellSetIdList) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetEO.class);
		criteria.add(Restrictions.in(BCcgEOMetadata.MODELL_SET_EO.ID, aModellSetIdList));
		return findAll(criteria);
	}

	@Override
	public BCcModellSetGruppeEO getModellSetGruppeEO(BCnModellSetGruppe aModellSetGruppe, int aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetGruppeEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE, aModellSetGruppe.getItemCode()));
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR, aJahr));

		return findUniqueByCriteria(BCcModellSetGruppeEO.class, true, criteria);
	}

	@Override
	public List<Integer> getSupportedJahreForModellSetGruppeTyp(BCnModellSetGruppe aModellSetGruppe) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetGruppeEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE, aModellSetGruppe.getItemCode()));
		criteria.setProjection(Projections.property(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR));
		criteria.addOrder(Order.desc(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR));
		return findAll(criteria);
	}

	/* LPTASK ladislav.nagy 19.04.2020 21:36  Verify how the query is written */
	@Override
	public List<BCcModellSetMinAnzahlEO> getModellSetMinAnzahlEOList(int aJahr, String aNutzungType, int aJvz) {
		DetachedCriteria criteriaModellSetGruppe = DetachedCriteria.forClass(BCcModellSetGruppeEO.class);
		criteriaModellSetGruppe.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE, aNutzungType));
		criteriaModellSetGruppe.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR, aJahr));
		criteriaModellSetGruppe.setProjection(Projections.property(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.ID));

		DetachedCriteria criteriaModelSet = DetachedCriteria.forClass(BCcModellSetEO.class);
		criteriaModelSet.add(Property.forName(BCcgEOMetadata.MODELL_SET_EO.ID_MODELL_SET_GRUPPE).eq(criteriaModellSetGruppe));
		criteriaModelSet.setProjection(Projections.property(BCcgEOMetadata.MODELL_SET_EO.ID));

		DetachedCriteria criteriaModellSetGruppeJvzStufe = DetachedCriteria.forClass(BCcModellSetGruppeJvzStufeEO.class);
		criteriaModellSetGruppeJvzStufe.add(Restrictions.or(
				Restrictions.and(
						Restrictions.isNull(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_VON),
						Restrictions.ge(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_BIS, aJvz)
				),
				Restrictions.and(
						Restrictions.isNotNull(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_VON),
						Restrictions.le(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_VON, aJvz),
						Restrictions.ge(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_BIS, aJvz)
				),
				Restrictions.and(
						Restrictions.le(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_VON, aJvz),
						Restrictions.isNull(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.JVZ_BIS)
				)
		));

		criteriaModellSetGruppeJvzStufe.add(Property.forName(
				BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.ID_MODELL_SET_GRUPPE).eq(
				criteriaModellSetGruppe));
		criteriaModellSetGruppeJvzStufe.setProjection(Projections.property(BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.ID));

		final String MODEL_SET_MIN_ANZAHL = "modellSetMinAnzahl";
		DetachedCriteria criteriaModelSetMinAnzahl = DetachedCriteria.forClass(BCcModellSetMinAnzahlEO.class, MODEL_SET_MIN_ANZAHL);
		criteriaModelSetMinAnzahl.createAlias(
				resolvePropertyName(MODEL_SET_MIN_ANZAHL, BCcgEOMetadata.MODELL_SET_MIN_ANZAHL_EO.MODELL_SET),
				"modellSetInMinAnzahl");
		criteriaModelSetMinAnzahl.add(
				Property.forName(resolvePropertyName("modellSetInMinAnzahl", BCcgEOMetadata.MODELL_SET_EO.ID)).in(criteriaModelSet)
		);

		criteriaModelSetMinAnzahl.createAlias(resolvePropertyName(
				MODEL_SET_MIN_ANZAHL,
				BCcgEOMetadata.MODELL_SET_MIN_ANZAHL_EO.MODELL_SET_GRUPPE_JVZ_STUFE), "modellSetGruppeJvzStufe");
		criteriaModelSetMinAnzahl.add(
				Property.forName(resolvePropertyName("modellSetGruppeJvzStufe", BCcgEOMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_EO.ID)).in(
						criteriaModellSetGruppeJvzStufe)
		);

		List<BCcModellSetMinAnzahlEO> result = findAll(criteriaModelSetMinAnzahl);

		return result;
	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Modell Matrix
	/////////////////////////////////////////////////////////////////////////////////////////////////

	@Override
	public BCcModellMatrixEO getModellMatrixEO(String aFscCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellMatrixEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_MATRIX_EO.FSC_CODE, aFscCode));
		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcModellMatrixEO insertModellMatrix(BCcModellMatrixEO aModellMatrixEO) {
		return insertData(aModellMatrixEO, true);
	}

	@Override
	public void updateModellMatrix(BCcModellMatrixEO aModellMatrixEO) {
		updateData(aModellMatrixEO);
	}

	@Override
	public List<BCcVExtImpModellMatrixEO> getModellMatrixToImp() {
		return this.currentSession().createNamedQuery(NQ_GET_MODELL_MATRIX_TO_IMPORT, BCcVExtImpModellMatrixEO.class).getResultList();
	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Planer Ausnahmegenehmigung
	/////////////////////////////////////////////////////////////////////////////////////////////////

	@Override
	public BCcPlanerAusnahmegenehmigungEO getAusnahmegenehmigungEO(Long aIdAusnahmegenehmigung) {
		return resolveData(BCcPlanerAusnahmegenehmigungEO.class, aIdAusnahmegenehmigung);
	}

	@Override
	public List<BCcPlanerAusnahmegenehmigungEO> getAusnahmegenehmigungEOList(Long aIdHaendler, Long aIdModellSet) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerAusnahmegenehmigungEO.class, "aus");

		criteria.createAlias(resolvePropertyName("aus", BCcgEOMetadata.PLANER_AUSNAHMEGENEHMIGUNG_EO.HAENDLER), "haendler");
		criteria.add(Restrictions.eq(
				resolvePropertyName("haendler", BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER),
				aIdHaendler));

		criteria.createAlias(resolvePropertyName("aus", BCcgEOMetadata.PLANER_AUSNAHMEGENEHMIGUNG_EO.MODELL_SET), "modellSet");
		criteria.add(Restrictions.eq(
				resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.ID),
				aIdModellSet));

		return findAll(criteria);
	}

	@Override
	public List<BCcPlanerAusnahmegenehmigungEO> getAusnahmegenehmigungEOList(
			Long aIdHaendler, Integer aJahr, BCnModellSetGruppe aModellSetGruppe, BCnAusnahmegenehmigungType aAusnahmegenehmigungType) {

		final String AUSNAHMEGENEHMIGUNG = "ausnahme";
		final String MODELL_SET_GRUPPE = "modellSetGruppe";
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerAusnahmegenehmigungEO.class, AUSNAHMEGENEHMIGUNG);
		criteria.createAlias(resolvePropertyName(AUSNAHMEGENEHMIGUNG, BCcgEOMetadata.PLANER_AUSNAHMEGENEHMIGUNG_EO.HAENDLER), "haendler");
		criteria.add(Restrictions.eq(resolvePropertyName("haendler", BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER), aIdHaendler));

		if (BCnAusnahmegenehmigungType.STICHTAGMESSUNG == aAusnahmegenehmigungType) {
			criteria.createAlias(resolvePropertyName(AUSNAHMEGENEHMIGUNG, BCcgEOMetadata.PLANER_AUSNAHMEGENEHMIGUNG_EO.PLANER_STICHTAG_PERIODE), "stichtagPeriode");
			criteria.createAlias(resolvePropertyName("stichtagPeriode", BCcgEOMetadata.PLANER_STICHTAG_PERIODE_EO.MODELL_SET_GRUPPE), MODELL_SET_GRUPPE);
		} else if (BCnAusnahmegenehmigungType.MODELLSET == aAusnahmegenehmigungType) {
			criteria.createAlias(resolvePropertyName(AUSNAHMEGENEHMIGUNG, BCcgEOMetadata.PLANER_AUSNAHMEGENEHMIGUNG_EO.MODELL_SET), "modellSet");
			criteria.createAlias(resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE), MODELL_SET_GRUPPE);
		}
		criteria.add(Restrictions.eq(resolvePropertyName(MODELL_SET_GRUPPE, BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR), aJahr));
		criteria.add(Restrictions.eq(resolvePropertyName(MODELL_SET_GRUPPE, BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE), aModellSetGruppe.getItemCode()));

		return findAll(criteria);
	}

	@Override
	public BCcPlanerAusnahmegenehmigungEO insertAusnahmegenehmigung(BCcPlanerAusnahmegenehmigungEO aAusnahmegenehmigungEO) {
		return insertData(aAusnahmegenehmigungEO, true);
	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Plane Stichtag Periode Ergebnis
	/////////////////////////////////////////////////////////////////////////////////////////////////

	@Override
	public void setLetztePlanerStichtagPeriodMessung(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung, boolean aIstLetzteMessung) {
		if (aPlanerStichtagPeriodeMessung != null) {
			aPlanerStichtagPeriodeMessung.setIstLetzteMessung(aIstLetzteMessung);
			updateData(aPlanerStichtagPeriodeMessung);
		}
	}

	@Override
	public BCcPlanerStichtagPeriodeMessungEO findPlanerStichtagPeriodeMessung(BCcPlanerStichtagPeriodeEO aPlanerStichtagPeriodeEO, boolean aIstLetzteMessung) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeMessungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.PLANER_STICHTAG_PERIODE, aPlanerStichtagPeriodeEO));
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.IST_LETZTE_MESSUNG, true));

		return findUniqueByCriteria(BCcPlanerStichtagPeriodeMessungEO.class, false, criteria);
	}

	@Override
	public BCcPlanerStichtagPeriodeMessungEO findPlanerStichtagPeriodeMessungByDatumAndModellSetGruppe(Date aDatum, BCcModellSetGruppeEO aModellSetGruppe) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeMessungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.MESSUNG_DATUM, aDatum));
		criteria.add(Restrictions.isNull(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.IST_LETZTE_MESSUNG)); // IST_LETZTE_MESSUNG have to be NULL

		DetachedCriteria criteriaModellSetGruppe = criteria.createCriteria(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.PLANER_STICHTAG_PERIODE);
		criteriaModellSetGruppe.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_EO.MODELL_SET_GRUPPE, aModellSetGruppe));

		return findUniqueByCriteria(BCcPlanerStichtagPeriodeMessungEO.class, false, criteria);
	}

	@Override
	public BCcPlanerStichtagPeriodeEO getPlanerStichtagPeriodeEO(Long aIdPlanerStichtagPeriode) {
		return resolveData(BCcPlanerStichtagPeriodeEO.class, aIdPlanerStichtagPeriode);
	}

	@Override
	public BCcPlanerStichtagPeriodeMessungEO getPlanerStichtagPeriodeMessungEO(Long aIdPlanerStichtagPeriodeMessung) {
		return resolveData(BCcPlanerStichtagPeriodeMessungEO.class, aIdPlanerStichtagPeriodeMessung);
	}

	@Override
	public BCcPlanerStichtagPeriodeErgebnisEO insertPlanerStichtagPeriodeErgebnis(BCcPlanerStichtagPeriodeErgebnisEO aPlanerStichtagPeriodeErgebnisEO) {
		return insertData(aPlanerStichtagPeriodeErgebnisEO, true);
	}

	@Override
	@Transactional
	public boolean existStichtagPeriodeErgebnisForHaendler(Long aIdHaendler, BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeErgebnisEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_EO.PLANER_STICHTAG_PERIODE_MESSUNG, aPlanerStichtagPeriodeMessungEO));
		criteria.setProjection(Projections.rowCount());
		Long rowCount = findUniqueResult(criteria);
		return rowCount >= 1L;
	}

	@Override
	public List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
			Long aIdHaendler,
			BCcModellSetGruppeEO aModellSetGruppe) {
		return getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(aIdHaendler, null, aModellSetGruppe);
	}

	@Override
	public List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
			Long aIdHaendler,
			Long aIdPlanerStichtagPeriodeMessung,
			BCcModellSetGruppeEO aModellSetGruppe) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerStichtagPeriodeErgebnisEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_EO.ID_HAENDLER, aIdHaendler));

		DetachedCriteria stichtagPeriodeMessungCriteria = criteria.createCriteria(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_ERGEBNIS_EO.PLANER_STICHTAG_PERIODE_MESSUNG);
		stichtagPeriodeMessungCriteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.IST_LETZTE_MESSUNG, true));
		if (aIdPlanerStichtagPeriodeMessung != null) {
			stichtagPeriodeMessungCriteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.ID, aIdPlanerStichtagPeriodeMessung));
		}

		DetachedCriteria stichtagPeriodeCriteria = stichtagPeriodeMessungCriteria.createCriteria(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_MESSUNG_EO.PLANER_STICHTAG_PERIODE);
		stichtagPeriodeCriteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_STICHTAG_PERIODE_EO.MODELL_SET_GRUPPE, aModellSetGruppe));

		return findAll(criteria);
	}

	@Override
	public List<BCcPlanerStichtagPeriodeEO> getStichtagPeriodeEOListOfNotErfuelltBasisBedingungenAndNotCreatedAusnahmegenehmigung(
			BCnModellSetGruppe aModellSetGruppe,
			Integer aJahr,
			Long aIdHaendler,
			Long aIdStichtagPeriodeToInclude) {

//		SELECT sp.*, sm.*, se.*, a.* FROM PLANER_STICHTAG_PERIODE sp
//		join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = sp.ID_MODELL_SET_GRUPPE and msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019)
//		join PLANER_STICHTAG_PERIODE_MESSUNG sm on (sm.ID_PLANER_STICHTAG_PERIODE = sp.ID_PLANER_STICHTAG_PERIODE and sm.IST_LETZTE_MESSUNG = 1)
//		join PLANER_STICHTAG_PERIODE_ERGEBNIS se on (se.ID_PLANER_STICHTAG_PERIODE_MESSUNG = sm.ID_PLANER_STICHTAG_PERIODE_MESSUNG and se.ID_HAENDLER = 11008 and se.SIND_BASIS_BEDINGUNGEN_ERFUELLT = 0)
//		left join PLANER_AUSNAHMEGENEHMIGUNG a on (a.ID_PLANER_STICHTAG_PERIODE = sp.ID_PLANER_STICHTAG_PERIODE and a.ID_HAENDLER = 11008)
//		where a.ID_PLANER_AUSNAHMEGENEHMIGUNG is NULL

		String hql = "SELECT sp.* FROM " + PLANER_STICHTAG_PERIODE_ENTITY.ENTITY_NAME + " sp " +
			" join " + MODELL_SET_GRUPPE_ENTITY.ENTITY_NAME + " msg on (msg." + MODELL_SET_GRUPPE_ENTITY.ID_MODELL_SET_GRUPPE__NAME + " = sp."  + PLANER_STICHTAG_PERIODE_ENTITY.ID_MODELL_SET_GRUPPE__NAME +
																																" and msg." + MODELL_SET_GRUPPE_ENTITY.NUTZUNG_TYP__NAME + " = :nutzungTyp and msg." + MODELL_SET_GRUPPE_ENTITY.JAHR__NAME+ " = :jahr) " +
			" join " + PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ENTITY_NAME + " sm on (sm." + PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME + " = sp." + PLANER_STICHTAG_PERIODE_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME +
																																							" and sm." + PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.IST_LETZTE_MESSUNG__NAME + " = :letzeMessung) " +
			" join " + PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ENTITY_NAME + " se on (se." + PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NAME + " =  sm." + PLANER_STICHTAG_PERIODE_MESSUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE_MESSUNG__NAME +
																																							" and se." + PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.ID_HAENDLER__NAME + " = :idHaendler " +
																																							" and se." + PLANER_STICHTAG_PERIODE_ERGEBNIS_ENTITY.SIND_BASIS_BEDINGUNGEN_ERFUELLT__NAME + " = 0) " +
			" left join " + PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ENTITY_NAME + " a on (a." + PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME + " = sp." + PLANER_STICHTAG_PERIODE_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME +
																																						" and a." + PLANER_AUSNAHMEGENEHMIGUNG_ENTITY.ID_HAENDLER__NAME + " = :idHaendler)" +
			" where a.ID_PLANER_AUSNAHMEGENEHMIGUNG is NULL";

		if (aIdStichtagPeriodeToInclude != null) {
			hql += " or sp." + PLANER_STICHTAG_PERIODE_ENTITY.ID_PLANER_STICHTAG_PERIODE__NAME + " = :idStichtagPeriodeToInclude ";
		}

		Query<BCcPlanerStichtagPeriodeEO> q = currentSession().createNativeQuery(hql, BCcPlanerStichtagPeriodeEO.class);
		q.setParameter("idHaendler", aIdHaendler);
		q.setParameter("nutzungTyp", aModellSetGruppe.getItemCode());
		q.setParameter("jahr", aJahr);
		q.setParameter("letzeMessung", true);
		if (aIdStichtagPeriodeToInclude != null) {
			q.setParameter("idStichtagPeriodeToInclude", aIdStichtagPeriodeToInclude);
		}
		return q.list();

	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Plane Aktuelles Ergebnis
	/////////////////////////////////////////////////////////////////////////////////////////////////

	@Override
	public BCcPlanerAktuellesErgebnisEO insertAktuellesErgebnis(BCcPlanerAktuellesErgebnisEO aAktuellesErgebnisEO) {
		return insertData(aAktuellesErgebnisEO, true);
	}

	@Override
	@Transactional
	public int deleteAllAktuelleErgebnis(BCnModellSetGruppe aModellSetGruppe) {
		/* HPTASK Stefan Felber 22.05 14:42:52 rewrite to CriteriaDelete & Think about removing Transactional (it will require to create facade method) */
		String hql = "delete from " + BCcgEOMetadata.PLANER_AKTUELLES_ERGEBNIS_EO.ENTITY + " where "
				+ BCcgEOMetadata.PLANER_AKTUELLES_ERGEBNIS_EO.NUTZUNG_TYP + " = :nutzungTyp";
		Query query = this.currentSession().createQuery(hql);
		query.setParameter(BCcgEOMetadata.PLANER_AKTUELLES_ERGEBNIS_EO.NUTZUNG_TYP, aModellSetGruppe.getItemCode());
		return query.executeUpdate();
	}

	@Override
	public BCcPlanerAktuellesErgebnisEO getAktuellesErgebnisEO(Long aIdHaendler, BCnModellSetGruppe aModellSetGruppe) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPlanerAktuellesErgebnisEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_AKTUELLES_ERGEBNIS_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCcgEOMetadata.PLANER_AKTUELLES_ERGEBNIS_EO.NUTZUNG_TYP, aModellSetGruppe.getItemCode()));
		return findUniqueByCriteria(BCcPlanerAktuellesErgebnisEO.class, false, criteria);
	}

	@Override
	public Boolean getIstPoolingAktive(Integer aJahr, BCnModellSetGruppe aModellSetGruppe)
	{
		if (aModellSetGruppe == null)
		{
			return false;
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetGruppePlanerEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR, aJahr));
		criteria.add(Restrictions.eq(BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE, aModellSetGruppe.getItemCode()));

		BCcModellSetGruppePlanerEO entity = findUniqueByCriteria(BCcModellSetGruppePlanerEO.class, false, criteria);

		return entity != null ? entity.getIstPoolingAktiv() : false;
	}

	@Override
	public List<BCiPlusMinAnzahlHhOTO> getPlusMinAnzahlHHData(Long aIdHauptHaendler, int aYear, String aNutzungType){

		List<BCiPlusMinAnzahlHhOTO> resultSet = new ArrayList<>();

		String queryAsString = "EXEC UP_GET_PLUS_MIN_ANZAHL_HH :idHaendler, :jahr, :nutzungTyp";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("idHaendler", aIdHauptHaendler);
		query.setParameter("jahr", aYear);
		query.setParameter("nutzungTyp", aNutzungType);

		List queryResult = query.list();

		for (int i = 0; i < queryResult.size(); i++) {
			BCigdPlusMinAnzahlHhOTO result = new BCcgdPlusMinAnzahlHhOTO();
			var row = (Object[])queryResult.get(i);
			int index = 0;

			var mpdelSetIdAsInt = resolveColumnValue(row[index++],Integer.class);
			result.setIdModelSet(Long.valueOf(mpdelSetIdAsInt));
			result.setCount(resolveColumnValue(row[index++],Integer.class));

			resultSet.add(result);
		}

		return resultSet;
	}
}


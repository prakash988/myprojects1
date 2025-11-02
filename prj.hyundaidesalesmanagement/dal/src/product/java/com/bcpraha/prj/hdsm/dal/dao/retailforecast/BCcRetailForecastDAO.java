package com.bcpraha.prj.hdsm.dal.dao.retailforecast;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.coalesce;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.distinctByKey;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnPortletGraphCheckmark;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFExportTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.*;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcgBenutzerEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcgRegionEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcgDokumentEOMetadata;

import org.apache.axis2.databinding.types.xsd.DateTime;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonQueryDslDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcgDistriktEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcgHaendlerEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcgHaendlerVertragEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcgHaendlerMvzEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcgBestellungEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcgModellSetEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcgModellSetGruppeEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcgVModellSetDefinitionEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.retailforecast.*;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcReportSchabloneEO;
import com.bcpraha.prj.hdsm.dal.eo.system.reportschablone.BCcgReportSchabloneEOMetadata;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcRetailForecastDAO}
 * </p>
 * <p>
 * Description: BCcRetailForecastDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 14:30
 */
@Repository
public class BCcRetailForecastDAO extends BCcCommonQueryDslDAO implements BCiRetailForecastDAO {

	@Override
	public BCcVertriebKanalEO getVertriebKanal(Long aId) {
		return resolveData(BCcVertriebKanalEO.class, aId, LockMode.NONE);
	}

	@Override
	public List<BCcVertriebKanalEO> getVertriebKanalList(int aJahr, int aMonat) {
		var vetriebkanal = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcVertriebKanalEO> query = createDetachedQueryFrom(vetriebkanal);

		query.where(vetriebkanal.jahr.eq(aJahr).and(vetriebkanal.monat.eq(aMonat)))
				.orderBy(vetriebkanal.typ.desc(), vetriebkanal.sortierungIndex.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public BCcVertriebKanalEO insertVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO) {
		return insertData(aVertriebKanalEO, true);
	}

	@Override
	public void updateVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO) {
		updateData(aVertriebKanalEO);
	}

	@Override
	public boolean IsExistRfLimitForVertriebKanal(Long aIdVertriebKanal){
		var vertriebKanalModellSetList  = this.getVertriebKanalModellSetsExistsForRfLimits(aIdVertriebKanal);
		if(vertriebKanalModellSetList.size() > 0){
			return true;
		}
		return  false;
	}

	@Override
	public void deleteVertriebKanal(BCcVertriebKanalEO aVertriebKanalEO) {

		if(this.IsExistRfLimitForVertriebKanal(aVertriebKanalEO.getIdVertriebKanal())){
			var text = BCsLocalizator.getText(BCrgHDSMBundle.BESTEHENDE_KANALE_KONNEN_NICHT_GELOSCHT_WERDEN__DA_FUR_DIES);
			throw new BCxLocalizableException(text, null);
		}
		var vertriebKanalModellSetEOList = this.getVertriebKanalModellSetList(aVertriebKanalEO.getIdVertriebKanal());

		// delete all vertriebKanalModellSet for vertriebkanal
		for (BCcVertriebKanalModellSetEO vertriebKanalModellSetEO : vertriebKanalModellSetEOList) {
			deleteData(vertriebKanalModellSetEO);
		}

		var forecastWertList = this.getRFForecastWertForVertriebKanal(aVertriebKanalEO.getIdVertriebKanal());

		// delete all wert for vertriebkanal
		for (BCcRFForecastWertEO forecastWertEO : forecastWertList) {
			deleteData(forecastWertEO);
		}

		// delete vertriebkanal
		deleteData(aVertriebKanalEO);
	}

	@Override
	public void deleteVertriebKanalsOverrideCopying(Integer aJahr, Integer aMonat) {
		var vetriebkanal = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcVertriebKanalEO> query = createDetachedQueryFrom(vetriebkanal);

		query.where(vetriebkanal.jahr.eq(aJahr));

		if (aMonat != null) {
			query.where(vetriebkanal.monat.eq(aMonat));
		}

		var list = findAll(query);

		for (BCcVertriebKanalEO vkEO : list) {
			this.deleteVertriebKanal(vkEO);
		}
	}

	@Override
	public List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetList(Long aIdVertriebKanal) {
		var vm = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var ms = BCcgModellSetEOMetadata.modellSet;
		HibernateQuery<BCcVertriebKanalModellSetEO> query = createDetachedQuery();

		query.select(vm)
				.from(vm)
				.innerJoin(ms).on(vm.idModellSet.eq(ms.id))
				.where(vm.idVertriebKanal.eq(aIdVertriebKanal))
				.orderBy(ms.sortingIndex.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetListForYearMonat(int aJahr, int aMonat) {
		var v = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var ms = BCcgModellSetEOMetadata.modellSet;
		var vk = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcVertriebKanalModellSetEO> query = createDetachedQuery();

		query.select(v)
				.from(v)
				.innerJoin(vk).on(v.idVertriebKanal.eq(vk.idVertriebKanal))
				.innerJoin(ms).on(v.idModellSet.eq(ms.id))
				.where(vk.jahr.eq(aJahr).and(vk.monat.eq(aMonat)))
				.orderBy(v.idVertriebKanal.asc(), ms.sortingIndex.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<Integer> getVertribKanalYearList() {
		var vetriebkanal = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<Integer> query = createDetachedQueryFrom(vetriebkanal);

		query
				.select(vetriebkanal.jahr)
				.distinct()
				.orderBy(vetriebkanal.jahr.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcRFForecastWertEO> getRFForecastWertForVertriebKanal(Long aIdVertriebKanal) {
		var w = BCcgRFForecastWertEOMetadata.rFForecastWert;
		HibernateQuery<BCcRFForecastWertEO> query = createDetachedQueryFrom(w);

		query.where(w.idVertriebKanal.eq(aIdVertriebKanal));

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcgdRfForecastWertIdValueOTO> getRFForecastWertList(Long aIdRFStichtag, BCnForecastGeoTyp aGeoTyp, Long aId) {
		var w = BCcgRFForecastWertEOMetadata.rFForecastWert;
		var h = BCcgHaendlerEOMetadata.haendler;
		var d = BCcgDistriktEOMetadata.distrikt;
		var rhdz = BCcgRFHaendlerDistriktZielEOMetadata.rFHaendlerDistriktZiel;

		HibernateQuery<BCcgdRfForecastWertIdValueOTO> query = createDetachedQueryFrom(w);

		query.where(w.idRFStichtag.eq(aIdRFStichtag));
		query.innerJoin(h).on(h.idHaendler.eq(w.idHaendler));

		if (aGeoTyp == BCnForecastGeoTyp.REGION)
		{
			query
					.leftJoin(rhdz).on(w.idHaendler.eq(rhdz.idHaendler))
					.leftJoin(d).on(d.idDistrikt.eq(rhdz.idDistrikt.coalesce(h.distrikt.idDistrikt)));

			query.where(d.idRegion.eq(aId));
			query.where(w.idRFHaendlerDistrictZiel.eq(rhdz.idRFHaendlerDistrictZiel).or(w.idRFHaendlerDistrictZiel.isNull()));

			query.select(Projections.constructor(
					BCcgdRfForecastWertIdValueOTO.class,
					rhdz.idDistrikt.coalesce(h.distrikt.idDistrikt),
					w.wert.sum()
			)).groupBy(rhdz.idDistrikt.coalesce(h.distrikt.idDistrikt));
		}
		else if (aGeoTyp == BCnForecastGeoTyp.HAENDLERNETZ_GESAMT)
		{
			query.select(Projections.constructor(
					BCcgdRfForecastWertIdValueOTO.class,
					h.distrikt.idRegion,
					w.wert.sum()
			)).groupBy(h.distrikt.idRegion);
		}
		else
		{
			query
					.leftJoin(rhdz).on(rhdz.idDistrikt.eq(aId).and(w.idHaendler.eq(rhdz.idHaendler)));

			query.where(w.idRFHaendlerDistrictZiel.eq(rhdz.idRFHaendlerDistrictZiel).or(w.idRFHaendlerDistrictZiel.isNull()));

			query.select(Projections.constructor(
					BCcgdRfForecastWertIdValueOTO.class,
					h.idHaendler,
					w.wert.sum()
			)).groupBy(h.idHaendler);
		}

		var result = findAll(query);

		return result;
	}

	public List<BCcgdRfForecastWertIdValueOTO> getRegionMVZForYearMonat(Integer aJahr, Integer aMonat) {
		var dz = BCcgDistriktMVZEOMetadata.distriktMVZ;
		var d = BCcgDistriktEOMetadata.distrikt;
		HibernateQuery<BCcgdRfForecastWertIdValueOTO> query = createDetachedQueryFrom(d);

		var query2 = query.select(Projections.constructor(
				BCcgdRfForecastWertIdValueOTO.class,
				d.idRegion,
				dz.mvz.sum()
		))
				.innerJoin(dz).on(d.idDistrikt.eq(dz.idDistrikt))
				.where(dz.jahr.eq(aJahr).and(dz.monat.eq(aMonat)))
				.groupBy(d.idRegion);

		var result = findAll(query2);

		return result;
	}

	@Override
	public List<BCcModellSetEO> getModelSetListForRetailForecasting(int aJahr) {
		var ms = BCcgModellSetEOMetadata.modellSet;
		var g = BCcgModellSetGruppeEOMetadata.modellSetGruppe;
		HibernateQuery<BCcModellSetEO> query = createDetachedQuery();

		query.select(ms)
				.from(ms)
				.innerJoin(g).on(ms.idModellSetGruppe.eq(g.id).and(g.nutzungType.eq(BCnModellSetGruppe.RF.getItemCode())))
				.where(g.jahr.eq(aJahr))
				.orderBy(ms.sortingIndex.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public BCcVertriebKanalModellSetEO insertVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO) {
		return insertData(aVertriebKanalModellSetEO, true);
	}

	@Override
	public void updateVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO) {
		updateData(aVertriebKanalModellSetEO);
	}

	@Override
	public void deleteVertriebKanalModellSet(BCcVertriebKanalModellSetEO aVertriebKanalModellSetEO) {
		deleteData(aVertriebKanalModellSetEO);
	}

	@Override
	public List<BCcRFStichtagEO> getStichtagListForYear(int aJahr) {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.where(s.jahr.eq(aJahr)).orderBy(s.datumAbgeschlossen.coalesce(s.datumGeplant).desc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcRFStichtagEO> getAllStichtageList() {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.orderBy(s.datumGeplant.desc());

		var result = findAll(query);

		return result;
	}

	@Override
	public BCcRFStichtagEO getLastStichtagForYearMonth(int aJahr, int aMonat) {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.where(s.jahr.eq(aJahr).and(s.monat.eq(aMonat))).orderBy(s.datumGeplant.desc()).limit(1L);

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public BCcRFStichtagEO getStichtagBeforeStichtag(BCcRFStichtagEO aStichtag) {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.where(s.jahr.eq(aStichtag.getJahr())
				.and(s.monat.eq(aStichtag.getMonat()))
				.and(s.idRFStichtag.lt(aStichtag.getIdRFStichtag())))
				.orderBy(s.datumGeplant.desc()).limit(1L);

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public void frozeHaendlerMvzForStichTag(Long aIdRFStichtag)
	{
		var resultList = currentSession().createNativeQuery("exec [dbo].[up_copy_HAENDLER_MVZ_TO_RF_HAENDLER_MVZ] ?1")
				.setParameter(1, aIdRFStichtag)
				.executeUpdate();

	}
	@Override
	public BCcRFStichtagEO getStichtag(Long aIdRFStichtag) {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.where(s.idRFStichtag.eq(aIdRFStichtag));

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override

	public BCcRFStichtagEO getStichtagById(Long aId) {
		var stichTag = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(stichTag);

		var result = findUniqueByQuery(query.where(stichTag.idRFStichtag.eq(aId)), false);

		return result;
	}

	@Override
	public BCcRFStichtagEO getLastStichtag() {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQueryFrom(s);

		query.orderBy(s.idRFStichtag.desc()).limit(1L);

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<Integer> getStichtagYearList() {
		//select distinct r.Jahr from RF_STICHTAG r order by Jahr desc
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		HibernateQuery<Integer> query = createDetachedQueryFrom(s);

		query.select(s.jahr).distinct().orderBy(s.jahr.desc());

		return findAll(query);
	}

	@Override
	public BCcRFStichtagEO insertStichtag(BCcRFStichtagEO aRFStichtagEO) {
		return insertData(aRFStichtagEO, true);
	}

	@Override
	public void updateStichtag(BCcRFStichtagEO aRFStichtagEO) {
		updateData(aRFStichtagEO);
	}

	@Override
	public BCcRFStichtagDistriktEO insertStichtagDistrikt(BCcRFStichtagDistriktEO aRFStichtagDistriktEO) {
		return insertData(aRFStichtagDistriktEO, true);
	}

	@Override
	public void updateRFStichtagDistrikt(BCcRFStichtagDistriktEO aRFStichtagDistriktEO) {
		updateData(aRFStichtagDistriktEO);
	}

	@Override
	public List<BCcDistriktEO> getDistriktForStichtag(Long aIdStichtag) {
		var d = BCcgDistriktEOMetadata.distrikt;
		var sd = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		HibernateQuery<BCcDistriktEO> query = createDetachedQuery();

		query.select(d)
				.from(d)
				.innerJoin(sd).on(d.idDistrikt.eq(sd.idDistrikt))
				.where(sd.idRFStichtag.eq(aIdStichtag))
				.orderBy(d.idDistrikt.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcDistriktEO> getAllDistrikt() {
		var d = BCcgDistriktEOMetadata.distrikt;
		HibernateQuery<BCcDistriktEO> query = createDetachedQuery();

		query.select(d)
				.from(d)
				.orderBy(d.idDistrikt.asc());

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcHaendlerEO> getAllActiveHaendlerForForecast(Integer aJahr, Integer aMonat, Long aIdDistrikt, boolean isMvzNotNull, Long aIdRfStichtagAbgeschlossen) {
		var h = BCcgHaendlerEOMetadata.haendler;
		var hf = BCcgHaendlerVertragEOMetadata.haendlerVertrag;
		var hm = BCcgHaendlerMvzEOMetadata.haendlerMvz;

		HibernateQuery<BCcHaendlerEO> query = createDetachedQuery();

		Integer yearPlus1 = aJahr + 1;
		Integer yearMinus1 = aJahr - 1;

		// only haendler aktiv with (NW/Neuwagen contract) VERTRAG_ART_ID = 1 for current year
		query.select(h)
				.from(h)
				.innerJoin(hf).on(h.idHaendler.eq(hf.idHaendler))
				.where(h.aktiv.eq(true)
						.and(hf.vertragArtId.eq(1L)
								.and(hf.datumBeginn.year().lt(yearPlus1)
										.and(hf.datumEnde.isNull()
												.or(hf.datumEnde.year().gt(yearMinus1))
										)
								)
						)
				);


		if (aIdDistrikt!=null)
		{
			query.where(h.distrikt.idDistrikt.eq(aIdDistrikt));
		}

		if (isMvzNotNull)
		{
			if (aIdRfStichtagAbgeschlossen == null)
				query.innerJoin(hm).on(h.idHaendler.eq(hm.idHaendler).and(hm.jahr.eq(aJahr).and(hm.monat.eq(aMonat))))
				.where(hm.mvz.isNotNull());
			else {
				var rfhm = BCcgRFHaendlerMvzEOMetadata.rFHaendlerMvz;

				query.innerJoin(rfhm).on(h.idHaendler.eq(rfhm.idHaendler).and(rfhm.jahr.eq(aJahr).and(rfhm.monat.eq(aMonat)).and(rfhm.idRfStichtag.eq(aIdRfStichtagAbgeschlossen))))
						.where(rfhm.mvz.isNotNull());
			}
		}

		query.orderBy(h.nummer.asc());

		var result = findAll(query);

//		var rFHaendlerDistriktZielList = getRFHaendlerDistriktZielList(aJahr);
//		if (!CollectionUtils.isEmpty(rFHaendlerDistriktZielList))
//		{
//			for (var rFHaendlerDistriktZiel : rFHaendlerDistriktZielList) {
//
//				var haendler = result.stream()
//						.filter(v -> v.getIdHaendler().equals(rFHaendlerDistriktZiel.getIdHaendler())
//						&& !v.getDistrictId().equals(rFHaendlerDistriktZiel.getIdDistrikt())
//								)
//						.findAny();
//
//				if (haendler!=null) {
//
//					var distrikt = result.stream()
//							.filter(v -> v.getDistrictId().equals(rFHaendlerDistriktZiel.getIdDistrikt())
//							)
//							.findFirst();
//
//						haendler.get().setDistrikt(distrikt.get().getDistrikt());
//
//						result.add(haendler.get());
//				}
//
//			}
//		}

		return result;
	}

	@Override
	public List<BCcRFHaendlerDistriktZielEO> getRFHaendlerDistriktZielList(Integer aJahr, Long aIdDistrikt) {
		var d = BCcgRFHaendlerDistriktZielEOMetadata.rFHaendlerDistriktZiel;
		HibernateQuery<BCcRFHaendlerDistriktZielEO> query = createDetachedQuery();

		query.select(d)
				.from(d)
				.where(d.jahr.eq(aJahr));

		if (aIdDistrikt!=null)
		{
			query.where(d.idDistrikt.eq(aIdDistrikt));
		}

		return findAll(query);
	}

	@Override
	public List<BCcDistriktMVZEO> getAllDistriktForZiel(Integer aJahr, Integer aMonat) {
		var d = BCcgDistriktMVZEOMetadata.distriktMVZ;
		HibernateQuery<BCcDistriktMVZEO> query = createDetachedQuery();

		query.select(d)
				.from(d)
				.where(d.jahr.eq(aJahr).and(d.monat.eq(aMonat)))
				.orderBy(d.idDistrikt.asc());

		return findAll(query);
	}

	@Override
	public List<BCcRFForecastWertEO> getForecastWertForStichtag(Long aIdStichtag, Long aIdDistrikt) {
		var w = BCcgRFForecastWertEOMetadata.rFForecastWert;
		var rhdz = BCcgRFHaendlerDistriktZielEOMetadata.rFHaendlerDistriktZiel;

		HibernateQuery<BCcRFForecastWertEO> query = createDetachedQueryFrom(w);

		query.where(w.idRFStichtag.eq(aIdStichtag));

		if (aIdDistrikt!=null)
		{
			query
					.leftJoin(rhdz).on(rhdz.idDistrikt.eq(aIdDistrikt).and(w.idHaendler.eq(rhdz.idHaendler)));

			query.where(w.idRFHaendlerDistrictZiel.eq(rhdz.idRFHaendlerDistrictZiel).or(w.idRFHaendlerDistrictZiel.isNull()));
		}

		return findAll(query);
	}


	@Override
	public List<BCcgdExisitngForecastWertForDistriktStichtagLimitOTO> getExisitngForecastWertForDistriktStichtagLimit(Long aIdStichtag) {
		/*
		select  d.ID_DISTRIKT,d.ID_REGION,,r.ID_VERTRIEB_KANAL,r.ID_MODELL_SET, sum(r.WERT) from RF_FORECAST_WERT r
	inner join HAENDLER h on h.ID_HAENDLER=r.ID_HAENDLER
	inner join DISTRIKT d on d.ID_DISTRIKT=h.ID_DISTRIKT
	inner join RF_STICHTAG s on s.ID_RF_STICHTAG=r.ID_RF_STICHTAG
	inner join VERTRIEB_KANAL v on v.ID_VERTRIEB_KANAL=r.ID_VERTRIEB_KANAL and v.JAHR=s.JAHR and v.MONAT=s.MONAT
	inner join VERTRIEB_KANAL_MODELL_SET vm on vm.ID_VERTRIEB_KANAL=r.ID_VERTRIEB_KANAL and vm.ID_MODELL_SET=r.ID_MODELL_SET
	where r.ID_RF_STICHTAG=1
	and h.ID_DISTRIKT=1
	and exists (select * from RF_LIMIT l where l.ID_VERTRIEB_KANAL_MODELL_SET=vm.ID_VERTRIEB_KANAL_MODELL_SET)
group by r.ID_VERTRIEB_KANAL,r.ID_MODELL_SET,d.ID_DISTRIKT,d.ID_REGION
		*/

		var d = BCcgDistriktEOMetadata.distrikt;
		var r = BCcgRFForecastWertEOMetadata.rFForecastWert;
		var h = BCcgHaendlerEOMetadata.haendler;
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		var v = BCcgVertriebKanalEOMetadata.vertriebKanal;
		var vm = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var l = BCcgRFLimitEOMetadata.rFLimit;

		var queryDetachedLimits = createDetachedQuery();
		var queryLimits = queryDetachedLimits.from(l).where(l.idVertriebKanalModelSet.eq(vm.idVertriebKanalModellSet));

		HibernateQuery<BCcgdExisitngForecastWertForDistriktStichtagLimitOTO> query = createDetachedQueryFrom(r);

		var query2 = query.select(Projections.constructor(
				BCcgdExisitngForecastWertForDistriktStichtagLimitOTO.class,
				d.idDistrikt,
				r.idModellSet,
				d.idRegion,
				r.idVertriebKanal,r.wert.sum())
				)
				.innerJoin(h).on(h.idHaendler.eq(r.idHaendler))
				.innerJoin(d).on(d.idDistrikt.eq(h.distrikt.idDistrikt))
				.innerJoin(s).on(s.idRFStichtag.eq(r.idRFStichtag))
				.innerJoin(v).on(v.idVertriebKanal.eq(r.idVertriebKanal).and(v.jahr.eq(s.jahr).and(v.monat.eq(s.monat))))
				.innerJoin(vm).on(vm.idVertriebKanal.eq(r.idVertriebKanal).and(vm.idModellSet.eq(r.idModellSet)))
				.where(r.idRFStichtag.eq(aIdStichtag).and(queryLimits.exists()))
				.groupBy(r.idVertriebKanal, r.idModellSet,d.idDistrikt,d.idRegion);

//		if (aIdDistrikt!=null)
//			query2.where(h.distrikt.idDistrikt.eq(aIdDistrikt));
//
//		if (aIdDistriktExclude!=null)
//			query2.where(h.distrikt.idDistrikt.ne(aIdDistriktExclude));
//
//		if (aGeoTyp.equals(BCnForecastGeoTyp.DISTRIKT))
//		{
//			query2.where(d.idRegion.ne(aIdRegion));
//		}
//		else if (aGeoTyp.equals(BCnForecastGeoTyp.REGION))
//		{
//			query2.where(d.idRegion.eq(aIdRegion));
//		}

		var result = findAll(query2);

		return result;
	}


	@Override
	public List<BCcVertriebKanalModellSetEO> getVertriebKanalModellSetsExistsForRfLimits(Long aIdVertriebKanal) {
		var w = BCcgRFLimitEOMetadata.rFLimit;
		var vm = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		HibernateQuery<BCcVertriebKanalModellSetEO> query = createDetachedQueryFrom(vm);

		query.
				innerJoin(w).on(vm.idVertriebKanalModellSet.eq(w.idVertriebKanalModelSet))
				.where(vm.idVertriebKanal.eq(aIdVertriebKanal));

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcRFForecastWertEO> getForecastWertForDistrikt(Long aIdRFStichtagDistrikt, Long aIdHaendler, Long idRFHaendlerDistrictZiel) {
		var w = BCcgRFForecastWertEOMetadata.rFForecastWert;
		var sd = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		var h = BCcgHaendlerEOMetadata.haendler;

		HibernateQuery<BCcRFForecastWertEO> query = createDetachedQuery();

		query.select(w)
				.from(w)
				.innerJoin(sd).on(w.idRFStichtag.eq(sd.idRFStichtag))
				.innerJoin(h).on(w.idHaendler.eq(h.idHaendler))
				.where(sd.idRFStichtagDistrikt.eq(aIdRFStichtagDistrikt).and(w.idHaendler.eq(aIdHaendler)));

		if (idRFHaendlerDistrictZiel!=null)
		{
			query.where(w.idRFHaendlerDistrictZiel.eq(idRFHaendlerDistrictZiel));
		}

		return findAll(query);
	}

	@Override
	public List<Integer> getLimitZielYearList() {

		//var lz = BCcgRFLimitEOMetadata.rFLimit;
		var vk = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<Integer> query = createDetachedQueryFrom(vk);

		query.select(vk.jahr).distinct().orderBy(vk.jahr.desc());

		return findAll(query);
	}

	@Override
	public List<BCcHaendlerMvzEO> getHaendlerMvzListForMonat(Integer aJahr, Integer aMonat, Long aIdDistrikt) {
		var hm = BCcgHaendlerMvzEOMetadata.haendlerMvz;
		HibernateQuery<BCcHaendlerMvzEO> query = createDetachedQueryFrom(hm);

		query.where(hm.jahr.eq(aJahr).and(hm.monat.eq(aMonat)));

		if (aIdDistrikt!=null)
		{

			var h = BCcgHaendlerEOMetadata.haendler;
			query
					.innerJoin(h).on(h.idHaendler.eq(hm.idHaendler))
					.where(h.distrikt.idDistrikt.eq(aIdDistrikt));
		}

		return findAll(query);
	}

	@Override
	public List<BCcgdForeCastHaendlerMvzOTO> getHdlMvzListForStichtag(BCcRFStichtagEO stichtag, Long aIdDistrikt, Long aIdHaendler){

		if(stichtag.getDatumAbgeschlossen() != null){
			return this.getRFHdlMvzList(stichtag, aIdDistrikt, aIdHaendler);
		}
		else return this.getHdlMvzList(stichtag, aIdDistrikt, aIdHaendler);
	}

	private List<BCcgdForeCastHaendlerMvzOTO> getHdlMvzList(BCcRFStichtagEO stichtag, Long aIdDistrikt, Long aIdHaendler) {
		var hm = BCcgHaendlerMvzEOMetadata.haendlerMvz;
		HibernateQuery<BCcgdForeCastHaendlerMvzOTO> query = createDetachedQueryFrom(hm);

		query.select(Projections.constructor(
				BCcgdForeCastHaendlerMvzOTO.class,
				hm.idHaendler,
				hm.mvz
		));
		query.where(hm.jahr.eq(stichtag.getJahr()).and(hm.monat.eq(stichtag.getMonat())));

		if (aIdDistrikt!=null)
		{

			var h = BCcgHaendlerEOMetadata.haendler;
			query
					.innerJoin(h).on(h.idHaendler.eq(hm.idHaendler))
					.where(h.distrikt.idDistrikt.eq(aIdDistrikt));
		}

		if (aIdHaendler != null)
		{
			query.where(hm.idHaendler.eq(aIdHaendler));
		}

		return findAll(query);
	}
	private List<BCcgdForeCastHaendlerMvzOTO> getRFHdlMvzList(BCcRFStichtagEO stichtag, Long aIdDistrikt, Long aIdHaendler) {


		var rfhm = BCcgRFHaendlerMvzEOMetadata.rFHaendlerMvz;
		HibernateQuery<BCcgdForeCastHaendlerMvzOTO> query = createDetachedQueryFrom(rfhm);

		query.select(Projections.constructor(
					BCcgdForeCastHaendlerMvzOTO.class,
					rfhm.idHaendler,
					rfhm.mvz
			));

		query.where(rfhm.jahr.eq(stichtag.getJahr())
				.and(rfhm.monat.eq(stichtag.getMonat()))
				.and(rfhm.idRfStichtag.eq(stichtag.getIdRFStichtag()))
		);

		if (aIdDistrikt!=null)
		{
			var h = BCcgHaendlerEOMetadata.haendler;
			query
					.innerJoin(h).on(h.idHaendler.eq(rfhm.idHaendler))
					.where(h.distrikt.idDistrikt.eq(aIdDistrikt));
		}

		if (aIdHaendler != null)
		{
			query.where(rfhm.idHaendler.eq(aIdHaendler));
		}

		return findAll(query);
	}

	@Override
	public List<BCcDistriktMVZEO> getDistriktMVZForYearMonat(Integer aJahr, Integer aMonat, Long aIdDistrikt) {
		var dz = BCcgDistriktMVZEOMetadata.distriktMVZ;
		HibernateQuery<BCcDistriktMVZEO> query = createDetachedQueryFrom(dz);

		query.where(dz.jahr.eq(aJahr).and(dz.monat.eq(aMonat)));

		if (aIdDistrikt!=null)
		{
			query.where(dz.idDistrikt.eq(aIdDistrikt));
		}

		return findAll(query);
	}

	@Override
	public List<BCcDistriktEO> getDistriktForStichtag4Combo(Long aIdStichtag) {
		var d = BCcgDistriktEOMetadata.distrikt;
		var sd = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;

		HibernateQuery<BCcDistriktEO> query = createDetachedQuery();

		query.select(d)
				.from(d)
				.innerJoin(sd).on(d.idDistrikt.eq(sd.idDistrikt))
				.where(sd.idRFStichtag.eq(aIdStichtag))
				.orderBy(d.codeName.asc());

		return findAll(query);
	}

	@Override
	public BCcRFStichtagDistriktEO getRFStichtagDistrikt(Long aIdStichtag, Long aIdDistrikt) {
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		HibernateQuery<BCcRFStichtagDistriktEO> query = createDetachedQueryFrom(s);

		query.where(s.idRFStichtag.eq(aIdStichtag).and(s.idDistrikt.eq(aIdDistrikt)));

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public BCcRFStichtagDistriktEO getRFStichtagDistriktById(Long aIdRFStichtagDistrikt) {
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		HibernateQuery<BCcRFStichtagDistriktEO> query = createDetachedQueryFrom(s);

		query.where(s.idRFStichtagDistrikt.eq(aIdRFStichtagDistrikt));

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCcRFStichtagDistriktEO> getRFStichtagDistriktList(Long aIdStichtag) {
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		HibernateQuery<BCcRFStichtagDistriktEO> query = createDetachedQueryFrom(s);

		query.where(s.idRFStichtag.eq(aIdStichtag));

		var result = findAll(query);

		return result;
	}

	@Override
	public List<BCcgdDistriktListOfRFStichtagDistriktOTO> getDistriktListOfRFStichtagDistrikt(Long aIdStichtag, Long aIdRegion) {
		var d = BCcgDistriktEOMetadata.distrikt;
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		var b = BCcgBenutzerEOMetadata.benutzer;
		HibernateQuery<BCcgdDistriktListOfRFStichtagDistriktOTO> query = createDetachedQuery();

		var q = query.from(d)
				.leftJoin(s).on(d.idDistrikt.eq(s.idDistrikt).and(s.idRFStichtag.eq(aIdStichtag)))
				.leftJoin(b).on(b.idBenutzer.eq(s.changeUser.idBenutzer))
				.select(Projections.constructor(
						BCcgdDistriktListOfRFStichtagDistriktOTO.class,
						d.codeName,
						s.changeDate,
						d.idDistrikt,
						d.idRegion,
						s.status,
						new CaseBuilder()
								.when(b.isNotNull()).then(b.vorName.concat(" ").concat(b.nachName))
								.otherwise("")
				))
				.orderBy(d.idDistrikt.asc());

		if (aIdRegion!=null) {
			q.where(d.idRegion.eq(aIdRegion));
		}

		var result = findAll(q);

		return result;
	}

	@Override
	public List<BCcRFStichtagDistriktEO> getRFStichtagDistriktOfRegionList(Long aIdStichtag, Long aIdDistrikt) {
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		var d = BCcgDistriktEOMetadata.distrikt;
		HibernateQuery<BCcRFStichtagDistriktEO> query = createDetachedQueryFrom(s);

		var queryDetachedDistrikt = createDetachedQuery();
		var queryDistrikt = queryDetachedDistrikt.from(d).where(d.idDistrikt.eq(aIdDistrikt)).select(d.idRegion);

		query.where(s.idRFStichtag.eq(aIdStichtag).and(s.distrikt.idRegion.in(queryDistrikt)));

		var result = findAll(query);

		return result;
	}

	@Override
	public List<String> getDistrikNotRLAbgegebenList(Long aIdStichtag) {
		var s = BCcgRFStichtagDistriktEOMetadata.rFStichtagDistrikt;
		var d = BCcgDistriktEOMetadata.distrikt;
		HibernateQuery<BCcRFStichtagDistriktEO> query = createDetachedQueryFrom(s);

		var q = query.select(d.codeName)
				.innerJoin(d).on(d.idDistrikt.eq(s.idDistrikt))
				.where(s.idRFStichtag.eq(aIdStichtag).and(s.status.ne(BCnRFStichtagDistriktStatus.RL_ABGEGEBEN)));

		var result = findAll(q);

		return result;
	}

	@Override
	public List<BCcgdForecastHaendlerIstOTO> getHaenlderIstList(int aJahr, int aMonat) {
		Date endOfPrevioseMount = getEndOfPrevioseMount(aJahr, aMonat);
		Date startOfNextMount = getStartOfNextMount(aJahr, aMonat);

		/*
		* select 	coalesce(hihg.ID_HAENDLER_HAUPT, b.ID_HAENDLER_ALS_ZULASSUNG) as ID_MAIN_HANDLER, count(*)
			from Bestellung b
			left join RF_IST_HAENDLER_GRUPPE hihg on hihg.ID_HAENDLER_NEBEN = b.ID_HAENDLER_ALS_ZULASSUNG and hihg.JAHR = 2021
			where
				b.ZULASSUNG_ERFASSUNG_DATUM > '2021-07-31' and
				b.ZULASSUNG_ERFASSUNG_DATUM < '2021-09-01' and
				b.IST_STORNIERT = 0 and
				b.KFZ_RUECKNAHME_DATUM is null and
				b.FAKTURA_STORNO_DATUM is null and
				b.BESTELLUNG_STORNO_DATUM is null
			group by coalesce(hihg.ID_HAENDLER_HAUPT, b.ID_HAENDLER_ALS_ZULASSUNG)
		* */

		var b = BCcgBestellungEOMetadata.bestellung;
		var hihg = BCcgRFIstHaendlerGruppeEOMetadata.rFIstHaendlerGruppe;

  	var query = createDetachedQuery();
		var query2 = query
					.select(Projections.constructor(
						BCcgdForecastHaendlerIstOTO.class,
							hihg.idHaendlerHaupt.coalesce(b.idHaendlerAlsZulassung),
							b.count()))
					.from(b)
					.leftJoin(hihg).on(b.idHaendlerAlsZulassung.eq(hihg.idHaendlerNeben).and(hihg.jahr.eq(aJahr)))
					.where(b.zulassungErfassungDatum.after(endOfPrevioseMount)
							.and(b.zulassungErfassungDatum.before(startOfNextMount))
							.and(b.storniert.isFalse())
							.and(b.kfzRuecknahmeDatum.isNull())
							.and(b.fakturaStornoDatum.isNull())
							.and(b.bestellungStornoDatum.isNull())
							.and(b.idHaendlerAlsZulassung.isNotNull())
					)
				.groupBy(hihg.idHaendlerHaupt.coalesce(b.idHaendlerAlsZulassung));

		/*
			select ID_HAENDLER_ALS_ZULASSUNG,  count(*) as amount
			from Bestellung
			where
			ZULASSUNG_DATUM >= '2020-09-01' and
			ZULASSUNG_DATUM < '2020-10-01' and
				b.is_storno = false
				b.kfzRuecknahmeDatum is null and
				b.fakturaStornoDatum is null and
				b.bestellungStornoDatum is null
			group by ID_HAENDLER_ALS_ZULASSUNG*/

		/*
		HibernateQuery<BCcgdForecastHaendlerIstOTO> query = createDetachedQueryFrom(b);

		var query2 = query.select(Projections.constructor(
				BCcgdForecastHaendlerIstOTO.class,
				b.idHaendlerAlsZulassung,
				b.count()))
				.where(b.zulassungDatum.after(endOfPrevioseMount)
						.and(b.zulassungDatum.before(startOfNextMount))
						.and(b.storniert.isFalse())
						.and(b.kfzRuecknahmeDatum.isNull())
						.and(b.fakturaStornoDatum.isNull())
						.and(b.bestellungStornoDatum.isNull())
						.and(b.idHaendlerAlsZulassung.isNotNull())
				)
				.groupBy(b.idHaendlerAlsZulassung);
		 */

		var result2 = findAll(query2);

		return result2;
	}

	@Override
	public List<BCcgdForecastErfassungDistriktLimitItemOTO> getRFLimitsForErfassung(int aJahr, int aMonat, Long aIdDistrikt) {
		/*
select m.ID_MODELL_SET, v.ID_VERTRIEB_KANAL,l.ID_DISTRIKT,l.ID_REGION, WERT from RF_LIMIT l
inner join VERTRIEB_KANAL_MODELL_SET vk on vk.ID_VERTRIEB_KANAL_MODELL_SET=l.ID_VERTRIEB_KANAL_MODELL_SET
inner join VERTRIEB_KANAL v on v.ID_VERTRIEB_KANAL=vk.ID_VERTRIEB_KANAL
inner join MODELL_SET m on m.ID_MODELL_SET=vk.ID_MODELL_SET
where JAHR=2021 and MONAT=4
and ((l.ID_DISTRIKT is null and l.ID_REGION is null)
or (l.ID_REGION=(select ID_REGION from DISTRIKT where ID_DISTRIKT=1) and l.ID_DISTRIKT is null)
or (l.ID_DISTRIKT={aIdDistrikt}})
)
)*/

		var l = BCcgRFLimitEOMetadata.rFLimit;
		var vk = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var v = BCcgVertriebKanalEOMetadata.vertriebKanal;
		var m = BCcgModellSetEOMetadata.modellSet;
		var d = BCcgDistriktEOMetadata.distrikt;

		HibernateQuery<BCcgdForecastErfassungDistriktLimitItemOTO> query = createDetachedQueryFrom(l);

		var queryDetachedDistrikt = createDetachedQuery();
		var queryDistrikt = queryDetachedDistrikt.from(d).where(d.idDistrikt.eq(aIdDistrikt)).select(d.idRegion);

		var q = query.from(l)
				.innerJoin(vk).on(l.idVertriebKanalModelSet.eq(vk.idVertriebKanalModellSet))
				.innerJoin(v).on(vk.idVertriebKanal.eq(v.idVertriebKanal))
				.innerJoin(m).on(vk.idModellSet.eq(m.id))
				.select(Projections.constructor(
						BCcgdForecastErfassungDistriktLimitItemOTO.class,
						l.idDistrikt,
						m.id,
						l.idRegion,
						v.idVertriebKanal,
						l.wert
						))
				.where(v.jahr.eq(aJahr).and(v.monat.eq(aMonat))
						.and((l.idDistrikt.isNull().and(l.idRegion.isNull()))
								.or(l.idRegion.in(queryDistrikt).and(l.idDistrikt.isNull()))
								.or(l.idDistrikt.eq(aIdDistrikt))
						))
				.orderBy(m.id.asc(), v.idVertriebKanal.asc(), l.idDistrikt.asc(), l.idRegion.asc());

		var qResult = findAll(q);

		return qResult;
	}

	@Override
	public List<BCcgdForecastHaendlerModellSetIstOTO> getHaendlerModellSetIstList(int aJahr, int aMonat) {
		Date endOfPrevioseMount = getEndOfPrevioseMount(aJahr, aMonat);
		Date startOfNextMount = getStartOfNextMount(aJahr, aMonat);
		BCcModellSetEO modellSetOthers = getOtherModellSetForYear(aJahr);

		Long modellSetOthersId = 0L;

		if (modellSetOthers != null) {
			modellSetOthersId = modellSetOthers.getId();
		}

		var b = BCcgBestellungEOMetadata.bestellung;
		var a = BCcgVModellSetDefinitionEOMetadata.vModellSetDefinition;
		var hihg = BCcgRFIstHaendlerGruppeEOMetadata.rFIstHaendlerGruppe;

		HibernateQuery<BCcgdForecastHaendlerModellSetIstOTO> query = createDetachedQueryFrom(b);

		/*
		select coalesce(hihg.ID_HAENDLER_HAUPT, b.ID_HAENDLER_ALS_ZULASSUNG) as ID_MAIN_HANDLER,
			coalesce(a.ID_MODELL_SET, 67) as ID_MODELL_SET,
			count(distinct b.FGN) as Amount
		from BESTELLUNG b
		left join V_MODELL_SET_DEFINITION a on (a.JAHR = 2021 and
				a.NUTZUNG_TYP = 'RF' and
				b.MODELL_NAME = a.MODELL_NAME and
				b.MODELL_GRUPPE_NAME = a.MODELL_GRUPPE_NAME)
		left join RF_IST_HAENDLER_GRUPPE hihg on (hihg.ID_HAENDLER_NEBEN = b.ID_HAENDLER_ALS_ZULASSUNG and hihg.JAHR = 2021)
		where
				coalesce(hihg.ID_HAENDLER_HAUPT, b.ID_HAENDLER_ALS_ZULASSUNG) = 12237 and
				b.ZULASSUNG_ERFASSUNG_DATUM  > '2021-07-31' and
				b.ZULASSUNG_ERFASSUNG_DATUM < '2021-09-01' and
				b.IST_STORNIERT = 0 and
				b.KFZ_RUECKNAHME_DATUM is null and
				b.FAKTURA_STORNO_DATUM is null and
				b.BESTELLUNG_STORNO_DATUM is null
		group by coalesce(hihg.ID_HAENDLER_HAUPT, b.ID_HAENDLER_ALS_ZULASSUNG),	coalesce(a.ID_MODELL_SET, 67)
		*/

		var query2 = query
				.leftJoin(a)
				.on(a.jahr.eq(aJahr)
						.and(a.nutzungType.eq(BCnModellSetGruppe.RF.getItemCode()))
						.and(b.modellName.eq(a.modelName))
						.and(b.modellGruppeName.eq(a.modelGruppeName))
				)
				.leftJoin(hihg)
				.on(b.idHaendlerAlsZulassung.eq(hihg.idHaendlerNeben).and(hihg.jahr.eq(aJahr)))
				.select(Projections.constructor(
						BCcgdForecastHaendlerModellSetIstOTO.class,
						hihg.idHaendlerHaupt.coalesce(b.idHaendlerAlsZulassung),
						a.IdModellSet.coalesce(modellSetOthersId),
						b.count()))
				.where(b.zulassungErfassungDatum.after(endOfPrevioseMount)
						.and(b.zulassungErfassungDatum.before(startOfNextMount))
						.and(b.storniert.isFalse())
						.and(b.kfzRuecknahmeDatum.isNull())
						.and(b.fakturaStornoDatum.isNull())
						.and(b.bestellungStornoDatum.isNull())
						.and(b.idHaendlerAlsZulassung.isNotNull())
				)
				.groupBy(hihg.idHaendlerHaupt.coalesce(b.idHaendlerAlsZulassung), a.IdModellSet);

		/*
		select b.ID_HAENDLER_ALS_ZULASSUNG,
			coalesce(a.ID_MODELL_SET, 67) as ID_MODELL_SET,
			count(distinct b.FGN) as Amount
		from BESTELLUNG b
		left join V_MODELL_SET_DEFINITION a on (a.JAHR = <2020> and
				a.NUTZUNG_TYP = <'LW'> and
				b.MODELL_NAME = a.MODELL_NAME and
				b.MODELL_GRUPPE_NAME = a.MODELL_GRUPPE_NAME)
		where
				b.ZULASSUNG_DATUM >= <'2020-09-01'> and
				b.ZULASSUNG_DATUM <  <'2020-10-01'> and
				b.is_storno = false
				b.kfzRuecknahmeDatum is null and
				b.fakturaStornoDatum is null and
				b.bestellungStornoDatum is null
		group by b.ID_HAENDLER_ALS_ZULASSUNG,	coalesce(a.ID_MODELL_SET, 67)
		order by b.ID_HAENDLER_ALS_ZULASSUNG
		*/
		/*
		var query2 = query
				.leftJoin(a)
				.on(a.jahr.eq(aJahr)
						.and(a.nutzungType.eq(BCnModellSetGruppe.RF.getItemCode()))
						.and(b.modellName.eq(a.modelName))
						.and(b.modellGruppeName.eq(a.modelGruppeName))
				)
				.select(Projections.constructor(
						BCcgdForecastHaendlerModellSetIstOTO.class,
						b.idHaendlerAlsZulassung,
						a.IdModellSet.coalesce(modellSetOthersId),
						b.count()))
				.where(b.zulassungDatum.after(endOfPrevioseMount)
						.and(b.zulassungDatum.before(startOfNextMount))
						.and(b.storniert.isFalse())
						.and(b.kfzRuecknahmeDatum.isNull())
						.and(b.fakturaStornoDatum.isNull())
						.and(b.bestellungStornoDatum.isNull())
						.and(b.idHaendlerAlsZulassung.isNotNull())
				)
				.groupBy(b.idHaendlerAlsZulassung, a.IdModellSet);
		*/

		var result2 = findAll(query2);

		return result2;
	}

	private BCcModellSetEO getOtherModellSetForYear(int aJahr) {
		var ms = BCcgModellSetEOMetadata.modellSet;
		var mg = BCcgModellSetGruppeEOMetadata.modellSetGruppe;
		var msrf = BCcgModellSetRfEOMetadata.modellSetRf;
		HibernateQuery<BCcModellSetEO> query = createDetachedQueryFrom(ms);

		/*
		query.innerJoin(mg)
				.on(msrf.idModellSetGruppe.eq(mg.id)
						.and(mg.nutzungType.eq(BCnModellSetGruppe.RF.getItemCode()))
						.and(mg.jahr.eq(aJahr))
				)
				.where(msrf.istOthers)
				.select(msrf);*/

		query.select(ms)
				.innerJoin(mg)
				.on(ms.idModellSetGruppe.eq(mg.id)
						.and(mg.nutzungType.eq(BCnModellSetGruppe.RF.getItemCode()))
						.and(mg.jahr.eq(aJahr)))
				.leftJoin(msrf)
				.on(ms.id.eq(msrf.idModellSet))
				.where(msrf.istOthers.eq(true));

		var result = findUniqueByQuery(query, false);

		return result;
	}

	private Date getEndOfPrevioseMount(int aJahr, int aMonat) {
		Calendar cal = Calendar.getInstance();
		cal.set(aJahr, aMonat - 2, 1, 0, 0, 0);

		Date endOfPrevioseMounth = BCsHMDDateUtils.getDateEndOfMonth(cal.getTime());

		return endOfPrevioseMounth;
	}

	private Date getStartOfNextMount(int aJahr, int aMonat) {
		Calendar cal = Calendar.getInstance();
		cal.set(aJahr, aMonat, 1, 0, 0, 0);
		Date startOfNextMount = BCsHMDDateUtils.getDateStartOfMonth(cal.getTime());
		return startOfNextMount;
	}

	@Override
	public BCcRFLimitEO getRFLimit(int aJahr, int aMonat, Long aIdRegion, Long aIdDistrikt, Long aIdVertribKanalModelSetId) {
		var limit = BCcgRFLimitEOMetadata.rFLimit;
		HibernateQuery<BCcRFLimitEO> query = createDetachedQuery();
		//query.from(limit)
		//				.where((limit.idRegion.isNull().or(limit.idRegion.eq(aIdRegion)))
		//				.and(limit.idDistrikt.isNull().or(limit.idDistrikt.eq(aIdDistrikt)))
		//				.and(limit.idVertriebKanalModelSet.isNull().or(limit.idVertriebKanalModelSet.eq(aIdVertribKanalModelSetId)))
		//				);
		var vms = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var vk = BCcgVertriebKanalEOMetadata.vertriebKanal;

		query.from(limit)
				.innerJoin(vms).on(limit.idVertriebKanalModelSet.eq(vms.idVertriebKanalModellSet))
				.innerJoin(vk).on(vms.idVertriebKanal.eq(vk.idVertriebKanal))
				.where(vk.jahr.eq(aJahr).and(vk.monat.eq(aMonat))

				);
		if (aIdRegion == null)
			query.where(limit.idRegion.isNull());
		else
			query.where(limit.idRegion.isNotNull().and(limit.idRegion.eq(aIdRegion)));

		if (aIdDistrikt == null)
			query.where(limit.idDistrikt.isNull());
		else
			query.where(limit.idDistrikt.isNotNull().and(limit.idDistrikt.eq(aIdDistrikt)));

		if (aIdVertribKanalModelSetId == null)
			query.where(limit.idVertriebKanalModelSet.isNull());
		else
			query.where(limit.idVertriebKanalModelSet.isNotNull().and(limit.idVertriebKanalModelSet.eq(aIdVertribKanalModelSetId)));
////.and()
//						.and(limit.idRegion.isNull().or(limit.idRegion.eq(aIdRegion)))
//						.and(limit.idDistrikt.isNull().or(limit.idDistrikt.eq(aIdDistrikt)))
//						.and(limit.idVertriebKanalModelSet.isNull().or(limit.idVertriebKanalModelSet.eq(aIdVertribKanalModelSetId)))
		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public BCcRFLimitEO insertRFLimit(BCcRFLimitEO aRFLimitEO) {
		return insertData(aRFLimitEO, true);
	}

	@Override
	public void updateRFLimit(BCcRFLimitEO aRFLimitZielEO) {
		updateData(aRFLimitZielEO);
	}

	@Override
	public void deleteRFLimit(BCcRFLimitEO aRFLimitEO) {

		deleteData(aRFLimitEO);
	}

	@Override
	public BCcDistriktMVZEO insertDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO) {
		return insertData(aDistriktMVZEO, true);
	}

	@Override
	public void updateDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO) {
		updateData(aDistriktMVZEO);
	}

	@Override
	public void deleteDistriktMVZ(BCcDistriktMVZEO aDistriktMVZEO) {

		deleteData(aDistriktMVZEO);
	}

	@Override
	public BCcDokumentEO getTemplateByProgramCode(String aProgramCode) {

		var reportSchablone = BCcgReportSchabloneEOMetadata.reportSchablone;
		var doc = BCcgDokumentEOMetadata.dokument;
		HibernateQuery<BCcDokumentEO> query = createDetachedQuery();
		query.from(doc)
				.innerJoin(reportSchablone).on(doc.idDokument.eq(reportSchablone.dokument.idDokument))
				.where(reportSchablone.programCode.eq(BCnReportSchabloneProgramCode.findItem(aProgramCode)));
		var result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public List<BCcRFLimitEO> getRFLimitList(int aJahr, int aMonat) {
		var limit = BCcgRFLimitEOMetadata.rFLimit;
		var vms = BCcgVertriebKanalModellSetEOMetadata.vertriebKanalModellSet;
		var vk = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcRFLimitEO> query = createDetachedQuery();

		query.from(limit)
				.innerJoin(vms).on(limit.idVertriebKanalModelSet.eq(vms.idVertriebKanalModellSet))
				.innerJoin(vk).on(vms.idVertriebKanal.eq(vk.idVertriebKanal))
				.where(vk.jahr.eq(aJahr).and(vk.monat.eq(aMonat)));

		var result = findAll(query);

		return result;
	}

	//List<BCcRFDistriktMVZEO> getRFDistriktMVZList(int aJahr, int aMonat);
	@Override
	public BCcDistriktMVZEO getRFDistriktMVZ(Long aDistrikt, int aJahr, BCnMonat aMonat) {
		var distriktMvz = BCcgDistriktMVZEOMetadata.distriktMVZ;
		HibernateQuery<BCcDistriktMVZEO> query = createDetachedQuery();

		query.from(distriktMvz)
				.where(distriktMvz.idDistrikt.eq(aDistrikt).and(distriktMvz.jahr.eq(aJahr).and(distriktMvz.monat.eq(aMonat.getIdMonat()))));

		var result = findUniqueByQuery(query, false);

		return result;
	}

	@Override
	public List<BCcModellSetEO> getModelSetByNutzungTyp(String aNutzungTyp) {

		var ms = BCcgModellSetEOMetadata.modellSet;
		var msg = BCcgModellSetGruppeEOMetadata.modellSetGruppe;
		HibernateQuery<BCcModellSetEO> query = createDetachedQuery();
		query.from(ms)
				.innerJoin(msg).on(ms.idModellSetGruppe.eq(msg.id))
				.where(msg.nutzungType.eq(aNutzungTyp));

		var result = findAll(query);
		return result;

	}

	@Override
	public Boolean getExistVetriebKanaleForYearMonat(Integer aJahr, Integer aMonat) {
		var v = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQuery();

		query.from(v)
				.where(v.jahr.eq(aJahr));

		if (aMonat != null) {
			query.where(v.monat.eq(aMonat));
		}

		var result = getCount(query);

		return (result > 0);
	}

	@Override
	public Boolean getExistForecastWertForYearMonat(Integer aJahr, Integer aMonat) {
		var s = BCcgRFStichtagEOMetadata.rFStichtag;
		var w = BCcgRFForecastWertEOMetadata.rFForecastWert;
		HibernateQuery<BCcRFStichtagEO> query = createDetachedQuery();

		query.from(s)
				.innerJoin(w).on(s.idRFStichtag.eq(w.idRFStichtag))
				.where(s.jahr.eq(aJahr));

		if (aMonat != null) {
			query.where(s.monat.eq(aMonat));
		}

		var result = getCount(query);

		return (result > 0);
	}

	@Override
	public BCcRFForecastWertEO getRFForecastWert(Long aId) {
		return resolveData(BCcRFForecastWertEO.class, aId, LockMode.NONE);
	}

	@Override
	public BCcRFForecastWertEO insertRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO) {
		return insertData(aRFForecastWertEO, true);
	}

	@Override
	public void updateRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO) {
		updateData(aRFForecastWertEO);
	}

	@Override
	public void deleteRFForecastWert(BCcRFForecastWertEO aRFForecastWertEO) {
		deleteData(aRFForecastWertEO);
	}

	@Override
	public BCcVertriebKanalEO getLastVertibalKanal() {
		//var lz = BCcgRFLimitEOMetadata.rFLimit;
		var vk = BCcgVertriebKanalEOMetadata.vertriebKanal;
		HibernateQuery<BCcVertriebKanalEO> query = createDetachedQueryFrom(vk);

		//query.orderBy(lz.idRFLimit.desc()).limit(1L);
		query.orderBy(vk.jahr.desc(), vk.monat.desc()).limit(1L);

		var result = findUniqueByQuery(query, false);

		return result;
	}
}

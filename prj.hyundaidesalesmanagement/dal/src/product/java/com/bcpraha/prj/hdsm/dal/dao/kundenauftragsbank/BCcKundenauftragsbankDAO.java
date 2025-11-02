package com.bcpraha.prj.hdsm.dal.dao.kundenauftragsbank;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.*;
import org.apache.commons.lang3.time.DateUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCcHaendlerForGridCriteriaBuilder;
import com.bcpraha.prj.hdsm.dal.eo.kundenauftragsbank.BCcKundenauftragsbankEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankDAO}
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
 * @date 01.11.2022 9:13
 */
@Repository
public class BCcKundenauftragsbankDAO extends BCcCommonDAO implements BCiKundenauftragsbankDAO {

	@Override
	public Date getKundenauftragsbankMinDate() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKundenauftragsbankEO.class, "modellSet");
		criteria.setProjection(Projections.min(BCcgEOMetadata.KUNDENAUFTRAGSBANK_EO.CREATE_DATE));

		Date result = findUniqueResult(criteria, false);
		return result;
	}

	private BCcKundenauftragsbankFahrzeugeForGridCriteriaBuilder createGridCriteriaBuilder() {
		return new BCcKundenauftragsbankFahrzeugeForGridCriteriaBuilder();
	}

	@Override
	public List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> getKundenauftragsbankFahrzeugeItemList(BCiDataFilterITO<?> aDataFilter, BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj,boolean aForExport) {

		var criteriaBuilder = createGridCriteriaBuilder();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdKundenauftragsbankFahrzeugeBrowseViewItemOTO.class));

		createFilters(criteria, aFilterObj);

		List<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> list;

		if(!aForExport)
		 list = findByCriteria(criteria, aDataFilter);
		else
			list = findAll(criteria);

		return list;
	}


	private void createFilters(DetachedCriteria aCriteria, BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj) {
		var pureDate = DateUtils.truncate(aFilterObj.getStatusDatum(), Calendar.DAY_OF_MONTH);

		aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.STATUS_DATUM, pureDate));

		if (aFilterObj.getIdDistrikt()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ID_DISTRIKT, aFilterObj.getIdDistrikt()));

		if (aFilterObj.getIdRegion()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ID_REGION, aFilterObj.getIdRegion()));

		if (aFilterObj.getIdHaendler()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ID_HAENDLER, aFilterObj.getIdHaendler()));

		if (aFilterObj.getIdModellSet()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.ID_MODELL_SET, aFilterObj.getIdModellSet()));

		if (aFilterObj.getModellSetWerk()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.MODELL_SET_WERK, aFilterObj.getModellSetWerk()));

		if (aFilterObj.getColumnTyp()!=null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_EO.COLUMN_TYPE, aFilterObj.getColumnTyp()));
	}

	@Override
	public Long getKundenauftragsbankFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj) {

		var criteriaBuilder = createGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		createFilters(criteria, aFilterObj);


		Long count = this.getCount(criteria);
		return count;
	}


	@Override
	public List<BCiKundenauftragsbankItemOTO> getKundenauftragsbankData(Date aDate, Long aIdHaendler,Long aIdRegion, Long aIdDistrikt, boolean aIsHaendlernetzGesamt, boolean aIsFlat) {

		List<BCiKundenauftragsbankItemOTO> resultSet = new ArrayList<>();

		String queryAsString =
				"EXEC UP_GET_KUNDENAUFTRAGSBANK_DATA :date, :idHaendler, :idRegion, :idDistrikt, :haendlernetzGesamt";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("date", aDate);
		query.setParameter("idHaendler", aIdHaendler);
		query.setParameter("idRegion", aIdRegion);
		query.setParameter("idDistrikt", aIdDistrikt);
		query.setParameter("haendlernetzGesamt", aIsHaendlernetzGesamt ? 1 : null);
		List result = query.list();

		if (result.stream().count()==1)
			return null;

		BCnKundenauftragsbankNodeTyp prevNt = BCnKundenauftragsbankNodeTyp.GESAMT;

		for (int i = 0; i < result.size(); i++) {

			BCigdKundenauftragsbankItemOTO oto = new BCcgdKundenauftragsbankItemOTO();
			var obj = (Object[]) result.get(i);
			oto.setIdItem(Long.valueOf(resolveColumnValue(obj[0], Integer.class)));
			oto.setName(resolveColumnValue(obj[1], String.class));

			BCnKundenauftragsbankNodeTyp nt = BCnKundenauftragsbankNodeTyp.findItem(resolveColumnValue(obj[2], String.class));
			oto.setNodeTyp(nt);

			var msw = resolveColumnValue(obj[3], String.class);
			if (msw != null)
				oto.setModellSetWerk(BCnModellSetWerk.findItem(msw));
			else
				oto.setModellSetWerk(null);

			oto.setExpanded(aIdHaendler!=null);

			oto.setNwInProduction(Integer.valueOf(resolveColumnValue(obj[4], Integer.class)));
			oto.setNwImTransit(Integer.valueOf(resolveColumnValue(obj[5], Integer.class)));
			oto.setNwImHmdLager(Integer.valueOf(resolveColumnValue(obj[6], Integer.class)));
			oto.setNwImHaendlerbestandFakturiert(Integer.valueOf(resolveColumnValue(obj[7], Integer.class)));
			oto.setNwImHaendlerbestandFakturiertBestaetigt(Integer.valueOf(resolveColumnValue(obj[8], Integer.class)));
			oto.setVfwImHaendlerbestand(Integer.valueOf(resolveColumnValue(obj[9], Integer.class)));

			var isLeaf = false;
			if (nt.equals(BCnKundenauftragsbankNodeTyp.HAENDLER))
			{
				if (oto.getNwInProduction()+oto.getNwImTransit()+oto.getNwImHmdLager()+oto.getNwImHaendlerbestandFakturiert() + oto.getNwImHaendlerbestandFakturiertBestaetigt() + oto.getVfwImHaendlerbestand() == 0)
				{
					isLeaf = true;
				}
			}
			else if (nt.equals(BCnKundenauftragsbankNodeTyp.MODEL) || nt.equals(BCnKundenauftragsbankNodeTyp.GROUP_MODEL))
			{
				isLeaf = true;
			}

			oto.setLeaf(isLeaf);

			var ezZielMonat1 = resolveColumnValue(obj[10], Integer.class);
			var ezZielMonat2 = resolveColumnValue(obj[11], Integer.class);
			var ezZielMonat3 = resolveColumnValue(obj[12], Integer.class);

			oto.setEzZielMonat1(ezZielMonat1!=null ? Integer.valueOf(ezZielMonat1) : null);
			oto.setEzZielMonat2(ezZielMonat2!=null ? Integer.valueOf(ezZielMonat2) : null);
			oto.setEzZielMonat3(ezZielMonat3!=null ? Integer.valueOf(ezZielMonat3) : null);

			var ziel = obj[13];

			if (ziel!=null) {
				var endkundenzulassungsziel = ((BigDecimal) ziel).doubleValue();
				oto.setEndkundenzulassungsziel(endkundenzulassungsziel);
			}
			else
				oto.setEndkundenzulassungsziel(null);

			var kundenauftragsbankTotal = resolveColumnValue(obj[14], Integer.class);
			oto.setKundenauftragsbankTotal(kundenauftragsbankTotal!=null ? Integer.valueOf(kundenauftragsbankTotal) : null);

			var kundenauftragsbestand = resolveColumnValue(obj[15], Integer.class);
			oto.setKundenauftragsbestand(kundenauftragsbestand!=null ? Integer.valueOf(kundenauftragsbestand) : null);

			var k = obj[16];

			if (k!=null) {
				var kundenauftragsreichweite = ((BigDecimal)k).doubleValue();
				oto.setKundenauftragsreichweite(kundenauftragsreichweite);
			}
			else
				oto.setKundenauftragsreichweite(null);

			Integer val = resolveColumnValue(obj[17], Integer.class);
			oto.setIdDistrikt(val!=null ? Long.valueOf(val) : null);

			val = resolveColumnValue(obj[18], Integer.class);
			oto.setIdRegion(val!=null ? Long.valueOf(val) : null);

			val = resolveColumnValue(obj[19], Integer.class);
			oto.setIdModellSet(val!=null ? Long.valueOf(val) : null);

			val = resolveColumnValue(obj[20], Integer.class);
			oto.setIdHaendler(val!=null ? Long.valueOf(val) : null);

			oto.setRegion(resolveColumnValue(obj[21], String.class));
			oto.setDistrikt(resolveColumnValue(obj[22], String.class));
			oto.setHaendler(resolveColumnValue(obj[23], String.class));
			oto.setModellset(resolveColumnValue(obj[24], String.class));

			oto.setChildren(new ArrayList<>());

			if (aIsFlat)
			{
				resultSet.add(oto);
			}
			else {
				if (aIdHaendler == null) {

					switch (nt) {
					case GESAMT:
						resultSet.add(oto);
						oto.setExpanded(true);

						prevNt = nt;
						break;
					case GROUP_MODEL:

						if (prevNt.equals(BCnKundenauftragsbankNodeTyp.GESAMT)) {
							resultSet.get(0).getChildren().add(oto);
						}
						else if (prevNt.equals(BCnKundenauftragsbankNodeTyp.REGION)) {
							addToLastChildren(resultSet, 2, oto);
						}
						else if (prevNt.equals(BCnKundenauftragsbankNodeTyp.DISTRIKT)) {
							addToLastChildren(resultSet, 3, oto);
						}

						break;
					case REGION:
						resultSet.get(0).getChildren().add(oto);

						prevNt = nt;
						break;
					case DISTRIKT:

						addToLastChildren(resultSet, 2, oto);

						prevNt = nt;
						break;
					case HAENDLER:
						addToLastChildren(resultSet, 3, oto);
						break;
					case MODEL:
						addToLastChildren(resultSet, 4, oto);

						break;
					}
				}
				else {
					switch (nt) {
					case HAENDLER:
						resultSet.add(oto);
						break;
					case MODEL:
						resultSet.get(0).getChildren().add(oto);
						break;
					}
				}
			}
		}

		return resultSet;
	}

	private void addToLastChildren(List<BCiKundenauftragsbankItemOTO> aResultSet, int aLevel, BCigdKundenauftragsbankItemOTO aOto) {

		List<BCiKundenauftragsbankItemOTO> node = aResultSet;

		for (int i = 1; i <= aLevel; i++) {
			node = node.get(node.size()-1).getChildren();
		}

		node.add(aOto);
	}

	private void generateKundenauftragsbankFahrzeugeData(){
		String queryAsString = "EXEC UP_GENERATE_KUNDENAUFTRAGSBANK_ALL_DATA :date";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		var date = Calendar.getInstance().getTime();
		query.setParameter("date", date);
		query.executeUpdate();
	}

	@Override
	public List<BCiKundenauftragsbankFahrzeugeItemOTO> getKundenauftragsbankFahrzeugeData(){
		this.generateKundenauftragsbankFahrzeugeData();
		List<BCiKundenauftragsbankFahrzeugeItemOTO> resultSet = new ArrayList<>();

		String queryAsString = "EXEC UP_GET_KUNDENAUFTRAGSBANK_FAHRZEUG_DATA";

		Query query = this.currentSession().createSQLQuery(queryAsString);

		List queryResult = query.list();

		for (int i = 0; i < queryResult.size(); i++) {
			BCigdKundenauftragsbankFahrzeugeItemOTO result = new BCcgdKundenauftragsbankFahrzeugeItemOTO();
			var row = (Object[])queryResult.get(i);
            int index = 0;
			//result.setColumnType(resolveColumnValue(row[0],String.class));
			result.setColumnName(resolveColumnValue(row[index++],String.class));
			result.setHauptHaendlerNummer(resolveColumnValue(row[index++],String.class));
			result.setRegionName(resolveColumnValue(row[index++],String.class));
			result.setDistrictCode(resolveColumnValue(row[index++],String.class));
			result.setFGN(resolveColumnValue(row[index++],String.class));
			result.setHaendlerNummer(resolveColumnValue(row[index++],String.class));
			result.setHaendlerName(resolveColumnValue(row[index++],String.class));
			result.setBestellungNummer(resolveColumnValue(row[index++],String.class));
			result.setFSCCode(resolveColumnValue(row[index++],String.class));
			result.setModellName(resolveColumnValue(row[index++],String.class));
			result.setModellBezeichnung(resolveColumnValue(row[index++],String.class));
			result.setModelSetWork(resolveColumnValue(row[index++],String.class));
			result.setFarbeNameAussen(resolveColumnValue(row[index++],String.class));
			result.setEndkundeName(resolveColumnValue(row[index++],String.class));
			result.setKundenvertragdatum(resolveColumnValue(row[index++],Date.class));
			result.setKundenvertragArt(resolveColumnValue(row[index++],String.class));
			result.setHaendlerNummerAlsZulassung(resolveColumnValue(row[index++],String.class));
			result.setPlanZulassungdatum(resolveColumnValue(row[index++],Date.class));
			result.setStatus(resolveColumnValue(row[index++],String.class));
			result.setVerkaufstypName(resolveColumnValue(row[index++],String.class));
			result.setFakturaDatum(resolveColumnValue(row[index++],Date.class));
			result.setAnkunftHaendlerDatum(resolveColumnValue(row[index++],Date.class));
			result.setStandtageSeitFaktura(resolveColumnValue(row[index++],Integer.class));

			result.setZulassungDatum(resolveColumnValue(row[index++],Date.class));
			result.setZulassungErfasstAm(resolveColumnValue(row[index++],Date.class));
			result.setStandtageSeitLieferung(resolveColumnValue(row[index++],Integer.class));

			resultSet.add(result);
		}

		return resultSet;
	}


}

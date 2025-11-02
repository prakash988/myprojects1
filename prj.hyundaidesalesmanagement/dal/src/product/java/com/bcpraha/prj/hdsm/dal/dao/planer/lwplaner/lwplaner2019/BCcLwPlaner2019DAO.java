package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2019;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.localDateAsDate;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCcgdLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2019EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2020EO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcLwPlaner2019DAO}
 * </p>
 * <p>
 * Description: LW Planer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak, Stefan Felber
 * @date 2/8/19 3:51 PM
 */
@Repository
public class BCcLwPlaner2019DAO extends BCcCommonDAO implements BCiLwPlaner2019DAO {

	@Override
	public List<BCcModellSetLwEO> getPlanerModellSetListForYear(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetLwEO.class, "modellSet");
		criteria.createAlias(resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE), "msg");
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR), aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.MODELL_SET_LW_EO.SORTING_INDEX));
		return findAll(criteria);
	}

	@SuppressWarnings("Duplicates")
	@Deprecated
	@Override
	public List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler) {

		List<BCiPlanerBestellungOTO> result = new ArrayList<>();

		Date minBestellungDatum = localDateAsDate(LocalDate.parse("2018-04-12"));
		Date minDate = localDateAsDate(LocalDate.parse(aJahr + "-01-01"));
		Date maxDate = localDateAsDate(LocalDate.parse((aJahr + 1) + "-01-01"));

		String queryAsString =
				"select DISTINCT(b.id), ms.id, ms.datumVon, ms.datumBis, ms.maxAlterInTagen, mm.modellName, b.fscCode, b.fgn, "
				+ "b.produktionDatum, b.zulassungDatum, b.zulassungErfassungDatum, b.modellBezeichnung, b.bestellungNummer, b.bestellungDatum, "
				+ "b.fakturaDatum, h.nummer, msgr.karenzzeitInTagen, b.bestellungStornoDatum, b.fakturaStornoDatum, b.kfzRuecknahmeDatum, "
				+ "b.kundenvertragDatum "
				+ "from BCcModellMatrixEO mm "
				+ "inner join BCcModellInModellSetEO mims on mm.modellName = mims.modellName "
				+ "inner join BCcModellGruppeInModellSetEO mgims on (mm.modellGruppeName = mgims.modellGruppeName and mims.modellGruppeEO = mgims)"
				+ "inner join BCcModellSetLwEO ms on mgims.idModellSet = ms.id "
				+ "inner join BCcModellSetGruppeEO msgr on ms.idModellSetGruppe = msgr.id "
				+ "inner join BCcBestellungEO b on mm.fscCode = b.fscCode "
				+ "inner join BCcHaendlerEO h on h.id = coalesce(b.idHaendlerAlsFaktura, b.idHaendlerAlsBestellung) "
				+ "where coalesce(b.idHaendlerAlsFaktura, b.idHaendlerAlsBestellung) in (:haendlerList) "
				+ " and msgr.jahr = :jahr "
				+ " and (b.bestellungDatum >= :minBestellungDatum or b.fakturaDatum is not null or b.produktionDatum is not null)"
				+ " and b.bestellungDatum < :maxBestellungDatum "
				+ " and (b.zulassungDatum is null or DATEADD(DAY, - 1 + msgr.karenzzeitInTagen, b.zulassungDatum) >= :minZulassungDatum) "
				+ " and b.bestellungStornoDatum is null "
				+ "order by b.bestellungDatum ASC, b.produktionDatum ASC, b.bestellungNummer ASC";

		Query<Object[]> query = this.currentSession().createQuery(queryAsString, Object[].class);
		query.setParameter("jahr", aJahr);
		query.setParameter("haendlerList", aIdHaendler);
		query.setParameter("minBestellungDatum", minBestellungDatum);
		query.setParameter("maxBestellungDatum", maxDate);
		query.setParameter("minZulassungDatum", minDate);
		List<Object[]> resultSet = query.list();

		resultSet.forEach(haendlerBestellung -> {
			BCigdPlanerBestellungOTO planerBestellungOTO = new BCcgdPlanerBestellungOTO();
			planerBestellungOTO.setIdBestellung(resolveColumnValue(haendlerBestellung[0], Long.class));
			planerBestellungOTO.setIdModellSet(resolveColumnValue(haendlerBestellung[1], Long.class));
			planerBestellungOTO.setModellSetDatumVon(resolveColumnValue(haendlerBestellung[2], Date.class));
			planerBestellungOTO.setModellSetDatumBis(resolveColumnValue(haendlerBestellung[3], Date.class));
			planerBestellungOTO.setModellSetMaxAlterInTagen(resolveColumnValue(haendlerBestellung[4], Integer.class));
			planerBestellungOTO.setModellName(resolveColumnValue(haendlerBestellung[5], String.class));
			planerBestellungOTO.setFscCode(resolveColumnValue(haendlerBestellung[6], String.class));
			planerBestellungOTO.setFgn(resolveColumnValue(haendlerBestellung[7], String.class));
			planerBestellungOTO.setProduktionDatum(resolveColumnValue(haendlerBestellung[8], Date.class));
			planerBestellungOTO.setZulassungDatum(resolveColumnValue(haendlerBestellung[9], Date.class));
			planerBestellungOTO.setZulassungErfassungDatum(resolveColumnValue(haendlerBestellung[10], Date.class));
			planerBestellungOTO.setModellBezeichnung(resolveColumnValue(haendlerBestellung[11], String.class));
			planerBestellungOTO.setBestellungNummer(resolveColumnValue(haendlerBestellung[12], String.class));
			planerBestellungOTO.setBestellungDatum(resolveColumnValue(haendlerBestellung[13], Date.class));
			planerBestellungOTO.setFakturaDatum(resolveColumnValue(haendlerBestellung[14], Date.class));
			planerBestellungOTO.setHaendlerNummer(resolveColumnValue(haendlerBestellung[15], String.class));
			planerBestellungOTO.setKarenzzeitInTagen(resolveColumnValue(haendlerBestellung[16], Integer.class));
			planerBestellungOTO.setBestellungStornoDatum(resolveColumnValue(haendlerBestellung[17], Date.class));
			planerBestellungOTO.setFakturaStornoDatum(resolveColumnValue(haendlerBestellung[18], Date.class));
			planerBestellungOTO.setKfzRuecknahmeDatum(resolveColumnValue(haendlerBestellung[19], Date.class));
			planerBestellungOTO.setKundenvertragDatum(resolveColumnValue(haendlerBestellung[20], Date.class));
			result.add(planerBestellungOTO);
		});

		return result;
	}

	@Override
	public List<BCcVLwBestellung2019EO> getBestellungListForAllModellSets(Long aIdHauptHaendler) {

		/* @formatter:off */
		String hql = "from " + BCcgEOMetadata.V_LW_BESTELLUNG2019_EO.ENTITY
				+ " where " + BCcgEOMetadata.V_LW_BESTELLUNG2019_EO.ID_HAENDLER_ALS_HAUPT + " = :IdHaendlerAlsHaupt"
				+ " order by " + BCcgEOMetadata.V_LW_BESTELLUNG2019_EO.ID_MODELL_SET + ", "
				+ BCcgEOMetadata.V_LW_BESTELLUNG2019_EO.DATUM_VON + ", "
				+ BCcgEOMetadata.V_LW_BESTELLUNG2019_EO.DATUM_BIS;

		Query query = this.currentSession().createQuery(hql);
		query.setParameter("IdHaendlerAlsHaupt", aIdHauptHaendler);
		List<BCcVLwBestellung2019EO> result = query.getResultList();
		return result;
	}

}

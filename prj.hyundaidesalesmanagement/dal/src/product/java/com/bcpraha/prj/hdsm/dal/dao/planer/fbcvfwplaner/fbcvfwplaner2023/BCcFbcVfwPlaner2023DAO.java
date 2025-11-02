package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.fbcvfwplaner2023;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.localDateAsDate;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner.BCcAbstractFbcVfwPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVFbcVfwBestellung2023EO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.planer.fbcvfwplaner.BCcVBdFbcVfwPlanerEO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlaner2023DAO}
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
 * @date 06.01.2022 9:14
 */
@Repository
public class BCcFbcVfwPlaner2023DAO extends BCcAbstractFbcVfwPlanerDAO implements BCiFbcVfwPlaner2023DAO {

	@SuppressWarnings("Duplicates")
	@Override
	public List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler) {

		List<BCiPlanerBestellungOTO> result = new ArrayList<>();

		Date minDate = localDateAsDate(LocalDate.parse(aJahr + "-01-01"));
		Date maxDate = localDateAsDate(LocalDate.parse((aJahr + 1) + "-01-01"));

		String queryAsString =
				"select DISTINCT(b.id), ms.id, ms.datumVon, ms.datumBis, ms.maxAlterInTagen, mm.modellName, b.fscCode, b.fgn, "
						+ "b.produktionDatum, b.zulassungDatum, b.zulassungErfassungDatum, b.modellBezeichnung, b.bestellungNummer, b.bestellungDatum, "
						+ "b.fakturaDatum, h.nummer, coalesce(ir.vfwMaxHaltedauerInTagen, ms.maxHaltedauerInTagen) , b.endkundeZulassungErfassungDatum, msgr.karenzzeitInTagen, b.bestellungStornoDatum, "
						+ "b.fakturaStornoDatum, b.kfzRuecknahmeDatum, b.kundenvertragDatum "
						+ "from BCcModellMatrixEO mm "
						+ "inner join BCcModellInModellSetEO mims on mm.modellName = mims.modellName "
						+ "inner join BCcModellGruppeInModellSetEO mgims on (mm.modellGruppeName = mgims.modellGruppeName and mims.modellGruppeEO = mgims) "
						+ "inner join BCcModellSetVfwEO ms on mgims.idModellSet = ms.id "
						+ "inner join BCcModellSetGruppeEO msgr on ms.idModellSetGruppe = msgr.id "
						+ "inner join BCcBestellungEO b on mm.fscCode = b.fscCode "
						+ "inner join BCcHaendlerEO h on b.idHaendlerAlsZulassung = h.id "
						+ "left join BCcVPlanerIndividuelleBestellungRegelnEO ir on ir.vPlanerIndividuelleBestellungRegelnPK.idBestellung = b.id "
						+ "where h.id in (:haendlerList) "
						+ " and msgr.jahr = :jahr "
						+ " and msgr.nutzungType = :nutzungTyp " /* HPTASK ladislav.nagy 19.10.2021 0:35  TODOFBC - reusuji existujici tabulku nebo zalozim novou a nebo naopak zmerguji existujici tabulky.
						                                               Ohledne testovani je asi nejrychlejsi zalozit tabulku novou ??? */
						+ " and b.zulassungErfassungDatum < :maxZulassungErfassungDatum "
						+ " and b.zulassungDatum is not null and b.zulassungVerkaufsTypCode in ('A3') "
						+ " and (b.endkundeZulassungErfassungDatum is null or DATEADD(DAY, - 1 + msgr.karenzzeitInTagen, b.endkundeZulassungErfassungDatum) >= :minEndkundeZulassungErfassungDatum) "
						+ " and (b.zulassungErfassungDatum is null or DATEADD(DAY, coalesce(ir.vfwMaxHaltedauerInTagen, ms.maxHaltedauerInTagen) - 1 + msgr.karenzzeitInTagen, b.zulassungErfassungDatum) >= :minZulassungErfassungDatum) "
						//+ " and (b.fakturaDatum is null or DATEADD(DAY, - 1 + msgr.karenzzeitInTagen, b.fakturaDatum) >= :minFakturaDatum) "
						+ " and b.bestellungStornoDatum is null "
						+ " and b.fakturaStornoDatum is null "
						+ " and b.kfzRuecknahmeDatum is null "
						+ " and ((ms.name != 'Santa Fe (Diesel)') or (b.kraftstoffart = 'Diesel')) "    // condition for 2021
						+ "order by b.bestellungDatum ASC, b.produktionDatum ASC, b.bestellungNummer ASC";

		Query<Object[]> query = this.currentSession().createQuery(queryAsString, Object[].class);
		query.setParameter("jahr", aJahr);
		query.setParameter("nutzungTyp", BCnModellSetGruppe.FBC_VFW.getItemCode());
		query.setParameter("haendlerList", aIdHaendler);
		query.setParameter("maxZulassungErfassungDatum", maxDate);
		query.setParameter("minZulassungErfassungDatum", minDate);
		query.setParameter("minEndkundeZulassungErfassungDatum", minDate);
		//query.setParameter("minFakturaDatum", minDate);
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
			planerBestellungOTO.setVfwMaxHaltedauerInTagen(resolveColumnValue(haendlerBestellung[16], Integer.class));
			planerBestellungOTO.setEndkundeZulassungErfassungDatum(resolveColumnValue(haendlerBestellung[17], Date.class));
			planerBestellungOTO.setKarenzzeitInTagen(resolveColumnValue(haendlerBestellung[18], Integer.class));
			planerBestellungOTO.setBestellungStornoDatum(resolveColumnValue(haendlerBestellung[19], Date.class));
			planerBestellungOTO.setFakturaStornoDatum(resolveColumnValue(haendlerBestellung[20], Date.class));
			planerBestellungOTO.setKfzRuecknahmeDatum(resolveColumnValue(haendlerBestellung[21], Date.class));
			planerBestellungOTO.setKundenvertragDatum(resolveColumnValue(haendlerBestellung[22], Date.class));
			result.add(planerBestellungOTO);
		});

		return result;
	}

	@Override
	public List<BCcVFbcVfwBestellung2023EO> getBestellungListForAllModellSets(Long aIdHauptHaendler) {

		/* NPTASK ladislav.nagy 03.05.2020 16:43  Add the following comment somewhere. */
		// The records are sorted according to ID_MODELL_SET. It does not matter order of the ModellSets.
		// The order of the ModellSets for later presentation is given by the order of ModellSetCache objects.

		/* NPTASK ladislav.nagy 03.05.2020 16:45  Do I move the building of HQL to a shared place? It is always similar. */

		/* @formatter:off */
		String hql = "from " + BCcgEOMetadata.V_FBC_VFW_BESTELLUNG2023_EO.ENTITY
				+ " where " + BCcgEOMetadata.V_FBC_VFW_BESTELLUNG2023_EO.ID_HAENDLER_ALS_HAUPT + " = :IdHaendlerAlsHaupt"
				+ " order by " + BCcgEOMetadata.V_FBC_VFW_BESTELLUNG2023_EO.ID_MODELL_SET + ", "
				+ BCcgEOMetadata.V_FBC_VFW_BESTELLUNG2023_EO.DATUM_VON + ", "
				+ BCcgEOMetadata.V_FBC_VFW_BESTELLUNG2023_EO.DATUM_BIS;

		Query query = this.currentSession().createQuery(hql);
		query.setParameter("IdHaendlerAlsHaupt", aIdHauptHaendler);
		List<BCcVFbcVfwBestellung2023EO> result = query.getResultList();
		return result;
	}

	@Override
	public BCcVBdFbcVfwPlanerEO getVBdFbcVfwPlanerEO(Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdFbcVfwPlanerEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_FBC_VFW_PLANER_EO.ID_HAENDLER, aIdHaendler));
		return findUniqueResult(criteria, false);
	}


}


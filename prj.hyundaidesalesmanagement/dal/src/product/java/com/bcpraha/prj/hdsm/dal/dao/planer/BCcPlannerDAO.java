package com.bcpraha.prj.hdsm.dal.dao.planer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCcgdKundenauftragsbankFahrzeugeItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeItemOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCigdKundenauftragsbankFahrzeugeItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerModellBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerModellBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerModellBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwfillialenplaner.BCcModellSetVfwFillialenEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import com.google.common.base.Functions;
import com.google.common.collect.Lists;

/**
 * <p>
 * Title: {@link BCcPlannerDAO}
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
 * @date 18.03.2022 11:08
 */

@Repository
public class BCcPlannerDAO extends BCcCommonDAO implements BCiPlannerDAO {

	@Override
	public List<BCiPlanerBestellungOTO> getBestellungList(Integer aJahr, List<Long> aIdHaendler, BCnModellSetGruppe nutzungType) {

		List<BCiPlanerBestellungOTO> resultSet = new ArrayList<>();

		String queryAsString =
				"EXEC UP_GET_MODELL_MATRIX_BESTELLUNG :haendlerList, :jahr, :nutzung_typ";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("jahr", aJahr);
		query.setParameter("nutzung_typ", nutzungType.getItemCode());
		var haenlderListAsString = String.join(",", Lists.transform(aIdHaendler, Functions.toStringFunction()));
		query.setParameter("haendlerList",haenlderListAsString);
		List result = query.list();

		for(int i=0; i<result.size(); i++){
			BCigdPlanerBestellungOTO planerBestellungOTO = new BCcgdPlanerBestellungOTO();
			var obj = (Object[])result.get(i);
			planerBestellungOTO.setIdBestellung(Long.valueOf(resolveColumnValue(obj[0], Integer.class)));
			planerBestellungOTO.setIdModellSet(Long.valueOf(resolveColumnValue(obj[1], Integer.class)));
			planerBestellungOTO.setModellSetDatumVon(resolveColumnValue(obj[2], Date.class));
			planerBestellungOTO.setModellSetDatumBis(resolveColumnValue(obj[3], Date.class));
			planerBestellungOTO.setModellSetMaxAlterInTagen(resolveColumnValue(obj[4], Integer.class));
			planerBestellungOTO.setModellName(resolveColumnValue(obj[5], String.class));
			planerBestellungOTO.setFscCode(resolveColumnValue(obj[6], String.class));
			planerBestellungOTO.setFgn(resolveColumnValue(obj[7], String.class));
			planerBestellungOTO.setProduktionDatum(resolveColumnValue(obj[8], Date.class));
			planerBestellungOTO.setZulassungDatum(resolveColumnValue(obj[9], Date.class));
			planerBestellungOTO.setZulassungErfassungDatum(resolveColumnValue(obj[10], Date.class));
			planerBestellungOTO.setModellBezeichnung(resolveColumnValue(obj[11], String.class));
			planerBestellungOTO.setBestellungNummer(resolveColumnValue(obj[12], String.class));
			planerBestellungOTO.setBestellungDatum(resolveColumnValue(obj[13], Date.class));
			planerBestellungOTO.setFakturaDatum(resolveColumnValue(obj[14], Date.class));
			planerBestellungOTO.setHaendlerNummer(resolveColumnValue(obj[15], String.class));
			planerBestellungOTO.setVfwMaxHaltedauerInTagen(resolveColumnValue(obj[16], Integer.class));
			planerBestellungOTO.setEndkundeZulassungErfassungDatum(resolveColumnValue(obj[17], Date.class));
			planerBestellungOTO.setKarenzzeitInTagen(resolveColumnValue(obj[18], Integer.class));
			planerBestellungOTO.setBestellungStornoDatum(resolveColumnValue(obj[19], Date.class));
			planerBestellungOTO.setFakturaStornoDatum(resolveColumnValue(obj[20], Date.class));
			planerBestellungOTO.setKfzRuecknahmeDatum(resolveColumnValue(obj[21], Date.class));
			planerBestellungOTO.setKundenvertragDatum(resolveColumnValue(obj[22], Date.class));
			resultSet.add(planerBestellungOTO);
		}

		return resultSet;
	}

	@Override
	public List<BCiPlanerModellBestellungOTO> getBestellungListForAllModellSets(Integer aJahr, Long aIdHaendler, BCnModellSetGruppe nutzungType) {

		List<BCiPlanerModellBestellungOTO> resultSet = new ArrayList<>();

		String queryAsString =
				"EXEC UP_GET_MODELL_BESTELLUNG :idHaendler, :jahr, :nutzung_typ";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("jahr", aJahr);
		query.setParameter("nutzung_typ", nutzungType.getItemCode());
		query.setParameter("idHaendler",aIdHaendler);
		List result = query.list();

		for(int i=0; i<result.size(); i++){
			BCigdPlanerModellBestellungOTO planerModellBestellungOTO = new BCcgdPlanerModellBestellungOTO();
			var obj = (Object[])result.get(i);
			planerModellBestellungOTO.setIdBestellung(Long.valueOf(resolveColumnValue(obj[0], Integer.class)));
			planerModellBestellungOTO.setIdModellSet(Long.valueOf(resolveColumnValue(obj[1], Integer.class)));
			planerModellBestellungOTO.setModellName(resolveColumnValue(obj[2], String.class));
			planerModellBestellungOTO.setModellBezeichnung(resolveColumnValue(obj[3], String.class));
			planerModellBestellungOTO.setFgn(resolveColumnValue(obj[4], String.class));
			planerModellBestellungOTO.setBestellungNummer(resolveColumnValue(obj[5], String.class));
			planerModellBestellungOTO.setIdHaendler(Long.valueOf(resolveColumnValue(obj[6], Integer.class)));
			planerModellBestellungOTO.setHaendlerNummer(resolveColumnValue(obj[7], String.class));
			planerModellBestellungOTO.setIdHaendlerAlsHaupt(Long.valueOf(resolveColumnValue(obj[8], Integer.class)));
			planerModellBestellungOTO.setDatumVon(resolveColumnValue(obj[9], Date.class));
			planerModellBestellungOTO.setDatumBis(resolveColumnValue(obj[10], Date.class));
			planerModellBestellungOTO.setKarenzzeitInTagen(resolveColumnValue(obj[11], Integer.class));
			resultSet.add(planerModellBestellungOTO);
		}

		return resultSet;
	}

	@Override
	public List<BCcModellSetVfwEO> getPlanerModellSetListForYear(Integer aJahr, BCnModellSetGruppe nutzungType) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetVfwFillialenEO.class, "modellSet");
		criteria.createAlias(resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE), "msg");
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR), aJahr));
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE),
				nutzungType.getItemCode()));
		criteria.addOrder(Order.asc(BCcgEOMetadata.MODELL_SET_EO.SORTING_INDEX));
		return findAll(criteria);
	}

	@Override
	public List<BCcModellSetLwEO> getPlanerModellSetListForYearLw(Integer aJahr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetLwEO.class, "modellSet");
		criteria.createAlias(resolvePropertyName("modellSet", BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE), "msg");
		criteria.add(Restrictions.eq(resolvePropertyName("msg", BCcgEOMetadata.MODELL_SET_GRUPPE_EO.JAHR), aJahr));
		criteria.addOrder(Order.asc(BCcgEOMetadata.MODELL_SET_LW_EO.SORTING_INDEX));
		return findAll(criteria);
	}

}

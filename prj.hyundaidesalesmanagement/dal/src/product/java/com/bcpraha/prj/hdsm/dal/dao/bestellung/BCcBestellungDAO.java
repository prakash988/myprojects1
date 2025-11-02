package com.bcpraha.prj.hdsm.dal.dao.bestellung;

import static com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries.NQ_GET_BESTELLUNG_NUMMER_LIST_TO_IMPORT;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcVExtImpBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBestellungDAO}
 * </p>
 * <p>
 * Description: Bestellung Data Access Object.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 00:51:39
 */
@Repository
public class BCcBestellungDAO extends BCcCommonDAO implements BCiBestellungDAO {

	@Override
	public List<String> getBestellungNummerListToImport(Integer aMaxResults) {

		Query<String> query = this.currentSession().createNamedQuery(NQ_GET_BESTELLUNG_NUMMER_LIST_TO_IMPORT, String.class);

		if (aMaxResults != null) {
			query.setMaxResults(aMaxResults);
		}
		return query.getResultList();
	}

	@Override
	public BCcVExtImpBestellungEO getBestellungToImport(String aBestellungNummer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpBestellungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_BESTELLUNG_EO.BESTELLUNG_NUMMER, aBestellungNummer));
		return findUniqueByCriteria(BCcVExtImpBestellungEO.class, false, criteria);
	}

	@Override
	public BCcBestellungEO getBestellung(String aBestellungNummer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBestellungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.BESTELLUNG_EO.BESTELLUNG_NUMMER, aBestellungNummer));
		return findUniqueByCriteria(BCcBestellungEO.class, false, criteria);
	}

	@Override
	public BCcBestellungEO insertBestellung(BCcBestellungEO aBestellungEO) {
		return insertData(aBestellungEO, true);
	}

	@Override
	public void updateBestellung(BCcBestellungEO aBestellungEO) {
		updateData(aBestellungEO);
	}

	@Override
	public void deleteBestellung(BCcBestellungEO aBestellungEO) {
		deleteData(aBestellungEO);
	}
}

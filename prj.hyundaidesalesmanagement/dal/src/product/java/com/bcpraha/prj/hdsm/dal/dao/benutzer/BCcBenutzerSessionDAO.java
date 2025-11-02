package com.bcpraha.prj.hdsm.dal.dao.benutzer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerSessionEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerSessionDAO}
 * </p>
 * <p>
 * Description: Benutzer session Data Access Object implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 14:50:52
 */
@Repository
public class BCcBenutzerSessionDAO extends BCcCommonDAO implements BCiBenutzerSessionDAO {

	@Override
	public BCcBenutzerSessionEO findBenutzerSession(Long aBenutzerSessionId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerSessionEO.class, "us");

		criteria.add(Restrictions.eq(resolvePropertyName("us", BCcgEOMetadata.BENUTZER_SESSION_EO.ID_BENUTZER_SESSION), aBenutzerSessionId));

		BCcBenutzerSessionEO userSessionEO = findUniqueByCriteria(BCcBenutzerSessionEO.class, false, criteria);
		return userSessionEO;
	}

	@Override
	public BCcBenutzerSessionEO getBenutzerSession(Long aBenutzerSessionId) {
		BCcBenutzerSessionEO userSessionEO = resolveData(BCcBenutzerSessionEO.class, aBenutzerSessionId);
		return userSessionEO;
	}

	@Override
	public BCcBenutzerSessionEO insertBenutzerSession(BCcBenutzerSessionEO aBenutzerSessionEO) {
		BCcBenutzerSessionEO userSessionEO = insertData(aBenutzerSessionEO, true);
		return userSessionEO;
	}

	@Override
	public void deleteBenutzerSession(BCcBenutzerSessionEO aBenutzerSessionEO) {
		deleteData(aBenutzerSessionEO);
	}

	@Override
	public List<BCcBenutzerSessionEO> getBenutzerSessionList(Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerSessionEO.class, "us");
		criteria.createAlias(resolvePropertyName("us", BCcgEOMetadata.BENUTZER_SESSION_EO.BENUTZER), "u");

		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));

		List<BCcBenutzerSessionEO> userSessionList = findAll(criteria);
		return userSessionList;
	}

	@Override
	public BCcBenutzerSessionEO getLastBenutzerSession(Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerSessionEO.class, "us");
		criteria.createAlias(resolvePropertyName("us", BCcgEOMetadata.BENUTZER_SESSION_EO.BENUTZER), "u");
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));
		criteria.addOrder(Order.desc(BCcgEOMetadata.BENUTZER_SESSION_EO.LOGIN_DATUM));

		List<BCcBenutzerSessionEO> userSessionList = this.findByCriteria(criteria, 0, 1);
		BCcBenutzerSessionEO result =  userSessionList.size() == 1 ? userSessionList.get(0) : null;

		return result;
	}

}

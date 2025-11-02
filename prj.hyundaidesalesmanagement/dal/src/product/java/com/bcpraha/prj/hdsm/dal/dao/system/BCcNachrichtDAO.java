package com.bcpraha.prj.hdsm.dal.dao.system;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcNachrichtEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcNachrichtDAO}
 * </p>
 * <p>
 * Description: BCcNachrichtDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 8:45 AM
 */
@Repository
public class BCcNachrichtDAO extends BCcCommonDAO implements BCiNachrichtDAO {
	@Override
	public String getHomeNachricht() {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcNachrichtEO.class, "n");
		criteria.add(Restrictions.eq(resolvePropertyName("n", BCcgEOMetadata.NACHRICHT_EO.IST_HOME_NACHRICHT), true));

		criteria.setProjection(Projections.projectionList().add(Projections.property(BCcgEOMetadata.NACHRICHT_EO.NACHRICHT_TEXT)));

		return findUniqueResult(criteria, false);
	}

	@Override
	public BCcNachrichtEO getNachricht() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcNachrichtEO.class, "n");

		return findUniqueResult(criteria, false);
	}

	@Override
	public void saveNachricht(BCcNachrichtEO aNachrichtEO) {
			this.updateData(aNachrichtEO);
	}
}

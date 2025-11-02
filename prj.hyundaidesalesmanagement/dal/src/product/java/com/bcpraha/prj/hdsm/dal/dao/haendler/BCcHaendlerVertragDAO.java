package com.bcpraha.prj.hdsm.dal.dao.haendler;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.util.HashSet;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerVertragDAO}
 * </p>
 * <p>
 * Description: Haendler vertrag DAO implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-18 08:08
 */
@Repository
public class BCcHaendlerVertragDAO extends BCcCommonDAO implements BCiHaendlerVertragDAO {

	@Override
	public BCcHaendlerVertragEO getHaendlerVertragById(Long aHaendlerVertragId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerVertragEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_VERTRAG_EO.ID_HAENDLER_VERTRAG, aHaendlerVertragId));
		return findUniqueByCriteria(BCcHaendlerVertragEO.class, false, criteria);
	}

	@Override
	public BCcHaendlerVertragEO getHaendlerVertragByHaendlerIdAndVertragArtId(Long aHaendlerId, Long aVertragArtId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerVertragEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_VERTRAG_EO.ID_HAENDLER, aHaendlerId));
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_VERTRAG_EO.VERTRAG_ART_ID, aVertragArtId));
		return findUniqueByCriteria(BCcHaendlerVertragEO.class, false, criteria);
	}

	@Override
	public List<BCcHaendlerVertragEO> getAllHaendlerVertragByHaendlerId(Long aHaendlerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcHaendlerVertragEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.HAENDLER_VERTRAG_EO.ID_HAENDLER, aHaendlerId));
		return findAll(criteria);
	}

	@Override
	public BCcHaendlerVertragEO insertHaendlerVertrag(BCcHaendlerVertragEO aHaendlerVertragEO) {
		return insertData(aHaendlerVertragEO, true);
	}

	@Override
	public void updateHaendlerVertrag(BCcHaendlerVertragEO aHaendlerVertragEO) {
		updateData(aHaendlerVertragEO);
	}

	@Override
	public BCcVExtImpHaendlerVertragEO getHaendlerVertragToImport(String aSapNummer, Long aVertragArtId) {
			DetachedCriteria criteria = DetachedCriteria.forClass(BCcVExtImpHaendlerVertragEO.class);
			criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__SAP_NUMMER, aSapNummer));
			criteria.add(Restrictions.eq(BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__VERTRAG_ART_ID, aVertragArtId));
			BCcVExtImpHaendlerVertragEO rv = findUniqueResult(criteria, false);
//		String hqlQuery = "from BCcVExtImpHaendlerVertragEO h where h." + BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__SAP_NUMMER
//				+ " = :sapNummer and h." +  BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__VERTRAG_ART_ID + " = :vid";
//		Query<BCcVExtImpHaendlerVertragEO> query = currentSession().createQuery(hqlQuery);
//		query.setParameter("sapNummer",	aSapNummer);
//		query.setParameter("vid", aVertragArtId);
//		BCcVExtImpHaendlerVertragEO rv = query.uniqueResult();
		return rv;
	}

	@Override
	public HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertragToImport() {
		DetachedCriteria detachedCriteria = DetachedCriteria.forClass(BCcVExtImpHaendlerVertragEO.class);
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.property(BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__SAP_NUMMER));
		projectionList.add(Projections.property(BCcgEOMetadata.V_EXT_IMP_HAENDLER_VERTRAG_EO.EXT_IMP_HAENDLER_VERTRAG_P_K__VERTRAG_ART_ID));
		detachedCriteria.setProjection(projectionList);

		Criteria executableCriteria = detachedCriteria.getExecutableCriteria(currentSession());
		List<Object[]> queryResults = executableCriteria.list();
		HashSet<BCiHaendlerVertragToImportTO> result = new HashSet<>();
		return processQueryToHaendlerVertragSet(queryResults, result);
	}

	@Override
	public HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertrag() {
		Query<Object[]> query = this.currentSession().createNamedQuery(BCsNamedQueries.NQ_GET_HAENDLER_VERTRAG_LIST, Object[].class);
		HashSet<BCiHaendlerVertragToImportTO> result = new HashSet<>();
		List<Object[]> queryResultList = query.getResultList();
		return processQueryToHaendlerVertragSet(queryResultList, result);
	}

	@Override
	public void deleteHaendlerVertrag(Long aHaendlerId, Long aVertragArtId) {
		BCcHaendlerVertragEO aHaendlerVertragEO = getHaendlerVertragByHaendlerIdAndVertragArtId(aHaendlerId, aVertragArtId);
		currentSession().delete(aHaendlerVertragEO);
	}

	/////////////////////////////////////////////////////////////////////////////
	// Internal routines
	/////////////////////////////////////////////////////////////////////////////

	private HashSet<BCiHaendlerVertragToImportTO> processQueryToHaendlerVertragSet(
			List<Object[]> aQueryResults,
			HashSet<BCiHaendlerVertragToImportTO> aResult) {
		for (Object[] resultInstance : aQueryResults) {
			BCcgdHaendlerVertragToImportTO haendlerVertragToImportTO = new BCcgdHaendlerVertragToImportTO();
			haendlerVertragToImportTO.setSapNummer(resolveColumnValue(resultInstance[0], String.class));
			haendlerVertragToImportTO.setVertragArtId(resolveColumnValue(resultInstance[1], Long.class));
			aResult.add(haendlerVertragToImportTO);
		}
		return aResult;
	}
}

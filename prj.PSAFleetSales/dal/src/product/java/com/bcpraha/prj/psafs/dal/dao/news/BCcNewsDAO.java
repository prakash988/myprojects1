package com.bcpraha.prj.psafs.dal.dao.news;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.news.BCcgdNewsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcNewsDAO}
 * </p>
 * <p>
 * Description: News DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.2.2013 14:45:03
 */
@Repository
public class BCcNewsDAO extends BCcCommonDAO implements BCiNewsDAO {

	@Override
	public BCcNewsEO getNews(BCcDataId aNewsId, LockMode aLockMode) {
		BCcNewsEO newsEO = resolveData(BCcNewsEO.class, aNewsId, aLockMode);
		return newsEO;
	}

	@Override
	public BCcNewsEO insertNews(BCcNewsEO aNewsEO) {
		BCcNewsEO newsEO = insertData(aNewsEO, true);
		return newsEO;
	}

	@Override
	public void deleteNews(BCcNewsEO aNewsEO) {
		deleteData(aNewsEO);
	}

	@Override
	public BCcNewsDocumentEO insertNewsDocument(BCcNewsDocumentEO aNewsDocumentEO) {

		BCcNewsDocumentEO newsDocumentEO = insertData(aNewsDocumentEO, true);

		BCcNewsEO newsEO = newsDocumentEO.getNews();
		newsEO.getNewsDocumentCollection().add(newsDocumentEO);

		return newsDocumentEO;
	}

	@Override
	public void deleteNewsDocument(BCcNewsDocumentEO aNewsDocumentEO) {

		BCcNewsEO newsEO = aNewsDocumentEO.getNews();
		newsEO.getNewsDocumentCollection().remove(aNewsDocumentEO);

		deleteData(aNewsDocumentEO);
	}

	@Override
	public void deleteNewsUserRole(BCcNewsUserRoleEO aNewsUserRoleEO) {
		deleteData(aNewsUserRoleEO);
	}

	@Override
	public List<BCiNewsItemOTO> getNewsItemList(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate,
			BCiDataFilterITO<?> aDataFilter) {

		BCcNewsForGridCriteriaBuilder criteriaBuilder = createNewsForGridCriteriaBuilder(
				aMandantId,
				aNewsManagingUserId,
				aUserRole,
				aOnlyActive,
				aDisplayDate);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdNewsItemOTO.class));

		List<BCiNewsItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getNewsCount(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate,
			BCiDataFilterITO<?> aDataFilter) {

		BCcNewsForGridCriteriaBuilder criteriaBuilder = createNewsForGridCriteriaBuilder(
				aMandantId,
				aNewsManagingUserId,
				aUserRole,
				aOnlyActive,
				aDisplayDate);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcNewsForGridCriteriaBuilder createNewsForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate) {

		BCcNewsForGridCriteriaBuilder criteriaBuilder = new BCcNewsForGridCriteriaBuilder(
				aMandantId,
				aNewsManagingUserId,
				aUserRole,
				aOnlyActive,
				aDisplayDate);

		return criteriaBuilder;
	}

	@Override
	public List<BCcNewsEO> getNewsList(BCcDataId aMandantId, BCnUserRole aUserRole, boolean aOnlyActive, Date aDisplayDate) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcNewsEO.class, "nl");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		Conjunction commonCriteria = Restrictions.conjunction();

		if (aUserRole != null) {
			String newsUserIdPropertyName;
			newsUserIdPropertyName = resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.NEWS_ID);

			DetachedCriteria userRoleCriteria = DetachedCriteria.forClass(BCcNewsUserRoleEO.class, "nur");
			userRoleCriteria.createAlias(resolvePropertyName("nur", BCcgEntityMetadata.NEWS_USER_ROLE_EO.USER_ROLE_DEFINITION), "urd");

			userRoleCriteria.setProjection(Projections.id());

			userRoleCriteria.add(Restrictions.eq(resolvePropertyName("urd", BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE), aUserRole));
			userRoleCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"nur",
							BCcgEntityMetadata.NEWS_USER_ROLE_EO.NEWS,
							BCcgEntityMetadata.NEWS_EO.NEWS_ID),
					newsUserIdPropertyName));

			DetachedCriteria noUserRoleCriteria = DetachedCriteria.forClass(BCcNewsUserRoleEO.class, "nur");

			noUserRoleCriteria.setProjection(Projections.id());

			noUserRoleCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(
							"nur",
							BCcgEntityMetadata.NEWS_USER_ROLE_EO.NEWS,
							BCcgEntityMetadata.NEWS_EO.NEWS_ID),
					newsUserIdPropertyName));

			commonCriteria.add(Restrictions.disjunction().add(Subqueries.exists(userRoleCriteria)).add(Subqueries.notExists(noUserRoleCriteria)));
		}

		if (aOnlyActive) {
			commonCriteria.add(Restrictions.eq(resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.ACTIVE), true));
		}

		if (aDisplayDate != null) {
			commonCriteria.add(Restrictions.le(resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.VALID_SINCE), aDisplayDate));
			commonCriteria.add(Restrictions.ge(resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.VALID_UNTIL), aDisplayDate));
		}

		criteria.add(commonCriteria);

		criteria.addOrder(Order.desc(resolvePropertyName("nl", BCcgEntityMetadata.NEWS_EO.VALID_SINCE)));

		List<BCcNewsEO> newsList = findAll(criteria);
		return newsList;
	}

}

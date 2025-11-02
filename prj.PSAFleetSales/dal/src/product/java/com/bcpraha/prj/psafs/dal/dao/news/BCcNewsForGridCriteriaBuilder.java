package com.bcpraha.prj.psafs.dal.dao.news;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;

import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Junction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsForGridEO;
import com.bcpraha.prj.psafs.dal.eo.news.BCcNewsUserRoleEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcNewsForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2017 14:13
 */
public class BCcNewsForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId newsManagingUserId;
	private final BCnUserRole userRole;
	private final boolean onlyActive;
	private final Date displayDate;
	private String newsForGridEntityAlias;

	/**
	 * @param aMandantId idnetifier of the mandant
	 * @param aNewsManagingUserId user id
	 * @param aUserRole user role
	 * @param aOnlyActive only active
	 * @param aDisplayDate display date
	 */
	public BCcNewsForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aNewsManagingUserId,
			BCnUserRole aUserRole,
			boolean aOnlyActive,
			Date aDisplayDate) {
		mandantId = aMandantId;
		newsManagingUserId = aNewsManagingUserId;
		userRole = aUserRole;
		onlyActive = aOnlyActive;
		displayDate = aDisplayDate;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		newsForGridEntityAlias = resolveEntityAlias("nfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcNewsForGridEO.class, newsForGridEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.MANDANT_ID),
					mandantId));

		}
		Conjunction commonCriteria = Restrictions.conjunction();

		if (userRole != null) {
			String newsUserIdPropertyName = resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.NEWS_ID);

			DetachedCriteria userRoleCriteria = DetachedCriteria.forClass(BCcNewsUserRoleEO.class, "nur");
			userRoleCriteria.createAlias(resolvePropertyName("nur", BCcgEntityMetadata.NEWS_USER_ROLE_EO.USER_ROLE_DEFINITION), "urd");

			userRoleCriteria.setProjection(Projections.id());

			userRoleCriteria.add(Restrictions.eq(resolvePropertyName("urd", BCcgEntityMetadata.USER_ROLE_DEFINITION_EO.USER_ROLE), userRole));
			userRoleCriteria.add(Restrictions.eqProperty(resolvePropertyName(
					"nur",
					BCcgEntityMetadata.NEWS_USER_ROLE_EO.NEWS,
					BCcgEntityMetadata.NEWS_EO.NEWS_ID), newsUserIdPropertyName));

			DetachedCriteria noUserRoleCriteria = DetachedCriteria.forClass(BCcNewsUserRoleEO.class, "nur");
			noUserRoleCriteria.createAlias(resolvePropertyName("nur", BCcgEntityMetadata.NEWS_USER_ROLE_EO.USER_ROLE_DEFINITION), "urd");

			noUserRoleCriteria.setProjection(Projections.id());

			noUserRoleCriteria.add(Restrictions.eqProperty(resolvePropertyName(
					"nur",
					BCcgEntityMetadata.NEWS_USER_ROLE_EO.NEWS,
					BCcgEntityMetadata.NEWS_EO.NEWS_ID), newsUserIdPropertyName));

			commonCriteria.add(Restrictions.disjunction().add(Subqueries.exists(userRoleCriteria)).add(Subqueries.notExists(noUserRoleCriteria)));
		}

		if (onlyActive) {
			commonCriteria.add(Restrictions.eq(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.IS_ACTIVE), true));
		}

		if (displayDate != null) {
			commonCriteria.add(Restrictions.le(
					resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.VALID_SINCE),
					displayDate));
			commonCriteria.add(Restrictions.ge(
					resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.VALID_UNTIL),
					displayDate));
		}

		if (newsManagingUserId != null) {

			String createUserAlias = newsForGridEntityAlias + "cru";
			String changeUserAlias = newsForGridEntityAlias + "chu";

			criteria.createAlias(
					resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.CREATE_USER),
					createUserAlias,
					JoinType.LEFT_OUTER_JOIN);
			criteria.createAlias(
					resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.CHANGE_USER),
					changeUserAlias,
					JoinType.LEFT_OUTER_JOIN);

			Junction createChangeUserJunction = Restrictions.disjunction().add(
					Restrictions.eq(resolvePropertyName(createUserAlias, BCcgEntityMetadata.USER_EO.USER_ID), newsManagingUserId)).add(
					Restrictions.eq(resolvePropertyName(changeUserAlias, BCcgEntityMetadata.USER_EO.USER_ID), newsManagingUserId));

			criteria.add(Restrictions.disjunction().add(createChangeUserJunction).add(commonCriteria));
		}
		else {
			criteria.add(commonCriteria);
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.NEWS_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(
						resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.NEWS_ID)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.NEWS_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.TITLE)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.TITLE);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.DESCRIPTION)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.IS_ACTIVE)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.VALID_SINCE)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.VALID_SINCE);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.VALID_UNTIL)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.VALID_UNTIL);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.IS_DOCUMENT_ATTACHED)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.IS_DOCUMENT_ATTACHED);
		projectionList.add(
				Projections.property(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.DOCUMENT_NAME)),
				BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.DOCUMENT_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(newsForGridEntityAlias, BCcgEntityMetadata.NEWS_FOR_GRID_EO.NEWS_ID)), true);
	}
}

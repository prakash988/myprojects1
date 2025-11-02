package com.bcpraha.prj.psafs.dal.dao.system;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcUserForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: User for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2017 13:23
 */
public class BCcUserForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String userForGridEntityAlias;

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		userForGridEntityAlias = resolveEntityAlias("ufgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcUserForGridEO.class, userForGridEntityAlias);
		criteria.add(Restrictions.eq(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.VISIBLE), true));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.USER_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.ACTIVE)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.USER_ID)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.USER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.LOGIN_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LOGIN_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.FIRST_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.LAST_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.EMAIL)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EMAIL);

		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_USER_ROLE)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_USER_ROLE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_SALES_AREAS)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_SALES_AREAS);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_EXTERNAL_USER_IDENT)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_EXTERNAL_USER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_RRDI_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_RRDI_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_DEALER_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.PEUGEOT_DEALER_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.PEUGEOT_DEALER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_USER_ROLE)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_USER_ROLE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_SALES_AREAS)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_SALES_AREAS);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_EXTERNAL_USER_IDENT)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_EXTERNAL_USER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_RRDI_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_RRDI_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_DEALER_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.CITROEN_DEALER_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CITROEN_DEALER_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_USER_ROLE)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_USER_ROLE);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_SALES_AREAS)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_SALES_AREAS);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_EXTERNAL_USER_IDENT)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_EXTERNAL_USER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_RRDI_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_RRDI_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_DEALER_NUMBER)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.DS_DEALER_NAME)),
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.DS_DEALER_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.LAST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.FIRST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(userForGridEntityAlias, BCcgEntityMetadata.USER_FOR_GRID_EO.USER_ID)), true);
	}
}

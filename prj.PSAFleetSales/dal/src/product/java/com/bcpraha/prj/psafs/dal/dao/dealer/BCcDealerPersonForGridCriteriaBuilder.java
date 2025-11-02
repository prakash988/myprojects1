package com.bcpraha.prj.psafs.dal.dao.dealer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcDealerPersonForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Dealer person for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.12.2017 8:51
 */
public class BCcDealerPersonForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId dealerId;
	private String dealerPersonForGridEntityAlias;

	/**
	 * @param aDealerId identifier of the dealer
	 */
	public BCcDealerPersonForGridCriteriaBuilder(BCcDataId aDealerId) {
		dealerId = aDealerId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		dealerPersonForGridEntityAlias = resolveEntityAlias("dpfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcDealerPersonForGridEO.class, dealerPersonForGridEntityAlias);
		criteria.add(Restrictions.eq(resolvePropertyName(
				dealerPersonForGridEntityAlias,
				BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.DEALER,
				BCcgEntityMetadata.DEALER_EO.DEALER_ID), dealerId));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				dealerPersonForGridEntityAlias,
				BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						dealerPersonForGridEntityAlias,
						BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.DEALER_PERSON_ID)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.DEALER_PERSON_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.SALUTATION)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SALUTATION);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.FIRST_NAME)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.FIRST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.LAST_NAME)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.PHONE)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.EMAIL)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.EMAIL);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.MOBILE)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.MOBILE);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.IS_ACTIVE)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						dealerPersonForGridEntityAlias,
						BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.SSO_USER_IDENT)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.SSO_USER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerPersonForGridEntityAlias, BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.JOB_NAME)),
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.JOB_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(
				dealerPersonForGridEntityAlias,
				BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.LAST_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				dealerPersonForGridEntityAlias,
				BCcgEntityMetadata.DEALER_PERSON_FOR_GRID_EO.FIRST_NAME)), true);
	}
}

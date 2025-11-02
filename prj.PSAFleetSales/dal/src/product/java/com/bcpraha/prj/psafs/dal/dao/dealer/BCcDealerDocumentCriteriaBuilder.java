package com.bcpraha.prj.psafs.dal.dao.dealer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcDealerDocumentCriteriaBuilder}
 * </p>
 * <p>
 * Description: Dealer document criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2017 11:08
 */
public class BCcDealerDocumentCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId dealerId;

	private String dealerDocumentEntityAlias;
	private String documentEntityAlias;

	/**
	 * @param aDealerId identifier of the dealer
	 */
	public BCcDealerDocumentCriteriaBuilder(BCcDataId aDealerId) {
		dealerId = aDealerId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		dealerDocumentEntityAlias = resolveEntityAlias("dd", aCriteriaBuilderAlias);
		documentEntityAlias = resolveEntityAlias("dddo", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {

		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcDealerDocumentEO.class, dealerDocumentEntityAlias);

		criteria.add(Restrictions.eq(resolvePropertyName(
				dealerDocumentEntityAlias,
				BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER,
				BCcgEntityMetadata.DEALER_EO.DEALER_ID), dealerId));

		criteria.createAlias(
				resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DOCUMENT),
				documentEntityAlias,
				JoinType.LEFT_OUTER_JOIN);

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER_DOCUMENT_ID),
				aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER_DOCUMENT_ID)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.KEYWORD)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DESCRIPTION)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DESCRIPTION);
		projectionList.add(
				Projections.property(resolvePropertyName(documentEntityAlias, BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_ID)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(documentEntityAlias, BCcgEntityMetadata.DOCUMENT_EO.DOCUMENT_NAME)),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {

		aCriteria.addOrder(Order.asc(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.KEYWORD)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DESCRIPTION)), true);
		aCriteria.addOrder(
				Order.asc(resolvePropertyName(dealerDocumentEntityAlias, BCcgEntityMetadata.DEALER_DOCUMENT_EO.DEALER_DOCUMENT_ID)),
				true);
	}
}

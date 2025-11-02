package com.bcpraha.prj.psafs.dal.dao.dealer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcDealerForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: Dealer for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2017 16:08
 */
public class BCcDealerForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId mandantId;
	private final BCcDataId[] dealerIds;
	private final Boolean isDealerBroker;
	private String dealerForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 * @param aDealerIds identifiers of the dealers
	 * @param aIsDealerBroker is dealer broker
	 */
	public BCcDealerForGridCriteriaBuilder(BCcDataId aMandantId, BCcDataId[] aDealerIds, Boolean aIsDealerBroker) {
		mandantId = aMandantId;
		dealerIds = aDealerIds;
		isDealerBroker = aIsDealerBroker;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		dealerForGridEntityAlias = resolveEntityAlias("dfgcb", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcDealerForGridEO.class, dealerForGridEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					dealerForGridEntityAlias,
					BCcgEntityMetadata.DEALER_FOR_GRID_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));
		}
		if (dealerIds != null) {

			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_ID),
					dealerIds, false));
		}

		if (isDealerBroker != null) {
			String dealerEntityAlias = dealerForGridEntityAlias + "d";

			criteria.createAlias(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER), dealerEntityAlias);
			if (Boolean.TRUE.equals(isDealerBroker)) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName(dealerEntityAlias, BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName(dealerEntityAlias, BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aDealerId) {
		aCriteria.add(Restrictions.eq(
				resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_ID),
				aDealerId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_ID)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.IS_ACTIVE)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE);
		projectionList.add(
				Projections.property(
						resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.CITY)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY);
		projectionList.add(
				Projections.property(
						resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.ZIP)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.KAM_SALES_AREA_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.KAM_SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(dealerForGridEntityAlias, BCcgEntityMetadata.DEALER_FOR_GRID_EO.SALES_AREA_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						dealerForGridEntityAlias,
						BCcgEntityMetadata.DEALER_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						dealerForGridEntityAlias,
						BCcgEntityMetadata.DEALER_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						dealerForGridEntityAlias,
						BCcgEntityMetadata.DEALER_FOR_GRID_EO.USED_CAR_DEALER_TYPE_NAME)),
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.USED_CAR_DEALER_TYPE_NAME);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				dealerForGridEntityAlias,
				BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_NAME)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				dealerForGridEntityAlias,
				BCcgEntityMetadata.DEALER_FOR_GRID_EO.DEALER_ID)), true);
	}
}

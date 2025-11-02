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
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBankProductCriteriaBuilder}
 * </p>
 * <p>
 * Description: External bank product criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/18/2019 10:32 AM
 */
public class BCcExternalBankProductCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private String externalBankProductEntityAlias = null;

	private final BCcDataId mandantId;

	/**
	 * @param aMandantId mandant id
	 */
	public BCcExternalBankProductCriteriaBuilder(BCcDataId aMandantId) {
		mandantId = aMandantId;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);

		externalBankProductEntityAlias = resolveEntityAlias("ebp", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aDataId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcExternalBankProductEO.class, externalBankProductEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					externalBankProductEntityAlias,
					BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				externalBankProductEntityAlias,
				BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT_ID)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.EXTERNAL_BANK_PRODUCT_ID);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.BANK_PRODUCT_NUMBER)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_NUMBER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.BANK_PRODUCT_CODE)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_CODE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.BANK_PRODUCT_NAME)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.BANK_PRODUCT_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.CAMPAIGN_NAME)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.CAMPAIGN_NAME);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.DEALER_NUMBER)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.DEALER_NUMBER);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.CUSTOMER_CONTRACT_USAGE_TYPES)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.CUSTOMER_CONTRACT_USAGE_TYPES);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.VIN)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.VIN);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.REQUEST_DATE)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.REQUEST_DATE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.AMOUNT)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.AMOUNT);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.INVOICE_DATE)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.INVOICE_DATE);

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalBankProductEntityAlias,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.DELETED)),
				BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.DELETED);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				externalBankProductEntityAlias,
				BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT_ID)), true);
	}
}

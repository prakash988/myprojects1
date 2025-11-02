package com.bcpraha.prj.psafs.dal.dao.extsys;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemLogForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: External system log for grid criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.01.2018 9:01
 */
public class BCcExternalSystemLogForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {

	private final BCcDataId externalSystemId;
	private final BCnExternalSystemOperationType operationType;

	private String externalSystemLogForGridEntityAlias;

	/**
	 * @param aExternalSystemId Identifier of the external system
	 * @param aOperationType External system operation type
	 */
	public BCcExternalSystemLogForGridCriteriaBuilder(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType) {
		externalSystemId = aExternalSystemId;
		operationType = aOperationType;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		externalSystemLogForGridEntityAlias = resolveEntityAlias("eslfg", aCriteriaBuilderAlias);
	}

	@Override
	protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
		BCcDetachedCriteria criteria = BCcDetachedCriteria.forClass(BCcExternalSystemLogForGridEO.class, externalSystemLogForGridEntityAlias);

		if (externalSystemId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					externalSystemLogForGridEntityAlias,
					BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.EXTERNAL_SYSTEM_ID), externalSystemId));
		}
		if (operationType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					externalSystemLogForGridEntityAlias,
					BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.OPERATION_TYPE), operationType));
		}

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(BCcDetachedCriteria aCriteria, BCcDataId aItemId) {
		aCriteria.add(Restrictions.eq(resolvePropertyName(
				externalSystemLogForGridEntityAlias,
				BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.EXTERNAL_SYSTEM_LOG_ID), aItemId));
	}

	@Override
	protected ProjectionList buildProjectionList() {

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.DATA_EXPORT_TYPE)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DATA_EXPORT_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.DOCUMENT_ID)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DOCUMENT_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.EXTERNAL_SYSTEM_ID)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.EXTERNAL_SYSTEM_LOG_ID)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_LOG_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.OPERATION_TYPE)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.OPERATION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.PERFORMED_AT)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.PERFORMED_BY_USER_NAME)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						externalSystemLogForGridEntityAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.PROCESSED_RECORD_COUNT)),
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PROCESSED_RECORD_COUNT);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				externalSystemLogForGridEntityAlias,
				BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.PERFORMED_AT)), true);
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				externalSystemLogForGridEntityAlias,
				BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_FOR_GRID_EO.EXTERNAL_SYSTEM_LOG_ID)), true);
	}
}

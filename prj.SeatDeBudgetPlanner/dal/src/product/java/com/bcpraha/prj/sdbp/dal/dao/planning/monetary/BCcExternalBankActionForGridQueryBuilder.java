package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.type.StringType;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCcgdExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalBankActionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalBankActionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: External bank action for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/27/2020 8:22 AM
 */
public class BCcExternalBankActionForGridQueryBuilder extends BCcQueryBuilder<BCiExternalBankActionItemOTO> {

	private final BCcDataId promoteActionId;
	private BCcgExternalBankActionForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcExternalBankActionForGridQueryBuilder}
	 *
	 * @param aPromoteActionId the promote action identifier
	 */
	public BCcExternalBankActionForGridQueryBuilder(BCcDataId aPromoteActionId) {
		promoteActionId = aPromoteActionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("ebafgcb", aQueryBuilderAlias);
		metadata = new BCcgExternalBankActionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiExternalBankActionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiExternalBankActionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (promoteActionId != null) {
			query.where(metadata.promoteActionId.eq(promoteActionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiExternalBankActionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.externalBankActionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiExternalBankActionItemOTO> getResultTypeClass() {
		return BCcgdExternalBankActionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(12);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.EXTERNAL_BANK_ACTION_ID,
				metadata.externalBankActionId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.ACTION_NAME,
				metadata.actionName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.VALID_SINCE,
				metadata.validSince
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.RESPONSIBLE_USER_ROLE_NAME,
				metadata.responsibleUserRoleName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.INVOICE_RECIPIENT_USER_ROLE_NAME,
				metadata.invoiceRecipientUrName
		);

		/* HPTASK sergio kriz temporary invoice issuer name. 4/28/2020 11:10 AM  */
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.INVOICE_ISSUER_NAME,
				createSqlProjection(StringUtils.EMPTY, new StringType())
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CREATED_AT,
				metadata.createdAt
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.CAR_COUNT,
				metadata.carCount
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.AMOUNT,
				metadata.amount
		);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.externalBankActionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiExternalBankActionItemOTO> aQuery) {
		aQuery.orderBy(metadata.externalBankActionId.asc());
	}

	/**
	 * @return metadata for the queried EO
	 */
	public BCcgExternalBankActionForGridEOMetadata getMetadata() {
		return metadata;
	}
}

package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCcgdAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcAvailableFinancialApprovalForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Available financial approval for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.08.2024 10:03
 */
public class BCcAvailableFinancialApprovalForGridQueryBuilder extends BCcQueryBuilder<BCiAvailableFinancialApprovalItemOTO> {

	private BCcgFinancialApprovalForGridEOMetadata metadata;

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId mandantId;
	private final BCiMarketMandantCondition marketMandantCondition;
	private final Boolean isConfidential;

	/**
	 * Constructs {@link BCcAvailableFinancialApprovalForGridQueryBuilder}
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aMandantId market mandant id
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcAvailableFinancialApprovalForGridQueryBuilder(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMandantId,
			BCiMarketMandantCondition aMarketMandantCondition, Boolean aIsConfidential) {
		customerId = aCustomerId;
		protocolId = aProtocolId;
		mandantId = aMandantId;
		marketMandantCondition = aMarketMandantCondition;
		isConfidential = aIsConfidential;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		metadata = new BCcgFinancialApprovalForGridEOMetadata(resolveEntityAlias("afafg", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiAvailableFinancialApprovalItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiAvailableFinancialApprovalItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (marketMandantCondition != null) {
			BCsCommonDaoUtils.createMarketMandantPredicate(
					marketMandantCondition,
					metadata.marketId,
					metadata.mandantId,
					metadata.marketMandantId);
		}

		if (isConfidential != null) {
			query.where(metadata.isConfidential.eq(isConfidential));
		}

		if (customerId != null) {
			query.where(metadata.customerId.eq(customerId));
		}

		if (protocolId != null) {
			query.where(metadata.protocolId.eq(protocolId));
		}

		if (mandantId != null) {
			query.where(metadata.mandantId.eq(mandantId));
		}

		return query;

	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiAvailableFinancialApprovalItemOTO> aQuery,
			BCcDataId aItemId) {

		aQuery.where(metadata.financialApprovalId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiAvailableFinancialApprovalItemOTO> getResultTypeClass() {
		return BCcgdAvailableFinancialApprovalItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_ID,
				metadata.financialApprovalId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_CODE, metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.PROFITABILITY_STUDY_CODE,
				metadata.profitabilityStudyCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_CODE,
				metadata.financialApprovalCode);
		fieldProjectionMap.put(BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.financialApprovalId;
	}
}

package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.dal.dao.system.BCcUserRoleForGridQueryBuilder;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleMarketRestrictionEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval User Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.12.2023 13:02
 */
public class BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder
		extends BCcUserRoleForGridQueryBuilder<BCiFinancialApprovalTypeAuthorizationUserItemOTO> {

	private final Collection<BCcDataId> includedMarketIdCollection;

	/**
	 * Constructs {@link BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIncludedMarketIdCollection included market id collection
	 * @param aUserRoleCollection the user role collection
	 */
	public BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aIncludedMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection) {
		super(aMarketMandantCondition, aUserRoleCollection);
		includedMarketIdCollection = aIncludedMarketIdCollection;
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiFinancialApprovalTypeAuthorizationUserItemOTO> aQuery, BCcgUserRoleForGridEOMetadata aMetadata) {

		if (includedMarketIdCollection != null) {
			BCcgUserRoleMarketRestrictionEOMetadata userRoleMarketRestrictionMetadata = BCcgUserRoleMarketRestrictionEOMetadata.userRoleMarketRestriction;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(userRoleMarketRestrictionMetadata)
					.select(userRoleMarketRestrictionMetadata.userRoleMarketRestrictionId);

			subQuery.where(userRoleMarketRestrictionMetadata.userRole.userRoleId.eq(aMetadata.userRoleId));
			subQuery.where(userRoleMarketRestrictionMetadata.market.marketId.in(includedMarketIdCollection, false));

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(aMetadata.marketId.in(includedMarketIdCollection, false));
			booleanBuilder.or(subQuery.exists());

			aQuery.where(booleanBuilder);
		}

	}

	@Override
	protected Class<? extends BCiFinancialApprovalTypeAuthorizationUserItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalTypeAuthorizationUserItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap(BCcgUserRoleForGridEOMetadata aMetadata) {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.USER_ROLE_ID,
				aMetadata.userRoleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.USER_ID,
				aMetadata.userId);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.MARKET_NAME,
				aMetadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.FIRST_NAME,
				aMetadata.firstName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.LAST_NAME,
				aMetadata.lastName);
		fieldProjectionMap.put(
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE,
				aMetadata.isConfidentialDataAccessible);

		return fieldProjectionMap;
	}
}

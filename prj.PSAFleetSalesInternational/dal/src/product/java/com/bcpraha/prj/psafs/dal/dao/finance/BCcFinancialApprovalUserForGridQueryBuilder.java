package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCcgdFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.system.BCcUserRoleForGridQueryBuilder;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalUserForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Financial Approval User Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 21:32
 */
public class BCcFinancialApprovalUserForGridQueryBuilder extends BCcUserRoleForGridQueryBuilder<BCiFinancialApprovalUserItemOTO> {

	/**
	 * Constructs {@link BCcFinancialApprovalUserForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aUserRoleCollection the user role collection
	 */
	public BCcFinancialApprovalUserForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection) {

		super(aMarketMandantCondition, aUserRoleCollection);
	}

	@Override
	protected void addConditions(
			HibernateQuery<BCiFinancialApprovalUserItemOTO> aQuery, BCcgUserRoleForGridEOMetadata aMetadata) {
	}

	@Override
	protected Class<? extends BCiFinancialApprovalUserItemOTO> getResultTypeClass() {
		return BCcgdFinancialApprovalUserItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap(BCcgUserRoleForGridEOMetadata aMetadata) {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USER_ROLE_ID,
				aMetadata.userRoleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.MARKET_NAME,
				aMetadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USER_ID,
				aMetadata.userId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.ACTIVE,
				aMetadata.active);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USERNAME,
				aMetadata.username);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.FIRST_NAME,
				aMetadata.firstName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.LAST_NAME,
				aMetadata.lastName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.USER_ROLE,
				aMetadata.userRole);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.MANDANT_NAMES,
				aMetadata.mandantNames);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.EMAIL,
				aMetadata.email);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.PHONE,
				aMetadata.phone);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE,
				aMetadata.isConfidentialDataAccessible);

		return fieldProjectionMap;
	}
}

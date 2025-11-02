package com.bcpraha.prj.sdsc.dal.dao.salesman;

import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesmanGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanStatusHistoryEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcgSalesmanEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserAccountGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserAccountGroupItemEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesmanDAO}
 * </p>
 * <p>
 * Description: Salesman DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09/11/2020 18:25
 */
@Repository
public class BCcSalesmanDAO extends BCcCommonDAO implements BCiSalesmanDAO {
	@Override
	public BCcSalesmanEO getSalesman(BCcDataId aSalesmanId, LockMode aLockMode) {
		BCcSalesmanEO salesmanEO = resolveData(BCcSalesmanEO.class, aSalesmanId, aLockMode);
		return salesmanEO;
	}

	@Override
	public BCcSalesmanEO insertSalesman(BCcSalesmanEO aSalesmanEO) {
		BCcSalesmanEO salesmanEO = insertData(aSalesmanEO, true);
		return salesmanEO;
	}

	@Override
	public BCcSalesmanEO findSalesman(BCcDataId aSalesmanId) {
		BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
		HibernateQuery<BCcSalesmanEO> query = createDetachedQueryFrom(salesmanMetadata);

		query.where(salesmanMetadata.salesmanId.eq(aSalesmanId));
		BCcSalesmanEO salesmanEO = findUniqueByQuery(query, false);

		return salesmanEO;
	}

	@Override
	public List<BCcSalesmanEO> getSalesmanList(
			String aSearchPattern,
			BCnUserState[] aUserStates,
			BCcDataId aUserAccountGroupId,
			Boolean aSlaveUserAccountExist,
			Collection<BCcDataId> aSalesmanGroupDefinitionIdCollection) {

		BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
		HibernateQuery<BCcSalesmanEO> query = createDetachedQueryFrom(salesmanMetadata);

		if (!StringUtils.isEmpty(aSearchPattern)) {
			query.where(salesmanMetadata.user.firstName.startsWithIgnoreCase(aSearchPattern)
					.or(salesmanMetadata.user.lastName.startsWithIgnoreCase(aSearchPattern))
					.or(salesmanMetadata.dealer.dealerNumber.containsIgnoreCase(aSearchPattern))
					.or(salesmanMetadata.dealer.dealerName.containsIgnoreCase(aSearchPattern)));
		}

		if (aUserStates != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(salesmanMetadata.user.state, aUserStates, false));
		}

		if (aUserAccountGroupId != null) {
			BCcgUserAccountGroupItemEOMetadata userAccountGroupItemMetadata = BCcgUserAccountGroupItemEOMetadata.userAccountGroupItem;

			HibernateQuery<BCcUserAccountGroupItemEO> subQuery = createDetachedQueryFrom(userAccountGroupItemMetadata);
			subQuery.where(userAccountGroupItemMetadata.userAccountGroup.userAccountGroupId.eq(aUserAccountGroupId));
			subQuery.where(userAccountGroupItemMetadata.user.userId.eq(salesmanMetadata.user.userId));

			subQuery.select(userAccountGroupItemMetadata.userAccountGroupItemId);
			query.where(subQuery.exists());
		}

		if (aSlaveUserAccountExist != null) {
			appendSlaveUserAccountExistCondition(query, aSlaveUserAccountExist, salesmanMetadata.user);
		}

		if (aSalesmanGroupDefinitionIdCollection != null && !aSalesmanGroupDefinitionIdCollection.isEmpty()) {
			BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
			HibernateQuery<BCcSalesmanGroupEO> subQuery = createDetachedQueryFrom(salesmanGroupMetadata);

			subQuery.where(salesmanGroupMetadata.salesman.salesmanId.eq(salesmanMetadata.salesmanId));
			subQuery.where(salesmanGroupMetadata.salesmanGroupDefinition.salesmanGroupDefinitionId.in(
					aSalesmanGroupDefinitionIdCollection,
					false));

			subQuery.select(salesmanGroupMetadata.salesmanGroupId);
			query.where(subQuery.exists());  // if at least one row exists (for the given salesman)
		}

		query.orderBy(salesmanMetadata.user.lastName.asc());
		query.orderBy(salesmanMetadata.user.firstName.asc());
		query.orderBy(salesmanMetadata.dealer.dealerNumber.asc());

		List<BCcSalesmanEO> locRecordList = findAll(query);
		return locRecordList;
	}

	@Override
	public List<BCcDataId> getSalesmanIdList(
			BCcDataId aDealerId,
			Boolean aSlaveUserAccountExist,
			BCcDataId aMinimalSalesmanId,
			Integer aRecordCount) {

		BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
		HibernateQuery<BCcSalesmanEO> query = createDetachedQueryFrom(salesmanMetadata);

		if (aDealerId != null) {
			query.where(salesmanMetadata.dealer.dealerId.eq(aDealerId));
		}

		if (aSlaveUserAccountExist != null) {
			appendSlaveUserAccountExistCondition(query, aSlaveUserAccountExist, salesmanMetadata.user);
		}

		if (aMinimalSalesmanId != null) {
			query.where(salesmanMetadata.salesmanId.gt(aMinimalSalesmanId));
		}

		query.orderBy(salesmanMetadata.salesmanId.asc());
		List<BCcDataId> result = findAll(query.select(salesmanMetadata.salesmanId), null, aRecordCount);
		return result;
	}

	@Override
	public BCcSalesmanStatusHistoryEO insertSalesmanStatusHistory(BCcSalesmanStatusHistoryEO aSalesmanStatusHistoryEO) {
		BCcSalesmanStatusHistoryEO salesmanStatusHistoryEO = insertData(aSalesmanStatusHistoryEO, true);

		salesmanStatusHistoryEO.getSalesman().getSalesmanStatusHistoryCollection().add(salesmanStatusHistoryEO);

		return salesmanStatusHistoryEO;
	}

	private void appendSlaveUserAccountExistCondition(
			HibernateQuery<BCcSalesmanEO> aQuery,
			boolean aIsSlaveUserAccountExist,
			BCcgUserEOMetadata aUserMetadata) {

		BCcgUserAccountGroupEOMetadata userAccountGroupMetadata = new BCcgUserAccountGroupEOMetadata("user_account_group");
		HibernateQuery<BCcUserAccountGroupEO> subQuery = createDetachedQueryFrom(userAccountGroupMetadata);

		subQuery.where(userAccountGroupMetadata.slaveUserAccountGroupItem.user.userId.eq(aUserMetadata.userId));

		if (aIsSlaveUserAccountExist) {
			aQuery.where(subQuery.exists());  // select query rows with the same id existing in sub query
		}
		else {
			aQuery.where(subQuery.notExists());  // select query rows with the same id not existing in sub query
		}
	}
}

package com.bcpraha.prj.sdbp.dal.dao.system;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisPromoteActionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarSelectionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureItemTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSelectionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgTocTextBlockTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgDealerEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgTransshipPointEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgUserEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgUserRoleDefinitionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgUserSessionEOMetadata;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1668 $
 * @date 10.2.2013 14:49:45
 */
@Repository
public class BCcSystemDAO extends BCcCommonDAO implements BCiSystemDAO {

	@Override
	public String getCurrentDatabaseSchemaVersion() {

		String currentDatabaseSchemaVersion = resolveCurrentDatabaseSchemaVersion();
		return currentDatabaseSchemaVersion;
	}

	/* User */

	@Override
	public BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode) {
		BCcUserEO userEO = resolveData(BCcUserEO.class, aUserId, aLockMode);
		return userEO;
	}

	@Override
	public BCcUserEO findUser(String aSsoPortalIdent, String aLoginName, boolean aCaseInsensitive) {
		BCcgUserEOMetadata metadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(metadata);

		if (aSsoPortalIdent != null) {
			query.where(metadata.portalUserIdent.eq(aSsoPortalIdent));
		}

		if (aLoginName != null) {
			Predicate loginNamePredicate;
			if (aCaseInsensitive) {
				loginNamePredicate = metadata.loginName.equalsIgnoreCase(aLoginName);
			}
			else {
				loginNamePredicate = metadata.loginName.eq(aLoginName);
			}
			query.where(loginNamePredicate);
		}

		BCcUserEO userEO = findUniqueByQuery(query, false);

		return userEO;
	}

	@Override
	public BCcUserEO insertUser(BCcUserEO aUserEO) {
		BCcUserEO userEO = insertData(aUserEO, true);
		return userEO;
	}

	@Override
	public void deleteUser(BCcUserEO aUserEO) {

		List<BCcUserSessionEO> userSessionList = getUserSessionList(aUserEO.getUserId());
		for (BCcUserSessionEO userSessionEO : userSessionList) {
			deleteUserSession(userSessionEO);
		}

		deleteData(aUserEO);
	}

	@Override
	public BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole) {
		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByPredicates(
				metadata,
				true,
				metadata.userRole.eq(aUserRole));
		return userRoleDefinitionEO;
	}

	@Override
	public BCcUserRoleDefinitionEO findUserRoleDefinition(String aExternalSsoUserRoleCode) {
		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.externalUserRoleCode.eq(aExternalSsoUserRoleCode));
		return userRoleDefinitionEO;
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList() {

		BCcgUserRoleDefinitionEOMetadata metadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = findAll(metadata, metadata.userRoleName.asc());

		return userRoleDefinitionList;
	}

	@Override
	public BCcUserRoleEO insertUserRole(BCcUserRoleEO aUserRoleEO) {
		BCcUserRoleEO userRoleEO = insertData(aUserRoleEO, true);
		userRoleEO.getUser().getUserRoleCollection().add(userRoleEO);
		return userRoleEO;
	}

	@Override
	public void deleteUserRole(BCcUserRoleEO aUserRoleEO) {
		BCcUserEO userEO = aUserRoleEO.getUser();
		userEO.getUserRoleCollection().remove(aUserRoleEO);

		deleteData(aUserRoleEO);
	}

	@Override
	public BCcUserSessionEO getUserSession(BCcDataId aUserSessionId, LockMode aLockMode) {
		BCcUserSessionEO userSessionEO = resolveData(BCcUserSessionEO.class, aUserSessionId, aLockMode);
		return userSessionEO;
	}

	@Override
	public BCcUserSessionEO insertUserSession(BCcUserSessionEO aUserSessionEO) {
		BCcUserSessionEO userSessionEO = insertData(aUserSessionEO, true);
		return userSessionEO;
	}

	@Override
	public void deleteUserSession(BCcUserSessionEO aUserSessionEO) {
		deleteData(aUserSessionEO);
	}

	@Override
	public List<BCcUserSessionEO> getUserSessionList(BCcDataId aUserId) {
		BCcgUserSessionEOMetadata metadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.user.userId.eq(aUserId));

		List<BCcUserSessionEO> userSessionList = findAll(query);
		return userSessionList;
	}

	@Override
	public BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode) {
		BCcDealerEO dealerEO = resolveData(BCcDealerEO.class, aDealerId, aLockMode);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealer(String aDealerNumber) {
		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealerNumber.eq(aDealerNumber));

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);

		return dealerEO;
	}

	@Override
	public BCcDealerEO insertDealer(BCcDealerEO aDealerEO) {
		BCcDealerEO dealerEO = insertData(aDealerEO, true);
		return dealerEO;
	}

	@Override
	public List<BCcDealerEO> getDealerList() {
		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;

		List<BCcDealerEO> dealerList = findAll(metadata, metadata.dealerNumber.asc());
		return dealerList;
	}

	@Override
	public BCcTransshipPointEO getTransshipPoint(BCcDataId aTransshipPointId) {
		BCcTransshipPointEO transshipPointEO = resolveData(BCcTransshipPointEO.class, aTransshipPointId, LockMode.NONE);
		return transshipPointEO;
	}

	@Override
	public BCcTransshipPointEO findTransshipPoint(String aTransshipPointCode) {
		BCcgTransshipPointEOMetadata metadata = BCcgTransshipPointEOMetadata.transshipPoint;
		HibernateQuery<BCcTransshipPointEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.transshipPointCode.eq(aTransshipPointCode));

		BCcTransshipPointEO transshipPointEO = findUniqueByQuery(query, false);

		return transshipPointEO;
	}

	@Override
	public BCcTransshipPointEO insertTransshipPoint(BCcTransshipPointEO aTransshipPointEO) {
		BCcTransshipPointEO transshipPointEO = insertData(aTransshipPointEO, true);
		return transshipPointEO;
	}

	@Override
	public List<BCcTransshipPointEO> getTransshipPointList() {
		BCcgTransshipPointEOMetadata metadata = BCcgTransshipPointEOMetadata.transshipPoint;

		List<BCcTransshipPointEO> transshipPointList = findAll(metadata, metadata.transshipPointCode.desc());
		return transshipPointList;
	}

	@Override
	public BCcSystemConfigurationEO getSystemConfiguration() {
		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByPredicates(BCcgSystemConfigurationEOMetadata.systemConfiguration, true);
		return systemConfigurationEO;
	}

	@Override
	public String generatePromoteActionCode(Integer aYear) {
		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByPredicates(BCcgSystemConfigurationEOMetadata.systemConfiguration, true);

		Integer promoteActionNumber = systemConfigurationEO.getNextPromoteActionNumber();
		systemConfigurationEO.setNextPromoteActionNumber(++promoteActionNumber);

		return String.format("%d-%05d", aYear, promoteActionNumber);
	}

	/* Transaction */

	@Override
	public BCcTransactionEO getTransaction(BCcDataId aTransactionId, LockMode aLockMode) {
		BCcTransactionEO transactionEO = resolveData(BCcTransactionEO.class, aTransactionId, aLockMode);
		return transactionEO;
	}

	@Override
	public BCcTransactionEO insertTransaction(BCcTransactionEO aTransactionEO) {
		BCcTransactionEO transactionEO = insertData(aTransactionEO, true);
		return transactionEO;
	}

	@Override
	public void deleteTransaction(BCcTransactionEO aTransactionEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Arrays.asList(
						BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction,
						BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction,
						BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction,
						BCcgTocTextBlockTransactionEOMetadata.tocTextBlockTransaction,
						BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction),
				Arrays.asList(
						BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction.transaction.transactionId,
						BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction.transaction.transactionId,
						BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction.transaction.transactionId,
						BCcgTocTextBlockTransactionEOMetadata.tocTextBlockTransaction.transaction.transactionId,
						BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction.transaction.transactionId),
				aTransactionEO.getTransactionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aTransactionEO);
	}

	@Override
	public List<BCcTransactionEO> getTransactionList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgTransactionEOMetadata metadata = BCcgTransactionEOMetadata.transaction;
		HibernateQuery<BCcTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aCreateStartDate != null) {
			query.where(metadata.createDate.goe(aCreateStartDate));
		}
		if (aCreateEndDate != null) {
			query.where(metadata.createDate.loe(aCreateEndDate));
		}

		List<BCcTransactionEO> transactionList = findAll(query, aStartIndex, aRecordCount);
		return transactionList;
	}

}

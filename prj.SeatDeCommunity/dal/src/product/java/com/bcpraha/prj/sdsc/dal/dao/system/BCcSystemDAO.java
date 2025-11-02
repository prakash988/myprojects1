package com.bcpraha.prj.sdsc.dal.dao.system;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcgMemberEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcgSalesmanEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserStateHistoryEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgDepartmentEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgDistrictEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgExternalDwhUserEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgExternalDwhUserRoleEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgMailingListEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgMailingListItemEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgRegionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgSystemMessageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserAccountGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserAccountGroupItemEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserRoleDefinitionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserSessionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserSystemMessageEOMetadata;
import com.querydsl.core.BooleanBuilder;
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
	public BCcSystemConfigurationEO getSystemConfiguration() {
		BCcgSystemConfigurationEOMetadata systemConfigurationMetadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(systemConfigurationMetadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);
		return systemConfigurationEO;
	}

	/* Department */

	@Override
	public BCcDepartmentEO getDepartment(BCcDataId aDepartmentId) {
		BCcDepartmentEO departmentEO = resolveData(BCcDepartmentEO.class, aDepartmentId, LockMode.NONE);
		return departmentEO;
	}

	@Override
	public BCcDepartmentEO getDepartment(BCnDepartment aDepartment) {
		BCcgDepartmentEOMetadata departmentMetadata = BCcgDepartmentEOMetadata.bCcDepartmentEO1;
		HibernateQuery<BCcDepartmentEO> query = createDetachedQueryFrom(departmentMetadata);

		query.where(departmentMetadata.department.eq(aDepartment));

		BCcDepartmentEO departmentEO = findUniqueByQuery(query, true);
		return departmentEO;
	}

	/* User */

	@Override
	public BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode) {
		BCcUserEO userEO = resolveData(BCcUserEO.class, aUserId, aLockMode);
		return userEO;
	}

	@Override
	public BCcUserEO findUser(Integer aSsoPortalId, String aLoginName, boolean aCaseInsensitive) {
		BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(userMetadata);

		if (aSsoPortalId != null) {
			query.where(userMetadata.portalUserId.eq(aSsoPortalId));
		}

		if (aLoginName != null) {
			if (aCaseInsensitive) {
				query.where(userMetadata.loginName.likeIgnoreCase(aLoginName));
			}
			else {
				query.where(userMetadata.loginName.eq(aLoginName));
			}
		}

		BCcUserEO userEO = findUniqueByQuery(query, false);

		return userEO;
	}

	@Override
	public BCcUserEO findUser(String aEmail, BCnApplicationModule aApplicationModule) {
		BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(userMetadata);

		if (BCnApplicationModule.SALESMAN.equals(aApplicationModule)) {
			query.where(userMetadata.salesCompetitionEmail.eq(aEmail));
		}
		else if (BCnApplicationModule.DEALER.equals(aApplicationModule)) {
			query.where(userMetadata.dealerAwardEmail.eq(aEmail));
		}
		else {
			throw new IllegalArgumentException("Invalid application module!");
		}

		BCcUserEO locUserEO = findUniqueByQuery(query, false);
		return locUserEO;
	}

	@Override
	public BCcUserEO getCreateEntityUser(BCcCommonPersistentEO aCommonPersistentEO) {
		BCcDataId createUserId = aCommonPersistentEO.getCreateUserId();

		return findUserEO(createUserId);
	}

	@Override
	public BCcUserEO getChangeEntityUser(BCcCommonPersistentEO aCommonPersistentEO) {
		BCcDataId changeUserId = aCommonPersistentEO.getChangeUserId();

		return findUserEO(changeUserId);
	}

	private BCcUserEO findUserEO(BCcDataId aUserId) {
		BCcUserEO userEO = null;
		if (aUserId != null) {
			BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
			HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(userMetadata);
			query.where(userMetadata.userId.eq(aUserId));
			userEO = findUniqueByQuery(query, false);
		}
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
	public List<BCcUserEO> getUserList(
			BCcDataId aDepartmentId, Date aUserStateChangeStartDate, Date aUserStateChangeEndDate, BCnUserState... aUserState) {

		BCcgUserEOMetadata userMetadata = BCcgUserEOMetadata.user;
		HibernateQuery<BCcUserEO> query = createDetachedQueryFrom(userMetadata);

		if (aDepartmentId != null) {
			BCcgMemberEOMetadata memberMetadata = BCcgMemberEOMetadata.member;
			HibernateQuery<BCcMemberEO> subQuery = createDetachedQueryFrom(memberMetadata);

			subQuery.where(memberMetadata.department.departmentId.eq(aDepartmentId));
			subQuery.where(memberMetadata.user.userId.eq(userMetadata.userId));

			subQuery.select(memberMetadata.memberId);

			query.where(subQuery.exists());
		}
		if (aUserState != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(userMetadata.state, aUserState, true));
		}

		if (aUserStateChangeStartDate != null || aUserStateChangeEndDate != null) {
			query.where(userMetadata.stateChangedAt.between(aUserStateChangeStartDate, aUserStateChangeEndDate));
		}

		query.orderBy(userMetadata.lastName.asc());
		query.orderBy(userMetadata.firstName.asc());

		List<BCcUserEO> recordList = findAll(query);
		return recordList;

	}

	@Override
	public BCcUserStateHistoryEO insertUserStateHistory(BCcUserStateHistoryEO aUserStateHistoryEO) {
		BCcUserStateHistoryEO userStateHistoryEO = insertData(aUserStateHistoryEO, true);
		return userStateHistoryEO;
	}

	@Override
	public BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole) {
		BCcgUserRoleDefinitionEOMetadata userRoleDefinitionMetadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		HibernateQuery<BCcUserRoleDefinitionEO> query = createDetachedQueryFrom(userRoleDefinitionMetadata);

		query.where(userRoleDefinitionMetadata.userRole.eq(aUserRole));

		BCcUserRoleDefinitionEO userRoleDefinitionEO = findUniqueByQuery(query, true);
		return userRoleDefinitionEO;
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList() {
		BCcgUserRoleDefinitionEOMetadata userRoleDefinitionMetadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
		HibernateQuery<BCcUserRoleDefinitionEO> query = createDetachedQueryFrom(userRoleDefinitionMetadata);

		query.orderBy(userRoleDefinitionMetadata.userRoleName.asc());

		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = findAll(query);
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
	public BCcUserRegionEO insertUserRegion(BCcUserRegionEO aUserRegionEO) {
		BCcUserRegionEO userRegionEO = insertData(aUserRegionEO, true);
		userRegionEO.getUser().getUserRegionCollection().add(userRegionEO);
		return userRegionEO;
	}

	@Override
	public void deleteUserRegion(BCcUserRegionEO aUserRegionEO) {
		BCcUserEO userEO = aUserRegionEO.getUser();
		userEO.getUserRegionCollection().remove(aUserRegionEO);

		deleteData(aUserRegionEO);
	}

	@Override
	public BCcUserDistrictEO insertUserDistrict(BCcUserDistrictEO aUserDistrictEO) {
		BCcUserDistrictEO userDistrictEO = insertData(aUserDistrictEO, true);
		userDistrictEO.getUser().getUserDistrictCollection().add(userDistrictEO);
		return userDistrictEO;
	}

	@Override
	public void deleteUserDistrict(BCcUserDistrictEO aUserDistrictEO) {
		BCcUserEO userEO = aUserDistrictEO.getUser();
		userEO.getUserDistrictCollection().remove(aUserDistrictEO);

		deleteData(aUserDistrictEO);
	}

	@Override
	public BCcUserAccountGroupEO getUserAccountGroup(BCcDataId aUserAccountGroupId, LockMode aLockMode) {
		BCcUserAccountGroupEO userAccountGroupEO = resolveData(BCcUserAccountGroupEO.class, aUserAccountGroupId, aLockMode);
		return userAccountGroupEO;
	}

	@Override
	public BCcUserAccountGroupEO findUserAccountGroup(BCcDataId aDepartmentId, BCcDataId aUserId) {
		BCcgUserAccountGroupEOMetadata userAccountGroupMetadata = BCcgUserAccountGroupEOMetadata.userAccountGroup;
		HibernateQuery<BCcUserAccountGroupEO> query = createDetachedQueryFrom(userAccountGroupMetadata);

		appendUserAccountGroupQuery(
				query,
				userAccountGroupMetadata,
				aDepartmentId,
				null,
				List.of(aUserId),
				null,
				null,
				false);

		BCcUserAccountGroupEO userAccountGroupEO = findUniqueByQuery(query, false);
		return userAccountGroupEO;
	}

	@Override
	public BCcUserAccountGroupEO insertUserAccountGroup(BCcUserAccountGroupEO aUserAccountGroupEO) {
		BCcUserAccountGroupEO userAccountGroupEO = insertData(aUserAccountGroupEO, true);
		return userAccountGroupEO;
	}

	@Override
	public void deleteUserAccountGroup(BCcUserAccountGroupEO aUserAccountGroupEO) {
		deleteData(aUserAccountGroupEO);
	}

	@Override
	public List<BCcUserAccountGroupEO> getUserAccountGroupList(
			BCcDataId aDepartmentId,
			BCcDataId aMasterUserId,
			Collection<BCcDataId> aUserIdSet,
			Collection<BCcDataId> aSlaveUserIdCollection,
			BCcDataId aParentUserAccountGroupId,
			Boolean aParentUserGroupExist) {

		BCcgUserAccountGroupEOMetadata userAccountGroupMetadata = BCcgUserAccountGroupEOMetadata.userAccountGroup;
		HibernateQuery<BCcUserAccountGroupEO> query = createDetachedQueryFrom(userAccountGroupMetadata);

		appendUserAccountGroupQuery(
				query,
				userAccountGroupMetadata,
				aDepartmentId,
				aMasterUserId,
				aUserIdSet,
				aSlaveUserIdCollection,
				aParentUserAccountGroupId,
				aParentUserGroupExist);

		List<BCcUserAccountGroupEO> list = findAll(query);
		return list;
	}

	private void appendUserAccountGroupQuery(
			HibernateQuery<BCcUserAccountGroupEO> aQuery,
			BCcgUserAccountGroupEOMetadata aUserAccountGroupMetadata,
			BCcDataId aDepartmentId,
			BCcDataId aMasterUserId,
			Collection<BCcDataId> aUserIdSet,
			Collection<BCcDataId> aSlaveUserIdCollection,
			BCcDataId aParentUserAccountGroupId,
			Boolean aParentUserGroupExist) {

		if (aDepartmentId != null) {
			aQuery.where(aUserAccountGroupMetadata.department.departmentId.eq(aDepartmentId));
		}

		if (aMasterUserId != null) {
			aQuery.where(aUserAccountGroupMetadata.masterUserAccountGroupItem.user.userId.eq(aMasterUserId));
		}

		if (aUserIdSet != null) {
			BCcgUserAccountGroupItemEOMetadata userAccountGroupItemMetadata = BCcgUserAccountGroupItemEOMetadata.userAccountGroupItem;
			HibernateQuery<BCcUserAccountGroupItemEO> subQuery = createDetachedQueryFrom(userAccountGroupItemMetadata);

			subQuery.where(userAccountGroupItemMetadata.user.userId.in(aUserIdSet, false));
			subQuery.where(userAccountGroupItemMetadata.userAccountGroup.userAccountGroupId.eq(aUserAccountGroupMetadata.userAccountGroupId));

			subQuery.select(userAccountGroupItemMetadata.userAccountGroupItemId);

			aQuery.where(subQuery.exists());
		}

		if (aSlaveUserIdCollection != null) {
			aQuery.where(aUserAccountGroupMetadata.slaveUserAccountGroupItem.user.userId.in(
					aSlaveUserIdCollection, false));
		}

		if (aParentUserAccountGroupId != null) {
			aQuery.where(aUserAccountGroupMetadata.parentUserAccountGroup.userAccountGroupId.eq(aParentUserAccountGroupId));
		}

		if (aParentUserGroupExist != null) {
			if (aParentUserGroupExist) {
				aQuery.where(aUserAccountGroupMetadata.parentUserAccountGroup.isNotNull());
			}
			else {
				aQuery.where(aUserAccountGroupMetadata.parentUserAccountGroup.isNull());
			}
		}
	}

	@Override
	public List<BCiUserAccountGroupFlatItemOTO> getUserAccountGroupFlatItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcUserAccountGroupForGridQueryBuilder queryBuilder = new BCcUserAccountGroupForGridQueryBuilder();

		HibernateQuery<BCiUserAccountGroupFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiUserAccountGroupFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getUserAccountGroupCount(BCiDataFilterITO<?> aDataFilter) {
		BCcUserAccountGroupForGridQueryBuilder queryBuilder = new BCcUserAccountGroupForGridQueryBuilder();

		HibernateQuery<BCiUserAccountGroupFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	@Override
	public String generateUserAccountGroupNumber() {
		BCcgSystemConfigurationEOMetadata systemConfigurationMetadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(systemConfigurationMetadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String nextUserAccountGroupNumber = String.format("%05d", systemConfigurationEO.getNextUserAccountGroupNumber());
		systemConfigurationEO.setNextUserAccountGroupNumber(systemConfigurationEO.getNextUserAccountGroupNumber() + 1);

		return nextUserAccountGroupNumber;
	}

	@Override
	public BCcUserAccountGroupItemEO insertUserAccountGroupItem(BCcUserAccountGroupItemEO aUserAccountGroupItemEO) {
		BCcUserAccountGroupItemEO userAccountGroupItemEO = insertData(aUserAccountGroupItemEO, true);

		BCcUserAccountGroupEO userAccountGroupEO = aUserAccountGroupItemEO.getUserAccountGroup();
		userAccountGroupEO.getUserAccountGroupItemCollection().add(aUserAccountGroupItemEO);

		return userAccountGroupItemEO;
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
		BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(userSessionMetadata);

		query.where(userSessionMetadata.user.userId.eq(aUserId));

		List<BCcUserSessionEO> userSessionList = findAll(query);
		return userSessionList;
	}

	@Override
	public List<BCcUserSessionEO> getUserSessionList(
			BCcDataId aDepartmentId, BCcDataId[] aUserIds, Date aLastActivityStartDate, Date aLastActivityEndDate) {

		BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(userSessionMetadata);

		if (aDepartmentId != null) {
			query.where(userSessionMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aUserIds != null) {
			query.where(userSessionMetadata.user.userId.in(aUserIds, true));
		}

		if (aLastActivityStartDate != null) {
			query.where(userSessionMetadata.lastActivityAt.goe(aLastActivityStartDate));
		}
		if (aLastActivityEndDate != null) {
			query.where(userSessionMetadata.lastActivityAt.loe(aLastActivityEndDate));
		}

		List<BCcUserSessionEO> userSessionList = findAll(query);
		return userSessionList;
	}

	@Override
	public Long getUserLoginCount(
			BCcDataId aDepartmentId, BCnApplicationModule aApplicationModule, Date aLoginStartDate, Date aLoginEndDate) {

		Long loginCount;
		if (aApplicationModule == null) {
			loginCount = getUserSessionCount(aDepartmentId, BCnApplicationModule.COMMUNITY, aLoginStartDate, aLoginEndDate);
		}
		else {
			loginCount = getUserSessionCount(aDepartmentId, aApplicationModule, aLoginStartDate, aLoginEndDate);
		}

		return loginCount;
	}

	@Override
	public Long getLoggedUserCount(
			BCcDataId aDepartmentId,
			BCnApplicationModule aApplicationModule,
			Date aLoginStartDate,
			Date aLoginEndDate,
			boolean aOnlySalesman) {

		Long loggedUserCount;
		if (aApplicationModule == null) {
			loggedUserCount = getLoggedUserSessionCount(
					aDepartmentId, BCnApplicationModule.COMMUNITY, aLoginStartDate, aLoginEndDate, aOnlySalesman);
		}
		else {
			loggedUserCount = getLoggedUserSessionCount(aDepartmentId, aApplicationModule, aLoginStartDate, aLoginEndDate, aOnlySalesman);
		}

		return loggedUserCount;
	}

	/**
	 * Gets the number of user sessions
	 *
	 * @param aDepartmentId the department id
	 * @param aApplicationModule the application module
	 * @param aLoginStartDate the start date of the user login
	 * @param aLoginEndDate the end date of the user login
	 * @return the number of user sessions
	 */
	private Long getUserSessionCount(
			BCcDataId aDepartmentId, BCnApplicationModule aApplicationModule, Date aLoginStartDate, Date aLoginEndDate) {

		BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(userSessionMetadata);

		appendUserSessionConditions(query, userSessionMetadata, aDepartmentId, aApplicationModule, aLoginStartDate, aLoginEndDate, false);

		Long count = getCount(query);
		return count;
	}

	private Long getLoggedUserSessionCount(
			BCcDataId aDepartmentId, BCnApplicationModule aApplicationModule, Date aLoginStartDate, Date aLoginEndDate, boolean aOnlySalesmen) {

		BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(userSessionMetadata);

		appendUserSessionConditions(
				query, userSessionMetadata, aDepartmentId, aApplicationModule, aLoginStartDate, aLoginEndDate, aOnlySalesmen);

		Long count = findUniqueByQuery(query.select(userSessionMetadata.user.userId.countDistinct()), false);
		return count == null ? 0L : count;
	}

	private void appendUserSessionConditions(
			HibernateQuery<BCcUserSessionEO> aQuery,
			BCcgUserSessionEOMetadata aUserSessionMetadata,
			BCcDataId aDepartmentId,
			BCnApplicationModule aApplicationModule,
			Date aLoginStartDate,
			Date aLoginEndDate,
			boolean aOnlySalesmen) {

		if (aDepartmentId != null) {
			aQuery.where(aUserSessionMetadata.department.departmentId.eq(aDepartmentId));
		}

		if (aApplicationModule != null) {
			aQuery.where(aUserSessionMetadata.applicationModule.eq(aApplicationModule));
		}

		if (aOnlySalesmen) {
			BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
			HibernateQuery<BCcSalesmanEO> subQuery = createDetachedQueryFrom(salesmanMetadata);

			subQuery.where(salesmanMetadata.salesmanId.eq(aUserSessionMetadata.user.userId));

			subQuery.select(salesmanMetadata.salesmanId);

			aQuery.where(subQuery.exists());
		}

		if (aLoginStartDate != null) {
			aQuery.where(aUserSessionMetadata.loginDate.goe(aLoginStartDate));
		}
		if (aLoginEndDate != null) {
			aQuery.where(aUserSessionMetadata.loginDate.loe(aLoginEndDate));
		}
	}

	@Override
	public BCcExternalDwhUserEO findExternalUser(Integer aPortalUserId) {
		BCcgExternalDwhUserEOMetadata externalDwhUserMetadata = BCcgExternalDwhUserEOMetadata.externalDwhUser;
		HibernateQuery<BCcExternalDwhUserEO> query = createDetachedQueryFrom(externalDwhUserMetadata);

		query.where(externalDwhUserMetadata.portalUserIdent.eq(aPortalUserId));

		BCcExternalDwhUserEO externalDwhUserEO = findUniqueByQuery(query, false);
		return externalDwhUserEO;
	}

	@Override
	public BCcExternalDwhUserEO findExternalUserBySessionId(Integer aSessionId) {
		BCcgExternalDwhUserEOMetadata externalDwhUserMetadata = BCcgExternalDwhUserEOMetadata.externalDwhUser;
		HibernateQuery<BCcExternalDwhUserEO> query = createDetachedQueryFrom(externalDwhUserMetadata);

		query.where(externalDwhUserMetadata.userSessionId.eq(aSessionId));

		BCcExternalDwhUserEO externalDwhUserEO = findUniqueByQuery(query, false);
		return externalDwhUserEO;
	}

	@Override
	public List<BCcExternalDwhUserEO> getExternalUserList(BCnUserRole aUserRole) {
		BCcgExternalDwhUserEOMetadata externalDwhUserMetadata = BCcgExternalDwhUserEOMetadata.externalDwhUser;
		HibernateQuery<BCcExternalDwhUserEO> query = createDetachedQueryFrom(externalDwhUserMetadata);

		if (aUserRole != null) {
			BCcgExternalDwhUserRoleEOMetadata externalDwhUserRoleMetadata = BCcgExternalDwhUserRoleEOMetadata.externalDwhUserRole;
			HibernateQuery<BCcExternalDwhUserRoleEO> subQuery = createDetachedQueryFrom(externalDwhUserRoleMetadata);

			subQuery.where(externalDwhUserRoleMetadata.userRole.eq(aUserRole));
			subQuery.where(externalDwhUserRoleMetadata.portalUserIdent.eq(externalDwhUserMetadata.portalUserIdent));

			subQuery.select(externalDwhUserRoleMetadata.primaryKey);

			query.where(subQuery.exists());
		}

		List<BCcExternalDwhUserEO> externalUserList = findAll(query);
		return externalUserList;
	}

	@Override
	public List<BCnUserRole> getExternalUserRoleList(Integer aPortalUserId, BCnUserRole... aUserRoles) {
		BCcgExternalDwhUserRoleEOMetadata externalDwhUserRoleMetadata = BCcgExternalDwhUserRoleEOMetadata.externalDwhUserRole;
		HibernateQuery<BCcExternalDwhUserRoleEO> query = createDetachedQueryFrom(externalDwhUserRoleMetadata);

		query.where(externalDwhUserRoleMetadata.portalUserIdent.eq(aPortalUserId));

		if (aUserRoles != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(externalDwhUserRoleMetadata.userRole, aUserRoles, true));
		}

		List<BCnUserRole> userRoleList = findAll(query.select(externalDwhUserRoleMetadata.userRole));
		return userRoleList;
	}

	@Override
	public Long getExternalUserCount(Boolean aIsActive, BCnUserRole... aUserRoles) {
		BCcgExternalDwhUserEOMetadata externalDwhUserMetadata = BCcgExternalDwhUserEOMetadata.externalDwhUser;
		HibernateQuery<BCcExternalDwhUserEO> query = createDetachedQueryFrom(externalDwhUserMetadata);

		if (aIsActive != null) {
			query.where(externalDwhUserMetadata.active.eq(aIsActive));
		}

		if (aUserRoles != null) {
			BCcgExternalDwhUserRoleEOMetadata externalDwhUserRoleMetadata = BCcgExternalDwhUserRoleEOMetadata.externalDwhUserRole;
			HibernateQuery<BCcExternalDwhUserRoleEO> subQuery = createDetachedQueryFrom(externalDwhUserRoleMetadata);

			subQuery.where(BCsQueryPredicateUtils.createInPredicate(externalDwhUserRoleMetadata.userRole, aUserRoles, true));
			subQuery.where(externalDwhUserRoleMetadata.portalUserIdent.eq(externalDwhUserMetadata.portalUserIdent));

			subQuery.select(externalDwhUserRoleMetadata.primaryKey);

			query.where(subQuery.exists());
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId) {
		BCcgUserSystemMessageEOMetadata userSystemMessageMetadata = BCcgUserSystemMessageEOMetadata.userSystemMessage;
		HibernateQuery<BCcUserSystemMessageEO> query = createDetachedQueryFrom(userSystemMessageMetadata);

		query.where(userSystemMessageMetadata.user.userId.eq(aUserId));
		query.where(userSystemMessageMetadata.systemMessage.systemMessageId.eq(aSystemMessageId));

		BCcUserSystemMessageEO userSystemMessageEO = findUniqueByQuery(query, false);
		return userSystemMessageEO;

	}

	@Override
	public BCcSystemMessageEO findLastSystemMessage(BCcDataId aDepartmentId, BCnCompetitionGroupType aCompetitionGroupType) {
		BCcgSystemMessageEOMetadata systemMessageMetadata = BCcgSystemMessageEOMetadata.systemMessage;
		HibernateQuery<BCcSystemMessageEO> query = createDetachedQueryFrom(systemMessageMetadata);

		query.where(systemMessageMetadata.department.departmentId.eq(aDepartmentId));
		query.where(systemMessageMetadata.competitionGroupType.eq(aCompetitionGroupType));
		query.where(systemMessageMetadata.active.isTrue());

		BCcSystemMessageEO systemMessageEO = findUniqueByQuery(query, false);
		return systemMessageEO;
	}

	@Override
	public BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO) {
		BCcUserSystemMessageEO userSystemMessageEO = insertData(aUserSystemMessageEO, true);
		return userSystemMessageEO;
	}

	@Override
	public BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId, LockMode aLockMode) {
		BCcSystemMessageEO systemMessageEO = resolveData(BCcSystemMessageEO.class, aSystemMessageId, aLockMode);
		return systemMessageEO;
	}

	/* Region */

	@Override
	public BCcRegionEO getRegion(BCcDataId aRegionId, LockMode aLockMode) {
		BCcRegionEO regionEO = resolveData(BCcRegionEO.class, aRegionId, aLockMode);
		return regionEO;
	}

	@Override
	public BCcRegionEO findRegion(String aRegionCode) {
		BCcgRegionEOMetadata regionMetadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(regionMetadata);

		query.where(regionMetadata.regionCode.eq(aRegionCode));

		BCcRegionEO regionEO = findUniqueByQuery(query, false);
		return regionEO;
	}

	@Override
	public BCcRegionEO findRegion(Long aExternalRegionIdent) {
		BCcgRegionEOMetadata regionMetadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(regionMetadata);

		query.where(regionMetadata.externalRegionIdent.eq(aExternalRegionIdent));

		BCcRegionEO regionEO = findUniqueByQuery(query, false);
		return regionEO;
	}

	@Override
	public BCcRegionEO insertRegion(BCcRegionEO aRegionEO) {
		BCcRegionEO regionEO = insertData(aRegionEO, true);
		return regionEO;
	}

	@Override
	public List<BCcRegionEO> getRegionList(String aSearchPattern) {
		BCcgRegionEOMetadata regionMetadata = BCcgRegionEOMetadata.region;
		HibernateQuery<BCcRegionEO> query = createDetachedQueryFrom(regionMetadata);

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			BooleanBuilder disjunction = new BooleanBuilder();

			disjunction.or(regionMetadata.regionName.startsWithIgnoreCase(aSearchPattern));
			disjunction.or(regionMetadata.regionCode.startsWithIgnoreCase(aSearchPattern));

			query.where(disjunction.getValue());
		}

		List<BCcRegionEO> list = findAll(query);
		return list;
	}


	/* District */

	@Override
	public BCcDistrictEO getDistrict(BCcDataId aDistrictId, LockMode aLockMode) {
		BCcDistrictEO districtEO = resolveData(BCcDistrictEO.class, aDistrictId, aLockMode);
		return districtEO;
	}

	@Override
	public BCcDistrictEO findDistrict(String aDistrictCode) {
		BCcgDistrictEOMetadata districtMetadata = BCcgDistrictEOMetadata.district;
		HibernateQuery<BCcDistrictEO> query = createDetachedQueryFrom(districtMetadata);

		query.where(districtMetadata.districtCode.eq(aDistrictCode));

		BCcDistrictEO districtEO = findUniqueByQuery(query, false);
		return districtEO;
	}

	@Override
	public BCcDistrictEO findDistrict(Long aExternalDistrictIdent) {
		BCcgDistrictEOMetadata districtMetadata = BCcgDistrictEOMetadata.district;
		HibernateQuery<BCcDistrictEO> query = createDetachedQueryFrom(districtMetadata);

		query.where(districtMetadata.externalDistrictIdent.eq(aExternalDistrictIdent));

		BCcDistrictEO districtEO = findUniqueByQuery(query, false);
		return districtEO;

	}

	@Override
	public BCcDistrictEO insertDistrict(BCcDistrictEO aDistrictEO) {
		BCcDistrictEO districtEO = insertData(aDistrictEO, true);
		return districtEO;
	}

	@Override
	public List<BCcDistrictEO> getDistrictList(String aSearchPattern) {
		BCcgDistrictEOMetadata districtMetadata = BCcgDistrictEOMetadata.district;
		HibernateQuery<BCcDistrictEO> query = createDetachedQueryFrom(districtMetadata);

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			BooleanBuilder disjunction = new BooleanBuilder();

			disjunction.or(districtMetadata.districtName.startsWithIgnoreCase(aSearchPattern));
			disjunction.or(districtMetadata.districtCode.startsWithIgnoreCase(aSearchPattern));

			query.where(disjunction.getValue());
		}

		List<BCcDistrictEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcUserSessionEO> getUserSessionList(
			BCcDataId aDepartmentId,
			BCcDataId aUserId,
			BCnApplicationModule aApplicationModule,
			Integer aStartIndex,
			Integer aRecordCount,
			Boolean aAscendingLoginDataOrder) {

		BCcgUserSessionEOMetadata userSessionMetadata = BCcgUserSessionEOMetadata.userSession;
		HibernateQuery<BCcUserSessionEO> query = createDetachedQueryFrom(userSessionMetadata);

		if (aDepartmentId != null) {
			query.where(userSessionMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aUserId != null) {
			query.where(userSessionMetadata.user.userId.eq(aUserId));
		}
		if (aApplicationModule != null) {
			query.where(userSessionMetadata.applicationModule.eq(aApplicationModule));
		}

		if (aAscendingLoginDataOrder != null) {
			if (aAscendingLoginDataOrder) {
				query.orderBy(userSessionMetadata.loginDate.asc());
			}
			else {
				query.orderBy(userSessionMetadata.loginDate.desc());
			}
		}

		List<BCcUserSessionEO> list = findAll(query, aStartIndex, aRecordCount);
		return list;
	}

	@Override
	public BCcMailingListEO findMailingList(BCcDataId aDepartmentId, BCnMailingListType aMailingListType) {
		BCcgMailingListEOMetadata mailingListMetadata = BCcgMailingListEOMetadata.mailingList;
		HibernateQuery<BCcMailingListEO> query = createDetachedQueryFrom(mailingListMetadata);

		query.where(mailingListMetadata.department.departmentId.eq(aDepartmentId));
		query.where(mailingListMetadata.mailingListType.eq(aMailingListType));

		return findUniqueByQuery(query, false);
	}

	@Override
	public List<BCcMailingListEO> findMailingListsByEmail(String aEmail) {
		BCcgMailingListEOMetadata mailingListMetadata = BCcgMailingListEOMetadata.mailingList;
		BCcgMailingListItemEOMetadata mailingListItemEOMetadata = BCcgMailingListItemEOMetadata.mailingListItem;
		HibernateQuery<BCcMailingListEO> query = createDetachedQueryFrom(mailingListMetadata);

		query.join(mailingListMetadata.mailingListItemCollection, mailingListItemEOMetadata);
		query.where(mailingListItemEOMetadata.email.eq(aEmail));

		return findAll(query);
	}

	@Override
	public List<BCcMailingListItemEO> getMailingListItemList(BCcDataId aMailingListId, String aEmail) {
		BCcgMailingListItemEOMetadata mailingListItemMetadata = BCcgMailingListItemEOMetadata.mailingListItem;
		HibernateQuery<BCcMailingListItemEO> query = createDetachedQueryFrom(mailingListItemMetadata);

		if(aMailingListId != null) {
			query.where(mailingListItemMetadata.mailingList.mailingListId.eq(aMailingListId));
		}

		if (aEmail != null) {
			query.where(mailingListItemMetadata.email.equalsIgnoreCase(aEmail));
		}

		return findAll(query);
	}

	@Override
	public BCcEmailEO getEmail(BCcDataId aEmailId, LockMode aLockMode) {
		BCcEmailEO emailEO = resolveData(BCcEmailEO.class, aEmailId, aLockMode);
		return emailEO;
	}

	@Override
	public BCcEmailEO insertEmail(BCcEmailEO aEmailEO) {
		BCcEmailEO emailEO = insertData(aEmailEO, true);
		return emailEO;
	}

	@Override
	public void deleteEmail(BCcEmailEO aEmailEO) {
		deleteData(aEmailEO);
	}

	@Override
	public List<BCiMailingListFlatItemOTO> getMailingListFlatItemList(BCcDataId aMailingListId, BCiDataFilterITO<?> aDataFilter) {
		BCcMailingListItemQueryBuilder queryBuilder = new BCcMailingListItemQueryBuilder(aMailingListId);

		HibernateQuery<BCiMailingListFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiMailingListFlatItemOTO> list = findAll(query, aDataFilter);
		return list;

	}

	@Override
	public Long getMailingListCount(BCcDataId aMailingListId, BCiDataFilterITO<?> aDataFilter) {
		BCcMailingListItemQueryBuilder queryBuilder = new BCcMailingListItemQueryBuilder(aMailingListId);

		HibernateQuery<BCiMailingListFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcMailingListEO getMailingList(BCcDataId aMailingListId, LockMode aLockMode) {
		return resolveData(BCcMailingListEO.class, aMailingListId, aLockMode);
	}

	@Override
	public BCcMailingListItemEO getMailingListItem(BCcDataId aMailingListItemId, LockMode aLockMode) {
		return resolveData(BCcMailingListItemEO.class, aMailingListItemId, aLockMode);
	}

	@Override
	public BCcMailingListItemEO insertMailingListItem(BCcMailingListItemEO aMailingListItem) {
		BCcMailingListItemEO mailingListItem = insertData(aMailingListItem, true);
		mailingListItem.getMailingList().getMailingListItemCollection().add(mailingListItem);
		return mailingListItem;
	}

	@Override
	public void deleteMailingListItem(BCcMailingListItemEO aMailingListItem) {
		aMailingListItem.getMailingList().getMailingListItemCollection().remove(aMailingListItem);
		deleteData(aMailingListItem);
	}

}

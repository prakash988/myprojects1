package com.bcpraha.prj.sdsc.dal.dao.participation;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcgAgreementEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcgDealerAgreementEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcgUserAgreementEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcgSalesmanEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgExternalDwhUserRoleEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcParticipationDAO}
 * </p>
 * <p>
 * Description: Participation DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/11/2020 19:37
 */
@Repository
public class BCcParticipationDAO extends BCcCommonDAO implements BCiParticipationDAO {

	@Override
	public BCcAgreementEO findLastAgreement(
			BCcDataId aDepartmentId,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnAgreementType aAgreementType) {
		BCcgAgreementEOMetadata metadata = BCcgAgreementEOMetadata.agreement;
		HibernateQuery<BCcAgreementEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.department.departmentId.eq(aDepartmentId));
		query.where(metadata.competitionGroupType.eq(aCompetitionGroupType));
		query.where(metadata.agreementType.eq(aAgreementType));
		query.where(metadata.active.isTrue());

		query.orderBy(metadata.agreementId.desc());

		List<BCcAgreementEO> list = findAll(query, null, 1);

		if (list.isEmpty()) {
			return null;
		}
		else {
			return list.get(0);
		}
	}

	@Override
	public BCcAgreementEO getAgreement(BCcDataId aAgreementId, LockMode aLockMode) {
		BCcAgreementEO agreementEO = resolveData(BCcAgreementEO.class, aAgreementId, aLockMode);
		return agreementEO;
	}

	@Override
	public BCcUserAgreementEO findUserAgreement(BCcDataId aAgreementId, BCcDataId aUserId) {
		BCcgUserAgreementEOMetadata metadata = BCcgUserAgreementEOMetadata.userAgreement;
		HibernateQuery<BCcUserAgreementEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.user.userId.eq(aUserId));
		query.where(metadata.agreement.agreementId.eq(aAgreementId));

		BCcUserAgreementEO userAgreementEO = findUniqueByQuery(query, false);
		return userAgreementEO;
	}

	@Override
	public BCcUserAgreementEO findUserActiveAgreement(
			BCcDataId aDepartmentId,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCcDataId aUserId) {

		BCcgUserAgreementEOMetadata metadata = BCcgUserAgreementEOMetadata.userAgreement;
		HibernateQuery<BCcUserAgreementEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.agreement.department.departmentId.eq(aDepartmentId));
		query.where(metadata.user.userId.eq(aUserId));
		query.where(metadata.agreement.competitionGroupType.eq(aCompetitionGroupType));
		query.where(metadata.agreement.active.isTrue());

		BCcUserAgreementEO userAgreementEO = findUniqueByQuery(query, false);
		return userAgreementEO;
	}

	@Override
	public BCcUserAgreementEO insertUserAgreement(BCcUserAgreementEO aUserAgreementEO) {
		BCcUserAgreementEO userAgreementEO = insertData(aUserAgreementEO, true);
		return userAgreementEO;
	}

	@Override
	public Long getUserAgreementCount(
			BCcDataId aAgreementId, Collection<BCcDataId> aUserIdCollection, Date aAcceptanceDateStartDate, Date aAcceptanceDateEndDate) {

		BCcgUserAgreementEOMetadata metadata = BCcgUserAgreementEOMetadata.userAgreement;
		HibernateQuery<BCcUserAgreementEO> query = createDetachedQueryFrom(metadata);

		if (aAgreementId != null) {
			query.where(metadata.agreement.agreementId.eq(aAgreementId));
		}

		if (aUserIdCollection != null) {
			query.where(metadata.user.userId.in(aUserIdCollection, false));
		}

		if (aAcceptanceDateStartDate != null || aAcceptanceDateEndDate != null) {
			query.where(metadata.acceptanceDate.between(aAcceptanceDateStartDate, aAcceptanceDateEndDate));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcDealerAgreementEO findDealerAgreement(BCcDataId aAgreementId, BCcDataId aDealerId) {
		BCcgDealerAgreementEOMetadata metadata = BCcgDealerAgreementEOMetadata.dealerAgreement;
		HibernateQuery<BCcDealerAgreementEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.eq(aDealerId));
		query.where(metadata.agreement.agreementId.eq(aAgreementId));

		BCcDealerAgreementEO dealerAgreementEO = findUniqueByQuery(query, false);
		return dealerAgreementEO;
	}

	@Override
	public BCcDealerAgreementEO findDealerActiveAgreement(
			BCcDataId aDepartmentId,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCcDataId aDealerId) {

		BCcgDealerAgreementEOMetadata metadata = BCcgDealerAgreementEOMetadata.dealerAgreement;
		HibernateQuery<BCcDealerAgreementEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.eq(aDealerId));
		query.where(metadata.agreement.competitionGroupType.eq(aCompetitionGroupType));
		query.where(metadata.agreement.active.isTrue());
		query.where(metadata.agreement.department.departmentId.eq(aDepartmentId));

		BCcDealerAgreementEO dealerAgreementEO = findUniqueByQuery(query, false);
		return dealerAgreementEO;
	}

	@Override
	public BCcDealerAgreementEO insertDealerAgreement(BCcDealerAgreementEO aDealerAgreementEO) {
		BCcDealerAgreementEO dealerAgreementEO = insertData(aDealerAgreementEO, true);
		return dealerAgreementEO;
	}

	@Override
	public void deleteDealerAgreement(BCcDealerAgreementEO aDealerAgreementEO) {
		deleteData(aDealerAgreementEO);
	}

	@Override
	public Long getLastAcceptedAgreementUserCount(
			BCcDataId aDepartmentId,
			Boolean aIsSalesman,
			BCnSalesmanType aSalesmanType,
			Date aAgreementAcceptanceStartDate,
			Date aAgreementAcceptanceEndDate,
			Boolean aIsADealer,
			BCnUserState aUserState,
			BCnUserRole... aUserRoles) {

		if ((aSalesmanType != null) || (aIsADealer != null)) {
			if (!Boolean.TRUE.equals(aIsSalesman)) {
				throw new IllegalArgumentException("The salesman type or A-dealer condition is used but the IsSalesman condition is not true!");
			}
		}

		BCcgUserAgreementEOMetadata userAgreementMetadata = BCcgUserAgreementEOMetadata.userAgreement;
		HibernateQuery<BCcUserAgreementEO> query = createDetachedQueryFrom(userAgreementMetadata);

		query.where(userAgreementMetadata.agreement.competitionGroupType.eq(BCnCompetitionGroupType.SALESMAN_COMPETITION));
		query.where(userAgreementMetadata.agreement.active.isTrue());

		if (aAgreementAcceptanceStartDate != null || aAgreementAcceptanceEndDate != null) {
			query.where(userAgreementMetadata.acceptanceDate.between(aAgreementAcceptanceStartDate, aAgreementAcceptanceEndDate));
		}

		if (aIsSalesman != null) {
			BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
			HibernateQuery<BCcSalesmanEO> salesmanQuery = createDetachedQueryFrom(salesmanMetadata);

			salesmanQuery.select(salesmanMetadata.salesmanId);

			if (aSalesmanType != null) {
				salesmanQuery.where(salesmanMetadata.salesmanType.eq(aSalesmanType));
			}

			if (aIsADealer != null) {
				salesmanQuery.where(salesmanMetadata.dealer.isADealer.eq(aIsADealer));
			}

			salesmanQuery.where(salesmanMetadata.salesmanId.eq(userAgreementMetadata.user.userId));

			if (aIsSalesman) {
				query.where(salesmanQuery.exists());
			}
			else {
				query.where(salesmanQuery.notExists());
			}
		}

		if (aUserState != null || (aUserRoles != null && aUserRoles.length > 0)) {
			if (aUserState != null) {
				query.where(userAgreementMetadata.user.state.eq(aUserState));
			}
			if (aUserRoles != null && aUserRoles.length > 0) {
				BCcgExternalDwhUserRoleEOMetadata externalDwhUserRoleMetadata = BCcgExternalDwhUserRoleEOMetadata.externalDwhUserRole;
				HibernateQuery<BCcExternalDwhUserRoleEO> userRoleQuery = createDetachedQueryFrom(externalDwhUserRoleMetadata);

				userRoleQuery.select(externalDwhUserRoleMetadata.primaryKey);

				userRoleQuery.where(BCsQueryPredicateUtils.createInPredicate(externalDwhUserRoleMetadata.userRole, aUserRoles, true));
				userRoleQuery.where(externalDwhUserRoleMetadata.portalUserIdent.eq(userAgreementMetadata.user.portalUserId));

				query.where(userRoleQuery.exists());
			}
		}

		Long count = findUniqueByQuery(query.select(userAgreementMetadata.user.userId.countDistinct()), false);
		return count;
	}

	@Override
	public List<BCiUserItemOTO> getUserItemList(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter) {
		BCcUserForGridQueryBuilder queryBuilder = new BCcUserForGridQueryBuilder(aDepartmentId);
		HibernateQuery<BCiUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiUserItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getUserCount(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter) {
		BCcUserForGridQueryBuilder queryBuilder = new BCcUserForGridQueryBuilder(aDepartmentId);
		HibernateQuery<BCiUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}
}

package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanParticipationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCsCompetitionSecurityUtils}
 * </p>
 * <p>
 * Description: Common security utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 10. 2016 16:42:41
 */
public final class BCsCompetitionSecurityUtils {

	private static final Set<BCnUserRole> MANAGE_COMPETITION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.ADMINISTRATOR,
			BCnUserRole.SALES_COMPETITION_STAFF,
			BCnUserRole.REGIONAL_REPRESENTATIVE,
			BCnUserRole.DISTRICT_MANAGER));

	private static final Set<BCnUserRole> MANAGE_READONLY_COMPETITION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.ANALYST,
			BCnUserRole.SERVICE_PROVIDER,
			BCnUserRole.DEALER_MANAGING_DIRECTOR));

	private static final Set<BCnUserRole> TAKE_PART_IN_SALES_COMPETITION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.PRIVATE_SALESMAN,
			BCnUserRole.BUSINESS_SALESMAN,
			BCnUserRole.USED_CARS_SALESMAN));

	private static final Set<BCnUserRole> TAKE_GUEST_PART_IN_SALES_COMPETITION_USER_ROLE_SET = new HashSet<>(Collections.singletonList(
			BCnUserRole.SERVICE_CLERK));

	/**
	 * Validates access to the given competition for the user
	 *
	 * @param aDaoManager the DAO manager
	 * @param aSessionUser Session user
	 * @param aCompetitionEO Tested competition
	 * @param aSalesmanEO the salesman
	 * @param aAcceptedAgreement the flag
	 * @param aAcceptedParticipation the flag
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCompetitionAccess(
			BCiDaoManager aDaoManager,
			BCiSessionUser aSessionUser,
			BCcCompetitionEO aCompetitionEO,
			BCcSalesmanEO aSalesmanEO,
			Boolean aAcceptedAgreement,
			Boolean aAcceptedParticipation) {

		BCnSecurityAccessType competitionAccessType = validateCompetitionAccess(
				aDaoManager,
				aSessionUser,
				aCompetitionEO,
				aSalesmanEO,
				aAcceptedAgreement,
				aAcceptedParticipation,
				false);
		BCsCommonSecurityUtils.checkSecurityAccessType(competitionAccessType);
		return competitionAccessType;
	}

	/**
	 * Validates access to the given competition for the user
	 *
	 * @param aDaoManager the DAO manager
	 * @param aSessionUser Session user
	 * @param aCompetitionEO Tested competition
	 * @param aSalesmanEO the salesman
	 * @param aAcceptedAgreement the flag
	 * @param aAcceptedParticipation the flag
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCompetitionAccess(
			BCiDaoManager aDaoManager,
			BCiSessionUser aSessionUser,
			BCcCompetitionEO aCompetitionEO,
			BCcSalesmanEO aSalesmanEO,
			Boolean aAcceptedAgreement,
			Boolean aAcceptedParticipation,
			boolean aIsParent) {

		BCnSecurityAccessType departmentDependentDataAccess = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aCompetitionEO);
		BCnSecurityAccessType salesmanAccessType =
				aSalesmanEO != null ? BCsCommonSecurityUtils.validateSalesmanAccess(aSessionUser, aSalesmanEO) : BCnSecurityAccessType.IGNORE;
		BCnSecurityAccessType competitionAccessType = resolveCompetitionAccessType(
				aDaoManager,
				aSessionUser,
				aCompetitionEO,
				aSalesmanEO,
				aAcceptedAgreement,
				aAcceptedParticipation,
				aIsParent);

		competitionAccessType = BCsCommonSecurityUtils.resolveSecurityAccessType(
				departmentDependentDataAccess,
				salesmanAccessType,
				competitionAccessType);
		return competitionAccessType;
	}

	/**
	 * Resolves whether the competition is accessible
	 *
	 * @param aDaoManager the DAO manager
	 * @param aSessionUser Session user
	 * @param aCompetitionEO Tested competition
	 * @param aSalesmanEO the salesman
	 * @param aAcceptedAgreement the flag
	 * @param aAcceptedParticipation the flag
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveCompetitionAccessType(
			BCiDaoManager aDaoManager,
			BCiSessionUser aSessionUser,
			BCcCompetitionEO aCompetitionEO,
			BCcSalesmanEO aSalesmanEO,
			Boolean aAcceptedAgreement,
			Boolean aAcceptedParticipation,
			boolean aIsParent) {

		if (aIsParent) {
			return BCnSecurityAccessType.NONE;
		}

		if (aAcceptedAgreement != null) {
			boolean acceptedAgreement = aSessionUser.isCurrentLastAgreementAccepted();
			if (acceptedAgreement != aAcceptedAgreement) {
				return BCnSecurityAccessType.NONE;
			}
		}

		if (aCompetitionEO == null) {
			if (aAcceptedParticipation != null) {
				throw new IllegalArgumentException(
						"The competition is not specified but it's necessary for the evaluation of participation acceptance!");
			}
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (MANAGE_COMPETITION_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (MANAGE_READONLY_COMPETITION_USER_ROLE_SET.contains(userRole)) {
			return BCnSecurityAccessType.READ_ONLY;
		}
		else if (TAKE_PART_IN_SALES_COMPETITION_USER_ROLE_SET.contains(userRole)
				|| TAKE_GUEST_PART_IN_SALES_COMPETITION_USER_ROLE_SET.contains(userRole)) {
			if (aSalesmanEO != null) {
				if (!BCsObjectUtils.objectsEqual(aSalesmanEO.getSalesmanId(), aSessionUser.getUserId())) {
					return BCnSecurityAccessType.NONE;
				}
			}

			if (aCompetitionEO != null) {
				BCnCompetitionType competitionType = aCompetitionEO.getCompetitionType();
				if (!BCnCompetitionType.SALESMAN_CLUB.equals(competitionType) && !BCnCompetitionType.SALESMAN_SEASONAL.equals(competitionType)) {
					return BCnSecurityAccessType.NONE;
				}

				if (aAcceptedParticipation != null) {
					boolean acceptedParticipation = resolveSalesmanAcceptedParticipation(
							aDaoManager,
							aCompetitionEO.getCompetitionId(),
							aSessionUser.getUserId());
					if (acceptedParticipation != aAcceptedParticipation) {
						return BCnSecurityAccessType.NONE;
					}
				}
			}

			return BCnSecurityAccessType.WRITABLE;
		}
		else {
			return BCnSecurityAccessType.NONE;
		}
	}

	/**
	 * Resolves whether the salesman participation was already accepted
	 *
	 * @param aDaoManager the DAO manager
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return <code>true</code> if the salesman participation was accepted
	 */
	private static boolean resolveSalesmanAcceptedParticipation(BCiDaoManager aDaoManager, BCcDataId aCompetitionId, BCcDataId aSalesmanId) {

		BCiSalesCompetitionDAO salesCompetitionDAO = aDaoManager.getSalesCompetitionDAO();

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(aCompetitionId, aSalesmanId);
		return salesmanParticipationEO != null && salesmanParticipationEO.isActive();
	}

	/**
	 * Validates access to the given saleRegistration for the user
	 *
	 * @param aSessionUser Session user
	 * @param aSaleRegistrationEO Tested saleRegistration
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateSaleRegistrationAccess(
			BCiSessionUser aSessionUser,
			BCcSaleRegistrationEO aSaleRegistrationEO) {
		BCnSecurityAccessType saleRegistrationAccessType = validateSaleRegistrationAccess(aSessionUser, aSaleRegistrationEO, false);
		BCsCommonSecurityUtils.checkSecurityAccessType(saleRegistrationAccessType);
		return saleRegistrationAccessType;
	}

	/**
	 * Validates access to the given saleRegistration for the user
	 *
	 * @param aSessionUser Session user
	 * @param aSaleRegistrationEO Tested saleRegistration
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateSaleRegistrationAccess(
			BCiSessionUser aSessionUser,
			BCcSaleRegistrationEO aSaleRegistrationEO,
			boolean aIsParent) {

		BCnSecurityAccessType departmentDependentDataAccessType = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aSaleRegistrationEO);
		BCnSecurityAccessType saleRegistrationAccessType = BCsCommonSecurityUtils.validateSalesmanAccess(
				aSessionUser,
				aSaleRegistrationEO.getSalesman());

		saleRegistrationAccessType = BCsCommonSecurityUtils.resolveSecurityAccessType(
				saleRegistrationAccessType,
				departmentDependentDataAccessType);

		return saleRegistrationAccessType;
	}

}

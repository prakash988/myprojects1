package com.bcpraha.prj.sdsc.dal.dao.participation;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;

/**
 * <p>
 * Title: {@link BCiParticipationDAO}
 * </p>
 * <p>
 * Description: Participation DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 17.10.2016 16:46:21
 */
public interface BCiParticipationDAO extends BCiCommonDAO {

	/**
	 * Finds last agreement
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionGroupType competition group type
	 * @param aAgreementType agreement type
	 * @return agreement
	 */
	BCcAgreementEO findLastAgreement(BCcDataId aDepartmentId, BCnCompetitionGroupType aCompetitionGroupType, BCnAgreementType aAgreementType);

	/**
	 * Gets agreement
	 *
	 * @param aAgreementId the identifier of the agreement
	 * @param aLockMode lock mode
	 * @return agreement
	 */
	BCcAgreementEO getAgreement(BCcDataId aAgreementId, LockMode aLockMode);

	/**
	 * Finds user agreement
	 *
	 * @param aAgreementId the identifier of the agreement
	 * @param aUserId the identifier of the user
	 * @return user agreement
	 */
	BCcUserAgreementEO findUserAgreement(BCcDataId aAgreementId, BCcDataId aUserId);

	/**
	 * Finds the user active agreement
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionGroupType competition group type
	 * @param aUserId the identifier of the user
	 * @return the salesman agreement or <code>null</code>
	 */
	BCcUserAgreementEO findUserActiveAgreement(BCcDataId aDepartmentId, BCnCompetitionGroupType aCompetitionGroupType, BCcDataId aUserId);

	/**
	 * Inserts user agreement
	 *
	 * @param aUserAgreementEO the user agreement
	 * @return inserted user agreement
	 */
	BCcUserAgreementEO insertUserAgreement(BCcUserAgreementEO aUserAgreementEO);

	/**
	 * Gets user agreement count
	 *
	 * @param aAgreementId the identifier of the agreement
	 * @param aUserIdCollection the user id collection
	 * @param aAcceptanceDateStartDate acceptance start date
	 * @param aAcceptanceDateEndDate acceptance end date
	 * @return count
	 */
	Long getUserAgreementCount(
			BCcDataId aAgreementId,
			Collection<BCcDataId> aUserIdCollection,
			Date aAcceptanceDateStartDate,
			Date aAcceptanceDateEndDate);

	/**
	 * Finds the dealer agreement
	 *
	 * @param aAgreementId the identifier of the agreement
	 * @param aDealerId the identifier of the dealer
	 * @return dealer agreement
	 */
	BCcDealerAgreementEO findDealerAgreement(BCcDataId aAgreementId, BCcDataId aDealerId);

	/**
	 * Finds the dealer active agreement
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionGroupType competition group type
	 * @param aDealerId the identifier of the dealer
	 * @return the dealer agreement or <code>null</code>
	 */
	BCcDealerAgreementEO findDealerActiveAgreement(
			BCcDataId aDepartmentId,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCcDataId aDealerId);

	/**
	 * Inserts dealer agreement
	 *
	 * @param aDealerAgreementEO the dealer agreement
	 * @return the inserted dealer agreement
	 */
	BCcDealerAgreementEO insertDealerAgreement(BCcDealerAgreementEO aDealerAgreementEO);

	/**
	 * Deletes dealer agreement
	 *
	 * @param aDealerAgreementEO the dealer agreement
	 */
	void deleteDealerAgreement(BCcDealerAgreementEO aDealerAgreementEO);

	/**
	 * Gets user count
	 *
	 * @param aDepartmentId department id
	 * @param aIsSalesman Indicates whether the salesmen are considered
	 * @param aSalesmanType salesman type
	 * @param aAgreementAcceptanceStartDate agreement acceptance start date
	 * @param aAgreementAcceptanceEndDate agreement acceptance end date
	 * @param aIsADealer is "A" dealer
	 * @param aUserState the user state
	 * @param aUserRoles user roles
	 * @return salesman count
	 */
	Long getLastAcceptedAgreementUserCount(
			BCcDataId aDepartmentId,
			Boolean aIsSalesman,
			BCnSalesmanType aSalesmanType,
			Date aAgreementAcceptanceStartDate,
			Date aAgreementAcceptanceEndDate,
			Boolean aIsADealer,
			BCnUserState aUserState,
			BCnUserRole... aUserRoles);

	/**
	 * Gets list of user flat list
	 *
	 * @param aDepartmentId department id
	 * @param aDataFilter data filter
	 * @return user flat list
	 */
	List<BCiUserItemOTO> getUserItemList(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets user flat count
	 *
	 * @param aDepartmentId department id
	 * @param aDataFilter data filter
	 * @return user flat count
	 */
	Long getUserCount(BCcDataId aDepartmentId, BCiDataFilterITO<?> aDataFilter);
}

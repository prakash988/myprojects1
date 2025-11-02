package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberSearchQueryEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserStateHistoryEO;

/**
 * <p>
 * Title: {@link BCcSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 508 $
 * @date 16.3.2013 21:00:27
 */
@Service
public class BCcSystemCoreService extends BCcCommonCoreService implements BCiSystemCoreService {

	public static final String INVALID_EMAIL_PREFIX = "invalid.";

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	public void updateDbIndexes() {

		getTransactionalConcurrencyMediator().execute(() -> {
					BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
					systemDAO.initFullTextIndex();
				}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"System Core Services - Update Db Indexes."
		);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void cleanDatabase(int aTemporaryDataMaxAge) {

		Date createEndDate = resolveCreateEndDate(aTemporaryDataMaxAge);

		cleanTemporaryDocuments(createEndDate);
		cleanTemporaryImages(createEndDate);
	}

	/**
	 * Clean old temporary documents
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryDocuments(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		List<BCcDocumentEO> documentList = resourceDAO.getDocumentList(null, aCreateEndDate, null, true);
		for (BCcDocumentEO documentEO : documentList) {
			resourceDAO.deleteDocument(documentEO);
		}
	}

	/**
	 * Clean old temporary images
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryImages(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		List<BCcImageEO> imageList = resourceDAO.getImageList(null, aCreateEndDate, null, true);
		for (BCcImageEO imageEO : imageList) {
			resourceDAO.deleteImage(imageEO);
		}
	}

	/**
	 * Resolves "create" end date
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveCreateEndDate(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * aTemporaryDataMaxAge);
		return endDate;
	}

	@Override
	public void modifyUserState(
			BCiSessionUser aSessionUser, BCcDataId aUserId, BCnUserState aUserState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.PESSIMISTIC_WRITE);
		BCnUserState oldState = userEO.getState();

		if (BCsObjectUtils.objectsEqual(oldState, aUserState)) {
			return;
		}

		BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		userEO.setState(aUserState);
		userEO.setStateChangedAt(currentDate);

		BCcUserStateHistoryEO userStateHistoryEO = new BCcUserStateHistoryEO();
		userStateHistoryEO.setUser(userEO);
		userStateHistoryEO.setState(userEO.getState());
		userStateHistoryEO.setChangedBy(currentUserEO);
		userStateHistoryEO.setChangedAt(currentDate);

		systemDAO.insertUserStateHistory(userStateHistoryEO);

		if (BCnUserState.ACTIVE.equals(aUserState)) {
			restoreInvalidatedSalesCompetitionEmail(userEO);
		}
		else if (BCnUserState.INACTIVE.equals(aUserState)) {
			invalidateSalesCompetitionEmail(userEO);
		}
		else if (BCnUserState.WITHDRAWN.equals(aUserState)) {
			deleteUserPersonalData(userEO);
		}

	}

	private void invalidateSalesCompetitionEmail(BCcUserEO aUserEO) {
		String salesCompetitionEmail = aUserEO.getSalesCompetitionEmail();
		if (!StringUtils.isEmpty(salesCompetitionEmail)) {
			aUserEO.setSalesCompetitionEmail(INVALID_EMAIL_PREFIX + salesCompetitionEmail);
		}
	}

	private void restoreInvalidatedSalesCompetitionEmail(BCcUserEO aUserEO) {
		String salesCompetitionEmail = aUserEO.getSalesCompetitionEmail();
		if (!StringUtils.isEmpty(salesCompetitionEmail) && StringUtils.startsWith(salesCompetitionEmail, INVALID_EMAIL_PREFIX)) {
			String restoredEmail = StringUtils.removeStart(salesCompetitionEmail, INVALID_EMAIL_PREFIX);
			aUserEO.setSalesCompetitionEmail(restoredEmail);
		}
	}

	private void deleteUserPersonalData(BCcUserEO aUserEO) {

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		aUserEO.setSalesCompetitionEmail(null);
		aUserEO.setDealerAwardEmail(null);

		List<BCcMemberEO> memberList = memberDAO.getMemberList(aUserEO.getUserId());
		for (BCcMemberEO memberEO : memberList) {
			deleteMemberData(memberEO);
		}
	}

	private void deleteMemberData(BCcMemberEO aMemberEO) {

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		aMemberEO.setImage(null);
		aMemberEO.setHobbyDescription(null);
		aMemberEO.setSignature(null);
		aMemberEO.setEmailNotificationType(BCnEmailNotificationType.NONE);

		List<BCcMemberSearchQueryEO> memberSearchQueryList = new ArrayList<>(aMemberEO.getMemberSearchQueryCollection());
		for (BCcMemberSearchQueryEO memberSearchQueryEO : memberSearchQueryList) {
			memberDAO.deleteMemberSearchQuery(memberSearchQueryEO);
		}

		List<BCcMemberContactEO> memberContactList = new ArrayList<>(aMemberEO.getMemberContactCollection());
		for (BCcMemberContactEO memberContactEO : memberContactList) {
			memberDAO.deleteMemberContact(memberContactEO);
		}

		List<BCcMemberContactEO> memberContactToMemberList = memberDAO.getMemberContactList(null, aMemberEO.getMemberId(), null, null);
		for (BCcMemberContactEO memberContactEO : memberContactToMemberList) {
			memberDAO.deleteMemberContact(memberContactEO);
		}
	}

	@Override
	public void updateSalesmanData() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		List<BCcDataId> salesmanIdList = getTransactionalConcurrencyMediator().execute(
				() -> salesmanDAO.getSalesmanIdList(null, null, null, null),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Getting salesman id list.");

		salesmanIdList.forEach(e -> getTransactionalConcurrencyMediator().execute(
				() -> updateSalesmanData(e),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Updates salesman [" + e + "] data"
		));
	}

	@Override
	public void updateSalesmanData(BCcDataId aSalesmanId) {
		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.PESSIMISTIC_WRITE);

		competitionProviders.assignSalesmanToGroups(salesmanEO.getSalesmanId());
		competitionProviders.evaluateSalesmanTrophies(salesmanEO.getSalesmanId());
		competitionProviders.evaluateSalesmanLotteries(salesmanEO.getSalesmanId());
	}

	@Override
	public boolean validateUserEmail(
			BCcDataId aUserId, String aNewUserEmail, BCnApplicationModule aApplicationModule, boolean aThrowException) {

		if ((aNewUserEmail == null) || (aNewUserEmail.length() == 0)) {
			throw new BCxInvalidDataException("User email is required!");
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO foundUserEO = systemDAO.findUser(aNewUserEmail, BCnApplicationModule.SALESMAN);
		if (foundUserEO != null) {
			if (!BCsObjectUtils.objectsEqual(aUserId, foundUserEO.getUserId())) {

				if (aThrowException) {
					throw new BCxLocalizableException(
							BCsLocalizator.getText(
									BCrgSDSCBundle.CORE_SYSTEM_INVALIDEMAILEXCEPTION,
									aNewUserEmail));
				}
				else {
					return false;
				}
			}
		}

		return true;

	}

	@Override
	public Set<BCcDataId> resolveGroupedSalesmanIdSet(BCcDataId aDepartmentId, BCcDataId aSalesmanId) {

		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		Set<BCcDataId> salesmanIdSet = resolveGroupedSalesmanIdSet(aDepartmentId, salesmanEO, false);
		return salesmanIdSet;
	}
}

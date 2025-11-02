package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCcgdUserReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCcgdUserReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanParticipationEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcParticipationTOResolver}
 * </p>
 * <p>
 * Description: Participation TO Resolver.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/11/2019 4:16 PM
 */

@Service
public class BCcParticipationTOResolver extends BCcCommonTOResolver implements BCiParticipationTOResolver {

	@Autowired
	private BCcParticipationTOHelper participationTOHelper;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	public BCiUserReportDataOTO resolveUserListReportData(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				currentDate,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				currentDate,
				currentDate,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> competitionKeyValueList =
				competitionList.stream()
						.filter(competition -> {
							if (competition.getMasterCompetition() == null) {
								BCiCompetitionProvider provider = competitionProviders.getProvider(competition.getCompetitionId());
								return provider.getCompetitionFeatureList().contains(BCnCompetitionFeature.PARTICIPATION_REQUIRED);
							}
							else {
								return false;
							}
						})
						.sorted(Comparator.comparing(BCcCompetitionEO::getSortOrder))
						.map(competition -> participationTOHelper.fillKeyValueOTO(
								new BCcgdKeyValueOTO<>(),
								competition.getCompetitionId(),
								competition.getCompetitionName()))
						.collect(Collectors.toList());

		BCcAgreementEO lastAgreementEO = participationDAO.findLastAgreement(
				aSessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.USER);
		List<BCcUserEO> userList = systemDAO.getUserList(aSessionUser.getCurrentDepartmentId(), null, null, BCnUserState.ACTIVE);
		List<BCiUserReportItemOTO> userReportItemList = new ArrayList<>();

		for (BCcUserEO userEO : userList) {

			List<BCnUserRole> userRoleList = systemDAO.getExternalUserRoleList(userEO.getPortalUserId(),
					BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN, BCnUserRole.USED_CARS_SALESMAN);

			BCcSalesmanEO salesmanEO = null;
			if (!userRoleList.isEmpty()) {
				salesmanEO = salesmanDAO.findSalesman(userEO.getUserId());
			}

			Map<BCcDataId, Date> salesmanCompetitionParticipationDateMap;

			if ((salesmanEO != null) && (!competitionKeyValueList.isEmpty())) {

				salesmanCompetitionParticipationDateMap = new HashMap<>();

				for (BCiKeyValueOTO<BCcDataId, String> competitionKeyValueOTO : competitionKeyValueList) {

					BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(
							competitionKeyValueOTO.getId(),
							salesmanEO.getSalesmanId());

					if ((salesmanParticipationEO != null) && (!salesmanParticipationEO.isCanceled())) {
						salesmanCompetitionParticipationDateMap.put(competitionKeyValueOTO.getId(), salesmanParticipationEO.getCreateDate());
					}
				}
			}
			else {
				salesmanCompetitionParticipationDateMap = Collections.emptyMap();
			}

			List<BCcUserSessionEO> userSessionList = systemDAO.getUserSessionList
					(
							aSessionUser.getCurrentDepartmentId(),
							userEO.getUserId(),
							BCnApplicationModule.COMMUNITY,
							-1,
							1,
							false);

			BCcUserSessionEO userSessionEO = userSessionList.isEmpty() ? null : userSessionList.get(0);
			BCcExternalDwhUserEO externalDwhUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
			BCcUserAgreementEO userAgreementEO =
					lastAgreementEO != null ? participationDAO.findUserAgreement(lastAgreementEO.getAgreementId(), userEO.getUserId()) : null;

			userReportItemList.add(participationTOHelper.fillUserReportItemOTO(
					new BCcgdUserReportItemOTO(),
					userEO,
					externalDwhUserEO,
					salesmanEO,
					userAgreementEO,
					salesmanCompetitionParticipationDateMap,
					userSessionEO,
					currentYear));
		}

		BCiUserReportDataOTO userReportDataOTO = participationTOHelper.fillUserReportDataOTO(
				new BCcgdUserReportDataOTO(),
				userReportItemList,
				competitionKeyValueList);

		return userReportDataOTO;
	}
}

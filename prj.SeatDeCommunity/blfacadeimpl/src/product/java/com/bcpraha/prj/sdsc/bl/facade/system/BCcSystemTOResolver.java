package com.bcpraha.prj.sdsc.bl.facade.system;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCcgdSalesmanContextSelectionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCcgdSystemMessageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2017 10:36
 */
@Service
public class BCcSystemTOResolver extends BCcCommonTOResolver implements BCiSystemTOResolver {

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getSalesmanList(
			String aSearchPattern, Boolean aActive, Boolean aSlaveUserAccountExist) {

		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();

		BCnUserState[] userStates = null;
		if (aActive != null) {
			userStates = (aActive) ? ArrayUtils.toArray(BCnUserState.ACTIVE) : ArrayUtils.toArray(BCnUserState.WITHDRAWN, BCnUserState.INACTIVE);
		}

		List<BCcSalesmanEO> salesmanList = salesmanDAO.getSalesmanList(
				aSearchPattern,
				userStates,
				null,
				aSlaveUserAccountExist,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = salesmanList.stream()
				.map(e -> systemTOHelper.fillSalesmanKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	public void resolveSalesmanContextSelectionWidgetConfiguration(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			Map<BCnWidgetType, BCnPermissionLevel> aWidgetPermissionLevelMap,
			Map<BCnWidgetType, BCiWidgetContextDataOTO> aWidgetContextMap) {

		BCnPermissionLevel permissionLevel = systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(aSessionUser);
		aWidgetPermissionLevelMap.put(BCnWidgetType.SALESMAN_CONTEXT_SELECTION, permissionLevel);

		if (aWidgetContextMap != null) {
			BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
			BCcCompetitionEO competitionEO = aCompetitionId != null ? competitionDAO.getCompetition(aCompetitionId, LockMode.NONE) : null;

			BCiSalesmanContextSelectionContextDataOTO salesmanContextSelectionContextDataOTO = systemTOHelper.fillSalesmanContextSelectionContextDataOTO(
					new BCcgdSalesmanContextSelectionContextDataOTO(),
					competitionEO);
			aWidgetContextMap.put(BCnWidgetType.SALESMAN_CONTEXT_SELECTION, salesmanContextSelectionContextDataOTO);
		}
	}

	@Override
	public BCcDataId resolveSalesmanId(BCiSessionUser aSessionUser, boolean aSalesmanExpected) {
		BCnPermissionLevel permissionLevel = systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(aSessionUser);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel) && aSessionUser.getCurrentEmulatedSalesmanId() != null) {
			return aSessionUser.getCurrentEmulatedSalesmanId();
		}

		if (aSessionUser.getCurrentSalesmanId() != null) {
			return aSessionUser.getCurrentSalesmanId();
		}

		if (aSalesmanExpected) {
			throw new IllegalStateException("No salesman has been found!");
		}
		else {
			return null;
		}
	}

	@Override
	public BCcSalesmanEO resolveSalesman(BCiSessionUser aSessionUser, boolean aSalesmanExpected) {
		BCcDataId salesmanId = resolveSalesmanId(aSessionUser, aSalesmanExpected);

		BCcSalesmanEO salesmanEO = null;
		if (salesmanId != null) {
			BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
			salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);
		}

		return salesmanEO;
	}

	@Override
	public BCiSystemMessageOTO resolveSystemMessage(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		// Check if the last agreement was confirmed.
		BCcAgreementEO lastAgreementEO = participationDAO.findLastAgreement(
				aSessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.USER);
		if (lastAgreementEO != null && lastAgreementEO.getSystemMessage() != null) {
			BCcUserAgreementEO userAgreementEO = participationDAO.findUserAgreement(lastAgreementEO.getAgreementId(), userEO.getUserId());

			if (userAgreementEO == null) {
				BCiSystemMessageOTO systemMessageOTO = systemTOHelper.fillSystemMessageOTO(
						new BCcgdSystemMessageOTO(),
						lastAgreementEO.getSystemMessage());

				return systemMessageOTO;
			}
		}

		// Check if the last system message was confirmed.
		BCcSystemMessageEO lastSystemMessageEO = systemDAO.findLastSystemMessage(
				aSessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION);
		if (lastSystemMessageEO != null) {
			BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(
					lastSystemMessageEO.getSystemMessageId(),
					aSessionUser.getUserId());

			if (userSystemMessageEO == null) {
				BCiSystemMessageOTO systemMessageOTO = systemTOHelper.fillSystemMessageOTO(
						new BCcgdSystemMessageOTO(),
						lastSystemMessageEO);
				return systemMessageOTO;
			}
		}

		return null;
	}
}

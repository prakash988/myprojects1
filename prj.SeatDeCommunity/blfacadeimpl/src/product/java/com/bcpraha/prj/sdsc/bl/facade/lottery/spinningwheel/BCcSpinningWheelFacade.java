package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxNotImplementedException;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelViewOTO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCcSpinningWheelFacade}
 * </p>
 * <p>
 * Description: Spinning wheel facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2024 15:05
 */
@Service
public class BCcSpinningWheelFacade extends BCcCommonFacade implements BCiSpinningWheelFacade {

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getSpinningWheelUrl(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);

		BCnPermissionLevel spinningWheelViewingPermissionLevel = competitionSecurityResolver.resolveSpinningWheelViewingPermissionLevel(
				sessionUser,
				aCompetitionId,
				salesmanId);

		if (!BCnPermissionLevel.ENABLED.equals(spinningWheelViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not access spinning wheel view!");
		}

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		String slotMachineLink = applicationLinkProvider.createSpinningWheelLink(
				aCompetitionId,
				salesmanId,
				competitionEO.getDepartment().getDepartment());

		return slotMachineLink;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSpinningWheelViewOTO getSpinningWheelView(BCcDataId aCompetitionId, BCcDataId aSalesmanId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSpinningWheelDataOTO getSpinningWheelData(BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSpinningWheelGameResultOTO playSpinningWheel(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSpinningWheelPrizeSelectionDataOTO getPrizeSelectionData(BCcDataId aLotteryDrawId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSpinningWheelPrizeParameterDataOTO getPrizeParameterData(BCcDataId aLotteryDrawId, BCcDataId aLotteryPrizeId) {
		throw new BCxNotImplementedException();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void selectSpinningWheelPrize(BCiSpinningWheelPrizeSelectionITO aSpinningWheelPrizeSelectionITO) {
		throw new BCxNotImplementedException();
	}
}

package com.bcpraha.prj.sdsc.bl.facade.competition;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesmanCompetitionStatus;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCigdCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCigdCompetitionOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCigdCompetitionOverviewOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;

/**
 * <p>
 * Title: {@link BCcCompetitionTOHelper}
 * </p>
 * <p>
 * Description: Competition TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 14:58
 */
@Service
public class BCcCompetitionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCompetitionContextDataOTO}
	 *
	 * @param aContextDataOTO TO to fill
	 * @param aCompetitionEO the competition EO
	 * @return filled TO
	 */
	public BCigdCompetitionContextDataOTO fillCompetitionContextDataOTO(
			BCigdCompetitionContextDataOTO aContextDataOTO,
			BCcCompetitionEO aCompetitionEO) {

		aContextDataOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aContextDataOTO.setCompetitionCode(aCompetitionEO.getCompetitionCode());
		aContextDataOTO.setCompetitionName(aCompetitionEO.getCompetitionName());

		return aContextDataOTO;
	}

	/**
	 * Fills {@link BCiCompetitionOverviewContextDataOTO}
	 *
	 * @param aCompetitionOverviewContextDataOTO TO to fill
	 * @param aCompetitionOverviewEO competition overview EO
	 * @return the filled TO
	 */
	public BCigdCompetitionOverviewContextDataOTO fillCompetitionOverviewContextDataOTO(
			BCigdCompetitionOverviewContextDataOTO aCompetitionOverviewContextDataOTO,
			BCcCompetitionOverviewEO aCompetitionOverviewEO) {

		fillCompetitionContextDataOTO(aCompetitionOverviewContextDataOTO, aCompetitionOverviewEO.getCompetition());
		aCompetitionOverviewContextDataOTO.setCompetitionOverviewId(aCompetitionOverviewEO.getCompetitionOverviewId());

		return aCompetitionOverviewContextDataOTO;
	}

	/**
	 * Fills {@link BCiCompetitionOverviewOTO}
	 *
	 * @param aCompetitionOverviewOTO TO to fill
	 * @param aCompetitionOverviewEO competition overview EO
	 * @param aIsDealerAgreementWarning dealer agreement warning
	 * @param aSalesmanCompetitionStatus salesman competition status
	 * @param aCompetitionViewingPermissionLevel competition viewing permission level
	 * @param aSalesmanStatusViewingPermissionLevel salesman status viewing permission level
	 * @return the filled TO
	 */
	public BCiCompetitionOverviewOTO fillCompetitionOverviewOTO(
			BCigdCompetitionOverviewOTO aCompetitionOverviewOTO,
			BCcCompetitionOverviewEO aCompetitionOverviewEO,
			boolean aIsDealerAgreementWarning,
			BCiSalesmanCompetitionStatus aSalesmanCompetitionStatus,
			BCnPermissionLevel aCompetitionViewingPermissionLevel,
			BCnPermissionLevel aSalesmanStatusViewingPermissionLevel) {

		BCcCompetitionEO competitionEO = aCompetitionOverviewEO.getCompetition();

		aCompetitionOverviewOTO.setCompetitionOverviewId(aCompetitionOverviewEO.getCompetitionOverviewId());
		aCompetitionOverviewOTO.setCompetitionOverviewName(aCompetitionOverviewEO.getCompetitionOverviewName());
		aCompetitionOverviewOTO.setOverviewType(aCompetitionOverviewEO.getCompetitionOverviewType());

		aCompetitionOverviewOTO.setCompetitionId(competitionEO.getCompetitionId());
		aCompetitionOverviewOTO.setCompetitionName(competitionEO.getCompetitionName());
		aCompetitionOverviewOTO.setCompetitionCode(competitionEO.getCompetitionCode());

		aCompetitionOverviewOTO.setDealerAgreementWarning(aIsDealerAgreementWarning);

		if (aSalesmanCompetitionStatus == null) {
			aCompetitionOverviewOTO.setPosition(null);
			aCompetitionOverviewOTO.setWinner(false);
			aCompetitionOverviewOTO.setSalesCount(null);
			aCompetitionOverviewOTO.setPoints(null);
			aCompetitionOverviewOTO.setCoins(null);
			aCompetitionOverviewOTO.setRemainingCoins(null);
			aCompetitionOverviewOTO.setRemainingPointsToWin(null);
			aCompetitionOverviewOTO.setRemainingPointsToWinLabel(null);
		}
		else {
			aCompetitionOverviewOTO.setPosition(aSalesmanCompetitionStatus.getPosition());
			aCompetitionOverviewOTO.setWinner(aSalesmanCompetitionStatus.isWinner());
			aCompetitionOverviewOTO.setSalesCount(aSalesmanCompetitionStatus.getSalesCount());
			aCompetitionOverviewOTO.setPoints(aSalesmanCompetitionStatus.getPoints());
			aCompetitionOverviewOTO.setCoins(aSalesmanCompetitionStatus.getCoins());
			aCompetitionOverviewOTO.setRemainingCoins(aSalesmanCompetitionStatus.getRemainingCoins());
			aCompetitionOverviewOTO.setRemainingPointsToWin(aSalesmanCompetitionStatus.getRemainingPointsToWin());
			aCompetitionOverviewOTO.setRemainingPointsToWinLabel(aSalesmanCompetitionStatus.getRemainingPointsToWinLabel());
		}

		aCompetitionOverviewOTO.setCompetitionViewingPermissionLevel(aCompetitionViewingPermissionLevel);
		aCompetitionOverviewOTO.setSalesmanStatusViewingPermissionLevel(aSalesmanStatusViewingPermissionLevel);
		return aCompetitionOverviewOTO;
	}

}

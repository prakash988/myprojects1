package com.bcpraha.prj.sdsc.bl.facade.competition.trophy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCigdTrophyOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCcgdImageInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCigdImageInfoOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;

/**
 * <p>
 * Title: {@link BCcTrophyTOHelper}
 * </p>
 * <p>
 * Description: Trophy TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:29 AM
 */
@Service
public class BCcTrophyTOHelper extends BCcCommonTOHelper {

	/**
	 * @param aTrophyOverviewOTO OTO to fill
	 * @param aYear year
	 * @param aTrophyItemList salesman trophy item list
	 * @param aTrophyShelfSize trophy shelf size
	 * @return filled TO
	 */
	public BCigdTrophyOverviewOTO fillTrophyOverviewOTO(
			BCigdTrophyOverviewOTO aTrophyOverviewOTO,
			Integer aYear, List<BCiTrophyOverviewItemOTO> aTrophyItemList,
			Integer aTrophyShelfSize) {

		int positionOnShelf = 0;
		int shelfNumber = 0;
		List<List<BCiTrophyOverviewItemOTO>> trophyShelfList = new ArrayList<>((aTrophyItemList.size() / aTrophyShelfSize) + 1);
		trophyShelfList.add(new ArrayList<>(aTrophyShelfSize));

		for (BCiTrophyOverviewItemOTO salesmanTrophyItemOTO : aTrophyItemList) {
			if (positionOnShelf >= aTrophyShelfSize) {
				positionOnShelf = 0;
				shelfNumber++;
				trophyShelfList.add(new ArrayList<>(aTrophyShelfSize));
			}
			trophyShelfList.get(shelfNumber).add(salesmanTrophyItemOTO);

			positionOnShelf++;
		}

		aTrophyOverviewOTO.setYear(aYear);
		aTrophyOverviewOTO.setTrophyShelfList(trophyShelfList);
		return aTrophyOverviewOTO;
	}

	/**
	 * @param aTrophyOverviewItemOTO OTO to fill
	 * @param aTrophySaleEvaluationGroupEO the trophy step evaluation group EO
	 * @param aTrophyStepEO the trophy step EO
	 * @param aWon is the trophy step won
	 * @param aTrophyImageEO trophy image EO
	 * @return filled TO
	 */
	public BCigdTrophyOverviewItemOTO fillTrophyOverviewItemOTO(
			BCigdTrophyOverviewItemOTO aTrophyOverviewItemOTO,
			BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroupEO,
			BCcTrophyStepEO aTrophyStepEO,
			boolean aWon,
			BCcImageEO aTrophyImageEO) {

		fillTrophyInfoOTO(
				aTrophyOverviewItemOTO,
				aTrophySaleEvaluationGroupEO,
				aTrophyStepEO,
				aWon,
				aTrophyImageEO);

		return aTrophyOverviewItemOTO;
	}

	/**
	 * @param aTrophyListContextDataOTO OTO to fill
	 * @param aTrophyStepEO the trophy step
	 * @param aIsActive is active
	 * @return the filled TO
	 */
	public BCigdTrophyListContextDataOTO fillTrophyListContextDataOTO(
			BCcgdTrophyListContextDataOTO aTrophyListContextDataOTO,
			BCcTrophyStepEO aTrophyStepEO,
			Boolean aIsActive) {

		aTrophyListContextDataOTO.setActive(aIsActive);
		aTrophyListContextDataOTO.setTrophyStepId(aTrophyStepEO == null ? null : aTrophyStepEO.getTrophyStepId());

		return aTrophyListContextDataOTO;
	}

	/**
	 * @param aTrophyItemOTO trophy item OTO
	 * @param aSalesmanTrophyStatus salesman trophy status
	 * @param aTrophyStepEO trophy step EO
	 * @param aTrophySaleEvaluationGroupEO trophy sale evaluation group EO
	 * @param aTrophyImageEO trophy image
	 * @param aCompetitionInformationViewingPermissionLevel permission level
	 * @return the filled TO
	 */
	public BCigdTrophyItemOTO fillTrophyItemOTO(
			BCigdTrophyItemOTO aTrophyItemOTO,
			BCiSalesmanTrophyStatus aSalesmanTrophyStatus,
			BCcTrophyStepEO aTrophyStepEO,
			BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroupEO,
			BCcImageEO aTrophyImageEO,
			BCnPermissionLevel aCompetitionInformationViewingPermissionLevel) {

		fillTrophyInfoOTO(
				aTrophyItemOTO,
				aTrophySaleEvaluationGroupEO,
				aTrophyStepEO,
				aSalesmanTrophyStatus.isWon(),
				aTrophyImageEO);

		BCcSalesCompetitionEO salesCompetitionEO = aTrophySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetition();

		aTrophyItemOTO.setCompetitionName(salesCompetitionEO.getCompetitionName());
		aTrophyItemOTO.setBonus(aSalesmanTrophyStatus.getTotalBonus());
		aTrophyItemOTO.setCoins(aSalesmanTrophyStatus.getTotalCoins());
		aTrophyItemOTO.setDescription(aTrophyStepEO.getTrophyAwardDescription());
		aTrophyItemOTO.setPoints(aSalesmanTrophyStatus.getTotalPoints());
		aTrophyItemOTO.setTrophyAwardTypeList(Arrays.asList(aSalesmanTrophyStatus.getTrophyAwardTypes()));
		aTrophyItemOTO.setTrophyState(aSalesmanTrophyStatus.getTrophyState());
		aTrophyItemOTO.setAwardFieldList(aSalesmanTrophyStatus.getAwardFieldList());
		aTrophyItemOTO.setFieldList(aSalesmanTrophyStatus.getCustomFieldList());

		aTrophyItemOTO.setCompetitionInformationViewingPermissionLevel(aCompetitionInformationViewingPermissionLevel);

		return aTrophyItemOTO;
	}

	/**
	 * @param aTrophyInfoOTO trophy info OTO
	 * @param aTrophySaleEvaluationGroupEO trophy sale evaluation group EO
	 * @param aTrophyStepEO trophy step EO
	 * @param aWon is Won
	 * @param aTrophyImageEO trophy image
	 * @return the filled OTO
	 */
	public BCigdTrophyInfoOTO fillTrophyInfoOTO(
			BCigdTrophyInfoOTO aTrophyInfoOTO,
			BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroupEO,
			BCcTrophyStepEO aTrophyStepEO,
			Boolean aWon,
			BCcImageEO aTrophyImageEO) {

		BCcTrophyEO trophyEO = aTrophyStepEO.getTrophy();
		BCcDataId competitionId = aTrophySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();

		aTrophyInfoOTO.setTrophyStepId(aTrophyStepEO.getTrophyStepId());
		aTrophyInfoOTO.setCompetitionId(competitionId);
		aTrophyInfoOTO.setTrophyId(trophyEO.getTrophyId());
		aTrophyInfoOTO.setTrophyName(trophyEO.getTrophyName());
		aTrophyInfoOTO.setTrophyTitle(aTrophyStepEO.getTrophyStepNameFormatted() == null ? aTrophyStepEO.getTrophyStepName()
				: aTrophyStepEO.getTrophyStepNameFormatted());
		aTrophyInfoOTO.setWon(aWon);

		BCigdImageInfoOTO imageInfoOTO = null;
		if (aTrophyImageEO != null) {
			imageInfoOTO = fillImageInfoOTO(new BCcgdImageInfoOTO(), aTrophyImageEO);
		}
		aTrophyInfoOTO.setImageInfo(imageInfoOTO);

		return aTrophyInfoOTO;
	}

	/**
	 * @param aTrophyBrowseViewOTO OTO to fill
	 * @param aData the data
	 * @param aRecordPositionInResultSetOTO the record position in result set OTO
	 * @param aTotalCount the total count
	 * @return the filled TO
	 */
	public BCigdTrophyBrowseViewOTO fillTrophyBrowseViewOTO(
			BCigdTrophyBrowseViewOTO aTrophyBrowseViewOTO,
			List<BCiTrophyItemOTO> aData,
			BCiRecordPositionInResultSetOTO aRecordPositionInResultSetOTO,
			Long aTotalCount) {

		fillBaseDataList(aTrophyBrowseViewOTO, aData, aTotalCount);
		aTrophyBrowseViewOTO.setRecordPosition(aRecordPositionInResultSetOTO);

		return aTrophyBrowseViewOTO;
	}

}

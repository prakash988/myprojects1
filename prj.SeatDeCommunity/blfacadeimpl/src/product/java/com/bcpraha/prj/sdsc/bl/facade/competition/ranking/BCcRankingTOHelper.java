package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdSalesmanRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCigdSalesmanRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCnHighlightedRankingType;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCnRankingType;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;

/**
 * <p>
 * Title: {@link BCcRankingTOHelper}
 * </p>
 * <p>
 * Description: Ranking TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.12.2018 13:11
 */
@Service
public class BCcRankingTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiRankingListDataOTO}
	 *
	 * @param aRankingListDataOTO TO to fill
	 * @param aCompetitionEO the competition
	 * @param aSalesmanGroupDefinitionEO the salesman group definition
	 * @param aAvailableRankingTypeList the list of available ranking types
	 * @param aRankingTypeFilterViewingPermissionLevel permission level
	 * @param aSalesmanGroupDefinitionFilterViewingPermissionLevel permission level
	 * @param aSalesmanRankingListViewingPermissionLevel permission level
	 * @param aDistrictRankingListViewingPermissionLevel permission level
	 * @param aRegionRankingListViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdRankingListDataOTO fillRankingListDataOTO(
			BCigdRankingListDataOTO aRankingListDataOTO,
			BCcCompetitionEO aCompetitionEO,
			BCcSalesmanGroupDefinitionEO aSalesmanGroupDefinitionEO,
			List<BCnRankingType> aAvailableRankingTypeList,
			BCnPermissionLevel aRankingTypeFilterViewingPermissionLevel,
			BCnPermissionLevel aSalesmanGroupDefinitionFilterViewingPermissionLevel,
			BCnPermissionLevel aSalesmanRankingListViewingPermissionLevel,
			BCnPermissionLevel aDistrictRankingListViewingPermissionLevel,
			BCnPermissionLevel aRegionRankingListViewingPermissionLevel) {

		List<BCiLocalizedEnumOTO> availableRankingTypeList = aAvailableRankingTypeList.stream()
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());

		aRankingListDataOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aRankingListDataOTO.setRankingType(aAvailableRankingTypeList.isEmpty() ? null : aAvailableRankingTypeList.get(0));
		aRankingListDataOTO.setSalesmanGroupDefinitionId(
				aSalesmanGroupDefinitionEO == null ? null : aSalesmanGroupDefinitionEO.getSalesmanGroupDefinitionId());
		aRankingListDataOTO.setAvailableRankingTypeList(availableRankingTypeList);

		aRankingListDataOTO.setViewRankingTypeFilterPermissionLevel(aRankingTypeFilterViewingPermissionLevel);
		aRankingListDataOTO.setViewSalesmanGroupDefinitionFilterPermissionLevel(aSalesmanGroupDefinitionFilterViewingPermissionLevel);
		aRankingListDataOTO.setViewSalesmanRankingListPermissionLevel(aSalesmanRankingListViewingPermissionLevel);
		aRankingListDataOTO.setViewDistrictRankingListPermissionLevel(aDistrictRankingListViewingPermissionLevel);
		aRankingListDataOTO.setViewRegionRankingListPermissionLevel(aRegionRankingListViewingPermissionLevel);

		return aRankingListDataOTO;
	}

	/**
	 * Fills {@link BCiSalesmanRankingItemOTO}
	 *
	 * @param aSalesmanRankingItemOTO TO to fill
	 * @param aSalesmanRankingFlatItemOTO source data.
	 * @param aIsSelected is selected
	 * @param aHighlightedRankingType salesman highlight type.
	 * @param aUserInfoViewingPermissionLevel user info viewing permission level
	 * @param aViewMemberPermissionLevel permission level
	 * @param aViewSaleRegistrationListPermissionLevel permission level
	 * @param aViewSalesmanTrophiesPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSalesmanRankingItemOTO fillSalesmanRankingItemOTO(
			BCigdSalesmanRankingItemOTO aSalesmanRankingItemOTO,
			BCiSalesmanRankingFlatItemOTO aSalesmanRankingFlatItemOTO,
			boolean aIsSelected,
			BCnHighlightedRankingType aHighlightedRankingType,
			BCnPermissionLevel aUserInfoViewingPermissionLevel,
			BCnPermissionLevel aViewMemberPermissionLevel,
			BCnPermissionLevel aViewSaleRegistrationListPermissionLevel,
			BCnPermissionLevel aViewSalesmanTrophiesPermissionLevel) {

		if (BCnPermissionLevel.ENABLED.equals(aUserInfoViewingPermissionLevel)) {
			aSalesmanRankingItemOTO.setFirstName(aSalesmanRankingFlatItemOTO.getFirstName());
			aSalesmanRankingItemOTO.setLastName(aSalesmanRankingFlatItemOTO.getLastName());
			aSalesmanRankingItemOTO.setRegionName(aSalesmanRankingFlatItemOTO.getRegionName());
			aSalesmanRankingItemOTO.setDistrictName(aSalesmanRankingFlatItemOTO.getDistrictName());
			aSalesmanRankingItemOTO.setDealerNumber(aSalesmanRankingFlatItemOTO.getDealerNumber());
			aSalesmanRankingItemOTO.setDealerName(aSalesmanRankingFlatItemOTO.getDealerName());
		}
		else {
			String censoredValue = "xxxxx";

			aSalesmanRankingItemOTO.setFirstName(censoredValue);
			aSalesmanRankingItemOTO.setLastName(censoredValue);
			aSalesmanRankingItemOTO.setRegionName(censoredValue);
			aSalesmanRankingItemOTO.setDistrictName(censoredValue);
			aSalesmanRankingItemOTO.setDealerNumber(censoredValue);
			aSalesmanRankingItemOTO.setDealerName(censoredValue);
		}

		aSalesmanRankingItemOTO.setIsSelected(aIsSelected);
		aSalesmanRankingItemOTO.setPosition(aSalesmanRankingFlatItemOTO.getPosition());
		aSalesmanRankingItemOTO.setSalesCount(aSalesmanRankingFlatItemOTO.getSalesCount());
		aSalesmanRankingItemOTO.setSalesPoints(aSalesmanRankingFlatItemOTO.getSalesPoints());
		aSalesmanRankingItemOTO.setTrophyPoints(aSalesmanRankingFlatItemOTO.getTrophyPoints());
		aSalesmanRankingItemOTO.setTotalPoints(aSalesmanRankingFlatItemOTO.getTotalPoints());
		aSalesmanRankingItemOTO.setTotalCoins(aSalesmanRankingFlatItemOTO.getTotalCoins());
		aSalesmanRankingItemOTO.setSalesmanId(aSalesmanRankingFlatItemOTO.getSalesmanId());
		aSalesmanRankingItemOTO.setMemberId(aSalesmanRankingFlatItemOTO.getMemberId());
		aSalesmanRankingItemOTO.setSalesmanStatus(aSalesmanRankingFlatItemOTO.getSalesmanStatus());

		aSalesmanRankingItemOTO.setAgreementAccepted(aSalesmanRankingFlatItemOTO.isAgreementAccepted());
		aSalesmanRankingItemOTO.setHighlightedType(aHighlightedRankingType);

		aSalesmanRankingItemOTO.setMemberViewingPermissionLevel(aViewMemberPermissionLevel);
		aSalesmanRankingItemOTO.setSaleRegistrationListViewingPermissionLevel(aViewSaleRegistrationListPermissionLevel);
		aSalesmanRankingItemOTO.setViewSalesmanTrophiesPermissionLevel(aViewSalesmanTrophiesPermissionLevel);

		return aSalesmanRankingItemOTO;
	}

	/**
	 * Fills {@link BCiSalesmanRankingBrowseViewOTO}
	 *
	 * @param aSalesmanRankingBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aTotalCount total count
	 * @param aSelectedPositionByFilter selected position by filter
	 * @param aSalesmanRankingListExportPermissionLevel permission level
	 * @param aSalesmanContextSelectionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSalesmanRankingBrowseViewOTO fillSalesmanRankingBrowseViewOTO(
			BCigdSalesmanRankingBrowseViewOTO aSalesmanRankingBrowseViewOTO,
			List<BCiSalesmanRankingItemOTO> aItemList,
			Long aTotalCount,
			BCiRecordPositionInResultSetOTO aSelectedPositionByFilter,
			BCnPermissionLevel aSalesmanRankingListExportPermissionLevel,
			BCnPermissionLevel aSalesmanContextSelectionPermissionLevel) {

		fillBaseDataList(aSalesmanRankingBrowseViewOTO, aItemList, aTotalCount);
		aSalesmanRankingBrowseViewOTO.setSelectedSalesmanRecordPosition(aSelectedPositionByFilter);

		aSalesmanRankingBrowseViewOTO.setSalesmanRankingListExportPermissionLevel(aSalesmanRankingListExportPermissionLevel);
		aSalesmanRankingBrowseViewOTO.setSalesmanContextSelectionPermissionLevel(aSalesmanContextSelectionPermissionLevel);

		return aSalesmanRankingBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiDistrictRankingBrowseViewOTO}
	 *
	 * @param aDistrictRankingBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aTotalCount total count
	 * @param aDistrictRankingListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdDistrictRankingBrowseViewOTO fillDistrictRankingBrowseViewOTO(
			BCigdDistrictRankingBrowseViewOTO aDistrictRankingBrowseViewOTO,
			List<BCiDistrictRankingItemOTO> aItemList,
			Long aTotalCount, BCnPermissionLevel aDistrictRankingListExportPermissionLevel) {

		fillBaseDataList(aDistrictRankingBrowseViewOTO, aItemList, aTotalCount);

		aDistrictRankingBrowseViewOTO.setDistrictRankingListExportPermissionLevel(aDistrictRankingListExportPermissionLevel);
		return aDistrictRankingBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiRegionRankingBrowseViewOTO}
	 *
	 * @param aRegionRankingBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aTotalCount total count
	 * @param aRegionRankingListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdRegionRankingBrowseViewOTO fillRegionRankingBrowseViewOTO(
			BCigdRegionRankingBrowseViewOTO aRegionRankingBrowseViewOTO,
			List<BCiRegionRankingItemOTO> aItemList,
			Long aTotalCount,
			BCnPermissionLevel aRegionRankingListExportPermissionLevel) {

		fillBaseDataList(aRegionRankingBrowseViewOTO, aItemList, aTotalCount);

		aRegionRankingBrowseViewOTO.setRegionRankingListExportPermissionLevel(aRegionRankingListExportPermissionLevel);

		return aRegionRankingBrowseViewOTO;
	}

}

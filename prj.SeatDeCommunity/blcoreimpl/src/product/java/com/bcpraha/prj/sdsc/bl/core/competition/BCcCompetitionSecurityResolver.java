package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Collection;
import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionOverviewType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcCompetitionSecurityResolver}
 * </p>
 * <p>
 * Description: Competition security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 14:33
 */
@Service
public class BCcCompetitionSecurityResolver extends BCcCommonCompetitionSecurityResolver<BCnCompetitionSecurityAction>
		implements BCiCompetitionSecurityResolver {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	public Class<BCnCompetitionSecurityAction> getSecurityActionClass() {
		return BCnCompetitionSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnCompetitionSecurityAction aSecurityAction) {

		if (BCnCompetitionSecurityAction.VIEW_COMPETITION_OVERVIEW.equals(aSecurityAction)) {
			return resolveCompetitionOverviewViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_INTRODUCTION.equals(aSecurityAction)) {
			return resolveIntroductionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_INFORMATION.equals(aSecurityAction)) {
			return resolveInformationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_RULES.equals(aSecurityAction)) {
			return resolveRulesViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_RANKING_LIST.equals(aSecurityAction)) {
			return resolveRankingListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_SALESMAN_RANKING_LIST.equals(aSecurityAction)) {
			return resolveSalesmanRankingListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_DISTRICT_RANKING_LIST.equals(aSecurityAction)) {
			return resolveDistrictRankingListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_REGION_RANKING_LIST.equals(aSecurityAction)) {
			return resolveRegionRankingListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.GENERATE_SALESMAN_RANKING_LIST_REPORT.equals(aSecurityAction)) {
			return resolveSalesmanRankingListReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_SALES_RATING.equals(aSecurityAction)) {
			return resolveSalesRatingViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_LIST.equals(aSecurityAction)) {
			return resolveSaleRegistrationListViewingPermissionLevel(aSessionUser, aDataId, null);
		}
		else if (BCnCompetitionSecurityAction.GENERATE_INVALID_SALE_REGISTRATION_REPORT.equals(aSecurityAction)) {
			return resolveInvalidSaleRegistrationReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCompetitionSecurityAction.VIEW_SALESMAN_TROPHIES.equals(aSecurityAction)) {
			return resolveSalesmanTrophiesViewingPermissionLevel(aSessionUser, aDataId, null);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnCompetitionSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");

	}

	@Override
	public BCnPermissionLevel resolveCompetitionViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_COMPETITION,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				null,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCompetitionOverviewViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionOverviewId) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionOverviewEO competitionOverviewEO = competitionDAO.getCompetitionOverview(aCompetitionOverviewId, LockMode.NONE);
		BCcDataId competitionId = competitionOverviewEO.getCompetition().getCompetitionId();

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_COMPETITION_OVERVIEW,
				competitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				null,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		/* Following views are not yet supported by PL */
		BCnCompetitionOverviewType competitionOverviewType = competitionOverviewEO.getCompetitionOverviewType();
		if (BCnCompetitionOverviewType.INTRODUCTION.equals(competitionOverviewType) || BCnCompetitionOverviewType.RULES.equals(
				competitionOverviewType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveIntroductionViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_INTRODUCTION,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				null,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				BCnCompetitionFeature.INTRODUCTION,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveInformationViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_INFORMATION,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				null,
				false,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				BCnCompetitionFeature.INFORMATION,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveRulesViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_RULES,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				null,
				false,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_SEASONAL
				},
				BCnCompetitionFeature.RULES,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveRankingListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_RANKING_LIST,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSalesmanRankingListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SALESMAN_RANKING_LIST,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDistrictRankingListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_DISTRICT_RANKING_LIST,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveRegionRankingListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_REGION_RANKING_LIST,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesmanRankingListReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.GENERATE_SALESMAN_RANKING_LIST_REPORT,
				aCompetitionId,
				null,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesRatingViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SALES_RATING,
				aCompetitionId,
				aSessionUser.getCurrentSalesmanId(),
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB
				},
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		BCcDataId[] salesRatingComparableCompetitionIds = provider.getSalesRatingComparableCompetitionIds();

		if (salesRatingComparableCompetitionIds == null || salesRatingComparableCompetitionIds.length < 1) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId, BCcDataId aSalesmanId) {

		BCcDataId salesmanId = BCsCommonUtils.coalesce(aSalesmanId, aSessionUser.getCurrentSalesmanId());

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_LIST,
				aCompetitionId,
				salesmanId,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationStatisticsViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel;

		if (aCompetitionId != null) {
			permissionLevel = resolveCompetitionPermissionLevel(
					aSessionUser,
					BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS,
					aCompetitionId,
					aSessionUser.getCurrentSalesmanId(),
					true,
					null,
					false,
					null,
					new BCnCompetitionType[] {
							BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
					},
					null,
					false);
		}
		else {
			permissionLevel = resolveBasicPermissionLevel(
					aSessionUser,
					BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSaleRegistrationId != null) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
			BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

			permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveInvalidSaleRegistrationReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.GENERATE_INVALID_SALE_REGISTRATION_REPORT,
				aCompetitionId,
				null,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSalesmanTrophiesViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCompetitionId, BCcDataId aSalesmanId) {

		BCcDataId salesmanId = BCsCommonUtils.coalesce(aSalesmanId, aSessionUser.getCurrentSalesmanId());

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SALESMAN_TROPHIES,
				aCompetitionId,
				salesmanId,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		boolean isSalesmanTrophyAccessible = provider.resolveIsSalesmanTrophyAccessible(salesmanId);

		if (!isSalesmanTrophyAccessible) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SLOT_MACHINE,
				aCompetitionId,
				aSalesmanId,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		boolean isLotteryAccessible = provider.resolveIsSalesmanLotteryAccessible(aSalesmanId, BCnLotteryType.SLOT_MACHINE);

		if (!isLotteryAccessible) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePlayingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				aLotterySaleEvaluationGroupId,
				LockMode.NONE);

		BCcDataId competitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SLOT_MACHINE,
				competitionId,
				null,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDAO.getLotteryPeriod(aLotteryPeriodId, LockMode.NONE);
		boolean lotteryPeriodValid = validateLotteryPeriod(lotteryPeriodEO);
		if (!lotteryPeriodValid) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(aSessionUser.getUserId());
		if (salesmanEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionId);
		BCiSalesmanLotteryStatus salesmanLotteryStatus = provider.resolveSalesmanLotteryStatus(
				aSessionUser.getUserId(),
				lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
				aLotteryPeriodId);

		Integer lotteryDrawAttempts = aUseExtraCoins ? salesmanLotteryStatus.getLotteryDrawExtraAttempts()
				: salesmanLotteryStatus.getLotteryDrawAttempts();
		if ((lotteryDrawAttempts == null) || (lotteryDrawAttempts <= 0)) {
			return BCnPermissionLevel.DISABLED;
		}

		boolean isLotteryDrawAvailable = provider.resolveIsLotteryDrawAvailable(
				aSessionUser.getUserId(),
				lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
				aLotteryPeriodId);

		if (!isLotteryDrawAvailable) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(aLotteryDrawId, LockMode.NONE);
		BCnLotteryDrawState drawState = lotteryDrawEO.getDrawState();
		if (BCnLotteryDrawState.FREE.equals(drawState)) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), lotteryDrawEO.getSalesmanId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDrawEO.getLotteryPeriod();
		boolean lotteryPeriodValid = validateLotteryPeriod(lotteryPeriodEO);
		if (!lotteryPeriodValid) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aLotteryPrizeId != null) {
			BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);
			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryPrizeEO.getLotteryPrizeCategory();

			if (!BCsObjectUtils.objectsEqual(lotteryPeriodEO, lotteryPrizeCategoryEO.getLotteryPeriod())) {
				throw new IllegalArgumentException("The lottery prize [" + aLotteryPrizeId + "] doesn't belong to the particular period!");
			}

			if (!BCsObjectUtils.objectsEqual(lotteryDrawEO.getLotteryPrizeId(), aLotteryPrizeId)) {

				Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = lotteryDrawEO.getLotteryPeriod().getLottery().getLotterySaleEvaluationGroupCollection();

				BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotterySaleEvaluationGroupCollection.stream().findFirst().orElseThrow(
						() -> new IllegalStateException("No evaluation group for draw!"));

				BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId());
				boolean isLotteryPrizeAvailable = competitionProvider.resolveIsLotteryPrizeAvailable(
						lotteryDrawEO.getSalesmanId(),
						lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
						lotteryDrawEO.getLotteryDrawId(),
						aLotteryPrizeId);

				if (!isLotteryPrizeAvailable) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId) {

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				BCnCompetitionSecurityAction.VIEW_SPINNING_WHEEL,
				aCompetitionId,
				aSalesmanId,
				true,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		boolean isLotteryAccessible = provider.resolveIsSalesmanLotteryAccessible(aSalesmanId, BCnLotteryType.SPINNING_WHEEL);

		if (!isLotteryAccessible) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	private boolean validateLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (aLotteryPeriodEO.getValidUntil().before(currentDate)) {
			return false;
		}

		if (aLotteryPeriodEO.getValidSince().after(currentDate)) {
			return false;
		}

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aLotteryPeriodEO.getLotteryPeriodId(), LockMode.NONE);
		if (!BCnSlotMachinePeriodState.PUBLISHED.equals(slotMachinePeriodEO.getSlotMachinePeriodState())) {
			return false;
		}

		return true;
	}

}

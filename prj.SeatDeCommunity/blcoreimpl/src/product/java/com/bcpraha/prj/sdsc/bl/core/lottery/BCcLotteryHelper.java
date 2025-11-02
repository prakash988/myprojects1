package com.bcpraha.prj.sdsc.bl.core.lottery;

import java.util.Collection;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonHelper;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCcLotteryHelper}
 * </p>
 * <p>
 * Description: Lottery Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 24.07.2024 10:32
 */
@Component
public class BCcLotteryHelper extends BCcCommonHelper {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	/**
	 * @param aSourceLotteryPeriodEO source lottery period
	 * @param aLotteryEO lottery
	 * @param aLotteryPeriodName lottery period name
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aPrizeCategoryCopyMap prize category copy map
	 * @return lottery period
	 */
	public BCcLotteryPeriodEO copyLotteryPeriod(
			BCcLotteryPeriodEO aSourceLotteryPeriodEO,
			BCcLotteryEO aLotteryEO,
			String aLotteryPeriodName,
			Date aValidSince,
			Date aValidUntil,
			Map<BCcDataId, BCcLotteryPrizeCategoryEO> aPrizeCategoryCopyMap) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPeriodEO lotteryPeriodEO = new BCcLotteryPeriodEO();
		lotteryPeriodEO.setLottery(aLotteryEO);
		lotteryPeriodEO.setLotteryPeriodName(aLotteryPeriodName);
		lotteryPeriodEO.setValidSince(aValidSince);
		lotteryPeriodEO.setValidUntil(aValidUntil);

		lotteryPeriodEO.setNoPrizeCount(aSourceLotteryPeriodEO.getNoPrizeCount());
		lotteryPeriodEO = lotteryDAO.insertLotteryPeriod(lotteryPeriodEO);

		Integer prizeDefinitionYear = resolvePrizeDefinitionYear(aLotteryEO);

		for (BCcLotteryPrizeCategoryEO sourceLotteryPrizeCategoryEO : aSourceLotteryPeriodEO.getLotteryPrizeCategoryCollection()) {

			Integer categorySortOrder = sourceLotteryPrizeCategoryEO.getSortOrder();

			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = new BCcLotteryPrizeCategoryEO();
			lotteryPrizeCategoryEO.setLotteryPeriod(lotteryPeriodEO);
			lotteryPrizeCategoryEO.setPrizeCategoryName(sourceLotteryPrizeCategoryEO.getPrizeCategoryName());
			lotteryPrizeCategoryEO.setPrizeCategoryCode(BCsCommonDaoUtils.resolveLotteryPrizeCategoryCode(
					lotteryPrizeCategoryEO,
					categorySortOrder));
			lotteryPrizeCategoryEO.setPrizeCategoryImage(copyImage(sourceLotteryPrizeCategoryEO.getPrizeCategoryImage()));
			lotteryPrizeCategoryEO.setWonPrizeCategoryImage(copyImage(sourceLotteryPrizeCategoryEO.getWonPrizeCategoryImage()));
			lotteryPrizeCategoryEO.setPrizeCategoryImageX(sourceLotteryPrizeCategoryEO.getPrizeCategoryImageX());
			lotteryPrizeCategoryEO.setPrizeCategoryImageY(sourceLotteryPrizeCategoryEO.getPrizeCategoryImageY());
			lotteryPrizeCategoryEO.setPrizeCategoryDescription(sourceLotteryPrizeCategoryEO.getPrizeCategoryDescription());
			lotteryPrizeCategoryEO.setPrizeWinnerTitle(sourceLotteryPrizeCategoryEO.getPrizeWinnerTitle());
			lotteryPrizeCategoryEO.setPrizeWinnerDescription(sourceLotteryPrizeCategoryEO.getPrizeWinnerDescription());
			lotteryPrizeCategoryEO.setFirstWin(sourceLotteryPrizeCategoryEO.isFirstWin());
			lotteryPrizeCategoryEO.setPrizeTotalCount(sourceLotteryPrizeCategoryEO.getPrizeTotalCount());
			lotteryPrizeCategoryEO.setBusinessSalesmanPrizeTotalCount(sourceLotteryPrizeCategoryEO.getBusinessSalesmanPrizeTotalCount());
			lotteryPrizeCategoryEO.setSalesmanPossibleWins(sourceLotteryPrizeCategoryEO.getSalesmanPossibleWins());
			lotteryPrizeCategoryEO.setMinimalCoinsForWin(sourceLotteryPrizeCategoryEO.getMinimalCoinsForWin());
			lotteryPrizeCategoryEO.setMinimalNoWinningDraws(sourceLotteryPrizeCategoryEO.getMinimalNoWinningDraws());
			lotteryPrizeCategoryEO.setVisible(sourceLotteryPrizeCategoryEO.isVisible());
			lotteryPrizeCategoryEO.setPrizeCategoryNumber(sourceLotteryPrizeCategoryEO.getPrizeCategoryNumber());
			lotteryPrizeCategoryEO.setSortOrder(categorySortOrder);

			lotteryPrizeCategoryEO = lotteryDAO.insertLotteryPrizeCategory(lotteryPrizeCategoryEO);
			aPrizeCategoryCopyMap.put(sourceLotteryPrizeCategoryEO.getLotteryPrizeCategoryId(), lotteryPrizeCategoryEO);

			for (BCcLotteryPrizeEO sourceLotteryPrizeEO : sourceLotteryPrizeCategoryEO.getLotteryPrizeCollection()) {

				Integer prizeSortOrder = sourceLotteryPrizeEO.getSortOrder();

				BCcLotteryPrizeEO lotteryPrizeEO = new BCcLotteryPrizeEO();
				lotteryPrizeEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);
				lotteryPrizeEO.setPrizeCode(lotteryPrizeCategoryEO.getPrizeCategoryCode() + "_" + ++prizeSortOrder);

				lotteryPrizeEO.setPrizeName(sourceLotteryPrizeEO.getPrizeName());
				lotteryPrizeEO.setPrizeDescription(sourceLotteryPrizeEO.getPrizeDescription());
				lotteryPrizeEO.setPrizeImage(copyImage(sourceLotteryPrizeEO.getPrizeImage()));
				lotteryPrizeEO.setWonPrizeImage(copyImage(sourceLotteryPrizeEO.getWonPrizeImage()));
				lotteryPrizeEO.setPrizeCount(sourceLotteryPrizeEO.getPrizeCount());
				lotteryPrizeEO.setSalesmanPossibleWins(sourceLotteryPrizeEO.getSalesmanPossibleWins());
				lotteryPrizeEO.setVisible(sourceLotteryPrizeEO.isVisible());
				lotteryPrizeEO.setSortOrder(prizeSortOrder);

				lotteryPrizeEO = lotteryDAO.insertLotteryPrize(lotteryPrizeEO);

				copyPrizeDefinition(lotteryPrizeEO, sourceLotteryPrizeEO, prizeDefinitionYear);

				for (BCcLotteryPrizeParameterDefinitionEO sourceLotteryPrizeParameterDefinitionEO : sourceLotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection()) {
					BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = new BCcLotteryPrizeParameterDefinitionEO();
					lotteryPrizeParameterDefinitionEO.setLotteryPrize(lotteryPrizeEO);

					lotteryPrizeParameterDefinitionEO.setParameterName(sourceLotteryPrizeParameterDefinitionEO.getParameterName());
					lotteryPrizeParameterDefinitionEO.setParameterType(sourceLotteryPrizeParameterDefinitionEO.getParameterType());
					lotteryPrizeParameterDefinitionEO.setMandatory(sourceLotteryPrizeParameterDefinitionEO.isMandatory());
					lotteryPrizeParameterDefinitionEO.setSortOrder(sourceLotteryPrizeParameterDefinitionEO.getSortOrder());

					lotteryPrizeParameterDefinitionEO = lotteryDAO.insertLotteryPrizeParameterDefinition(lotteryPrizeParameterDefinitionEO);

					for (BCcLotteryPrizeParameterDefinitionOptionEO sourceLotteryPrizeParameterDefinitionOptionEO : sourceLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionOptionCollection()) {
						BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = new BCcLotteryPrizeParameterDefinitionOptionEO();
						lotteryPrizeParameterDefinitionOptionEO.setLotteryPrizeParameterDefinition(lotteryPrizeParameterDefinitionEO);

						lotteryPrizeParameterDefinitionOptionEO.setValue(sourceLotteryPrizeParameterDefinitionOptionEO.getValue());
						lotteryPrizeParameterDefinitionOptionEO.setSortOrder(sourceLotteryPrizeParameterDefinitionOptionEO.getSortOrder());

						lotteryDAO.insertLotteryPrizeParameterDefinitionOption(lotteryPrizeParameterDefinitionOptionEO);
					}
				}
			}
		}

		return lotteryPeriodEO;
	}

	/**
	 * @param aSourceImageEO source image
	 * @return image
	 */
	public BCcImageEO copyImage(BCcImageEO aSourceImageEO) {

		if (aSourceImageEO == null) {
			return null;
		}

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		BCcImageEO imageEO = new BCcImageEO();
		imageEO.setFileName(aSourceImageEO.getFileName());
		imageEO.setTemporal(aSourceImageEO.isTemporal());

		imageEO = resourceDAO.insertImage(imageEO);

		for (BCcResponsiveImageEO sourceResponsiveImageEO : aSourceImageEO.getResponsiveImageCollection()) {
			BCcResponsiveImageEO responsiveImageEO = new BCcResponsiveImageEO();

			responsiveImageEO.setImage(imageEO);
			responsiveImageEO.setWidth(sourceResponsiveImageEO.getWidth());
			responsiveImageEO.setHeight(sourceResponsiveImageEO.getHeight());
			responsiveImageEO.setImageType(sourceResponsiveImageEO.getImageType());

			BCcResourceDataEO sourceResourceDataEO = sourceResponsiveImageEO.getResourceData();
			BCcResourceDataEO resourceDataEO = new BCcResourceDataEO();

			resourceDataEO.setBinaryData(sourceResourceDataEO.getBinaryData());
			resourceDataEO.setTextData(sourceResourceDataEO.getTextData());
			resourceDataEO.setResourceDataFormatType(sourceResourceDataEO.getResourceDataFormatType());
			resourceDataEO.setDataSize(sourceResourceDataEO.getDataSize());
			resourceDataEO.setStoredDataSize(sourceResourceDataEO.getStoredDataSize());

			responsiveImageEO.setResourceData(resourceDataEO);

			resourceDAO.insertResponsiveImage(responsiveImageEO);
		}

		return imageEO;
	}

	/**
	 * @param aLotteryPrizeEO lottery prize
	 * @param aSourceLotteryPrizeEO source lottery prize
	 * @param aPrizeDefinitionYear prize definition year
	 */
	public void copyPrizeDefinition(
			BCcLotteryPrizeEO aLotteryPrizeEO,
			BCcLotteryPrizeEO aSourceLotteryPrizeEO,
			Integer aPrizeDefinitionYear) {

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		BCcPrizeDefinitionEO sourcePrizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(aSourceLotteryPrizeEO.getLotteryPrizeId());

		if (sourcePrizeDefinitionEO != null) {
			BCcPrizeDefinitionEO prizeDefinitionEO = new BCcPrizeDefinitionEO();
			prizeDefinitionEO.setDepartment(sourcePrizeDefinitionEO.getDepartment());
			prizeDefinitionEO.setYear(aPrizeDefinitionYear);
			prizeDefinitionEO.setPrizeCode(aLotteryPrizeEO.getPrizeCode());
			prizeDefinitionEO.setPrizeName(sourcePrizeDefinitionEO.getPrizeName());
			prizeDefinitionEO.setPrizeCount(sourcePrizeDefinitionEO.getPrizeCount());
			prizeDefinitionEO.setPrice(sourcePrizeDefinitionEO.getPrice());
			prizeDefinitionEO.setPrizeSplitPossible(sourcePrizeDefinitionEO.isPrizeSplitPossible());
			prizeDefinitionEO.setPrizeType(sourcePrizeDefinitionEO.getPrizeType());
			prizeDefinitionEO.setLotteryPrize(aLotteryPrizeEO);
			prizeDefinitionEO.setTrophySaleEvaluationGroup(sourcePrizeDefinitionEO.getTrophySaleEvaluationGroup());
			prizeDefinitionEO.setPrizeAvailableAt(sourcePrizeDefinitionEO.getPrizeAvailableAt());
			prizeDefinitionEO.setPrizeRefusalDeadlineType(sourcePrizeDefinitionEO.getPrizeRefusalDeadlineType());
			prizeDefinitionEO.setRefusalDeadline(sourcePrizeDefinitionEO.getRefusalDeadline());
			prizeDefinitionEO.setRefusalDecisionPeriod(sourcePrizeDefinitionEO.getRefusalDecisionPeriod());

			prizeDAO.insertPrizeDefinition(prizeDefinitionEO);
		}
	}

	/**
	 * @param aLotteryEO lottery
	 * @return competition year
	 */
	public Integer resolvePrizeDefinitionYear(BCcLotteryEO aLotteryEO) {

		Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = aLotteryEO.getLotterySaleEvaluationGroupCollection();
		BCcDataId competitionId = lotterySaleEvaluationGroupCollection
				.stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition().getCompetitionId())
				.orElseThrow(() -> new IllegalStateException("Illegal lottery [" + aLotteryEO.getLotteryId() + "]"));

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionId);
		Integer year = provider.getCompetitionYear();

		return year;
	}

}

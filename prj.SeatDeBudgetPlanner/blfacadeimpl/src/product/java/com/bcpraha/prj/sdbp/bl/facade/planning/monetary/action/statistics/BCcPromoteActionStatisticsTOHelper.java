package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCsPromoteActionUtils;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionStatisticsReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsOverviewGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsOverviewItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCigdPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionStatisticsItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsTOHelper}
 * </p>
 * <p>
 * Description: Promote action statistics TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 11:15 AM
 */
@Service
public class BCcPromoteActionStatisticsTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPromoteActionStatisticsOverviewOTO}
	 *
	 * @param aPromoteActionStatisticsOverviewOTO OTO to fill
	 * @param aOverdraftAmountOTO the "overdraft amount" item
	 * @param aUnderdraftAmountOTO the "underdraft amount" item
	 * @param aOverdraftVolumeOTO the "overdraft volume" item
	 * @param aUnderdraftVolumeOTO the "underdraft volume" item
	 * @return filled OTO
	 */
	public BCigdPromoteActionStatisticsOverviewOTO fillPromoteActionStatisticsOverviewOTO(
			BCigdPromoteActionStatisticsOverviewOTO aPromoteActionStatisticsOverviewOTO,
			BCiPromoteActionStatisticsOverviewGroupItemOTO aOverdraftAmountOTO,
			BCiPromoteActionStatisticsOverviewGroupItemOTO aUnderdraftAmountOTO,
			BCiPromoteActionStatisticsOverviewGroupItemOTO aOverdraftVolumeOTO,
			BCiPromoteActionStatisticsOverviewGroupItemOTO aUnderdraftVolumeOTO) {

		aPromoteActionStatisticsOverviewOTO.setOverdraftAmount(aOverdraftAmountOTO);
		aPromoteActionStatisticsOverviewOTO.setUnderdraftAmount(aUnderdraftAmountOTO);
		aPromoteActionStatisticsOverviewOTO.setOverdraftVolume(aOverdraftVolumeOTO);
		aPromoteActionStatisticsOverviewOTO.setUnderdraftVolume(aUnderdraftVolumeOTO);

		return aPromoteActionStatisticsOverviewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsOverviewGroupItemOTO}
	 *
	 * @param aPromoteActionStatisticsOverviewGroupItemOTO OTO to fill
	 * @param aYellowWarningItemOTO the item with "yellow" traffic light warning
	 * @param aRedWarningItemOTO the item with "red" traffic light warning
	 * @return filled OTO
	 */
	public BCigdPromoteActionStatisticsOverviewGroupItemOTO fillPromoteActionStatisticsOverviewGroupItemOTO(
			BCigdPromoteActionStatisticsOverviewGroupItemOTO aPromoteActionStatisticsOverviewGroupItemOTO,
			BCiPromoteActionStatisticsOverviewItemOTO aYellowWarningItemOTO,
			BCiPromoteActionStatisticsOverviewItemOTO aRedWarningItemOTO) {

		aPromoteActionStatisticsOverviewGroupItemOTO.setYellowWarningItem(aYellowWarningItemOTO);
		aPromoteActionStatisticsOverviewGroupItemOTO.setRedWarningItem(aRedWarningItemOTO);

		return aPromoteActionStatisticsOverviewGroupItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsOverviewItemOTO}
	 *
	 * @param aPromoteActionStatisticsOverviewItemOTO OTO to fill
	 * @param aPromoteActionCount the number of promote actions
	 * @param aPromoteActionGridViewType the grid view types
	 * @param aViewPromoteActionListPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionStatisticsOverviewItemOTO fillPromoteActionStatisticsOverviewItemOTO(
			BCigdPromoteActionStatisticsOverviewItemOTO aPromoteActionStatisticsOverviewItemOTO,
			Integer aPromoteActionCount,
			BCnPromoteActionGridViewType aPromoteActionGridViewType,
			BCnPermissionLevel aViewPromoteActionListPermissionLevel) {

		aPromoteActionStatisticsOverviewItemOTO.setPromoteActionCount(aPromoteActionCount);
		aPromoteActionStatisticsOverviewItemOTO.setPromoteActionGridViewType(aPromoteActionGridViewType);
		aPromoteActionStatisticsOverviewItemOTO.setViewPromoteActionListPermissionLevel(aViewPromoteActionListPermissionLevel);

		return aPromoteActionStatisticsOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsItemOTO}
	 *
	 * @param aPromoteActionStatisticsItemOTO OTO to fill
	 * @param aItemName item name
	 * @param aItemLevel item level
	 * @param aPromoteActionStatisticsItemEO promote action statistics EO
	 * @param aIncludeForecast include forecast to calculate delta
	 * @param aElapsedPeriodPortion elapsed period portion in values from 0 to 1, or NULL
	 * @param aChildList child list
	 * @return filled OTO
	 */
	public BCigdPromoteActionStatisticsItemOTO fillPromoteActionStatisticsItemOTO(
			BCigdPromoteActionStatisticsItemOTO aPromoteActionStatisticsItemOTO,
			String aItemName,
			Integer aItemLevel,
			BCcPromoteActionStatisticsItemEO aPromoteActionStatisticsItemEO,
			boolean aIncludeForecast,
			BigDecimal aElapsedPeriodPortion,
			List<BCiPromoteActionStatisticsItemOTO> aChildList) {

		aPromoteActionStatisticsItemOTO.setItemName(aItemName);
		aPromoteActionStatisticsItemOTO.setItemLevel(aItemLevel);

		Integer totalVolumeValue = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getTotalVolumeValue(),
				0);
		BigDecimal totalVolumeValueRate = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getTotalVolumeValueRate(),
				BigDecimal.ZERO);
		Integer actualCarCount = BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getActualCarCount(), 0);
		BigDecimal actualAmount = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getActualAmount(),
				BigDecimal.ZERO);
		BigDecimal actualAmountPerCar = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getActualAmountPerCar(),
				BigDecimal.ZERO);
		Integer actualVolumeValue = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getActualVolumeValue(),
				0);
		BigDecimal actualVolumeValueRate = actualVolumeValue.equals(0)
				? BigDecimal.ZERO
				: BCsCommonUtils.divideIntegersAsPercentage(actualCarCount, actualVolumeValue);

		aPromoteActionStatisticsItemOTO.setTotalVolumeValue(totalVolumeValue);
		aPromoteActionStatisticsItemOTO.setTotalVolumeValueRate(totalVolumeValueRate);
		aPromoteActionStatisticsItemOTO.setActualVolumeValueRate(actualVolumeValueRate);
		aPromoteActionStatisticsItemOTO.setPlannedUpe(aPromoteActionStatisticsItemEO.getPlannedUpe());
		aPromoteActionStatisticsItemOTO.setActualUpe(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getActualUpe(),
				BigDecimal.ZERO));

		aPromoteActionStatisticsItemOTO.setActualCarCount(actualCarCount);
		aPromoteActionStatisticsItemOTO.setActualAmount(actualAmount);
		aPromoteActionStatisticsItemOTO.setActualAmountPerCar(actualAmountPerCar);

		aPromoteActionStatisticsItemOTO.setForecastCarCount(BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastCarCount(), 0));
		aPromoteActionStatisticsItemOTO.setForecastAmount(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getForecastAmount(),
				BigDecimal.ZERO));
		aPromoteActionStatisticsItemOTO.setForecastAmountPerCar(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getForecastAmountPerCar(),
				BigDecimal.ZERO));

		aPromoteActionStatisticsItemOTO.setTotalCarCount(BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getTotalCarCount(), 0));
		aPromoteActionStatisticsItemOTO.setTotalAmount(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getTotalAmount(),
				BigDecimal.ZERO));
		aPromoteActionStatisticsItemOTO.setTotalAmountPerCar(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getTotalAmountPerCar(),
				BigDecimal.ZERO));

		BigDecimal plannedAmount = BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getPlannedAmount(),
				BigDecimal.ZERO);

		BigDecimal forecastWithoutPrognosisForecastAmount = BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithoutPrognosisForecastAmount(), BigDecimal.ZERO);

		int forecastWithPrognosisCarCount = BCsPromoteActionUtils.calculateForecastWithPrognosisCarCount(
				aElapsedPeriodPortion,
				actualVolumeValue);

		BigDecimal forecastWithoutPrognosisPlannedBudget;
		if (aElapsedPeriodPortion == null || aElapsedPeriodPortion.equals(BigDecimal.ZERO)) {
			forecastWithoutPrognosisPlannedBudget = BigDecimal.ZERO;
		}
		else {
			forecastWithoutPrognosisPlannedBudget = plannedAmount.multiply(aElapsedPeriodPortion);
		}

		BigDecimal forecastWithPrognosisForecastAmount = BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithPrognosisForecastAmount(), BigDecimal.ZERO);
		BigDecimal forecastWithPrognosisActualAmount = BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithPrognosisActualAmount(), BigDecimal.ZERO);

		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisCarCount(actualVolumeValue);
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisPlannedCarCount(
				BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithoutPrognosisPlannedCarCount(), 0));
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisPlannedBudget(forecastWithoutPrognosisPlannedBudget);
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisForecastAmount(
				forecastWithoutPrognosisForecastAmount);
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisActualAmount(actualAmount);
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisDeltaForecastAmount(BCsCommonUtils.subtractBigDecimals(
				forecastWithoutPrognosisPlannedBudget,
				forecastWithoutPrognosisForecastAmount));
		aPromoteActionStatisticsItemOTO.setForecastWithoutPrognosisDeltaActualAmount(BCsCommonUtils.subtractBigDecimals(
				forecastWithoutPrognosisPlannedBudget,
				actualAmount));

		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisCarCount(forecastWithPrognosisCarCount);
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisPlannedCarCount(
				BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithPrognosisPlannedCarCount(), BigDecimal.ZERO));
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisActualCarCount(
				BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getForecastWithPrognosisActualCarCount(), BigDecimal.ZERO));
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisPlannedBudget(plannedAmount);
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisForecastAmount(forecastWithPrognosisForecastAmount);
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisActualAmount(forecastWithPrognosisActualAmount);
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisDeltaForecastAmount(BCsCommonUtils.subtractBigDecimals(
				plannedAmount,
				forecastWithPrognosisForecastAmount));
		aPromoteActionStatisticsItemOTO.setForecastWithPrognosisDeltaActualAmount(BCsCommonUtils.subtractBigDecimals(
				plannedAmount,
				forecastWithPrognosisActualAmount));

		aPromoteActionStatisticsItemOTO.setPlannedCarCount(BCsCommonUtils.coalesce(aPromoteActionStatisticsItemEO.getPlannedCarCount(), 0));
		aPromoteActionStatisticsItemOTO.setPlannedAmount(plannedAmount);
		aPromoteActionStatisticsItemOTO.setPlannedAmountPerCar(BCsCommonUtils.coalesce(
				aPromoteActionStatisticsItemEO.getPlannedAmountPerCar(),
				BigDecimal.ZERO));

		Integer deltaCarCount = (aIncludeForecast)
				? aPromoteActionStatisticsItemEO.getTotalCarCount()
				: aPromoteActionStatisticsItemEO.getActualCarCount();
		deltaCarCount = BCsCommonUtils.subtractIntegers(deltaCarCount, aPromoteActionStatisticsItemEO.getPlannedCarCount());
		BigDecimal deltaCarAmount = (aIncludeForecast)
				? aPromoteActionStatisticsItemEO.getTotalAmount()
				: aPromoteActionStatisticsItemEO.getActualAmount();
		deltaCarAmount = BCsCommonUtils.subtractBigDecimals(deltaCarAmount, aPromoteActionStatisticsItemEO.getPlannedAmount());

		aPromoteActionStatisticsItemOTO.setDeltaCarCount(BCsCommonUtils.coalesce(deltaCarCount, 0));
		aPromoteActionStatisticsItemOTO.setDeltaAmount(BCsCommonUtils.coalesce(deltaCarAmount, BigDecimal.ZERO));
		aPromoteActionStatisticsItemOTO.setDeltaAmountPerCar(BCsCommonUtils.coalesce(BCsCommonUtils.divideBigDecimals(
				deltaCarAmount,
				deltaCarCount,
				2), BigDecimal.ZERO));

		aPromoteActionStatisticsItemOTO.setChildren(aChildList);
		aPromoteActionStatisticsItemOTO.setExpanded(true);
		aPromoteActionStatisticsItemOTO.setLeaf(aChildList.isEmpty());

		return aPromoteActionStatisticsItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsDataOTO}
	 *
	 * @param aPromoteActionStatisticsDataOTO OTO fill
	 * @param aPromoteActionVersionEO promote action plan version EO
	 * @param aPromoteActionCarBrand filtering type
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping
	 * @param aIsIncludeForecast include forecast
	 * @param aPromoteActionStatisticsItemList promote action statistics item list
	 * @param aPromoteActionCarBrandFilterModificationPermissionLevel permission level
	 * @param aPromoteActionStatisticsGenerationPermissionLevel promote action statistic generation permission level
	 * @param aExternalActionDataUpdatingPermissionLevel permission level
	 * @return the filled OTO
	 */
	public BCigdPromoteActionStatisticsDataOTO fillPromoteActionStatisticsDataOTO(
			BCigdPromoteActionStatisticsDataOTO aPromoteActionStatisticsDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			boolean aIsIncludeForecast,
			List<BCiPromoteActionStatisticsItemOTO> aPromoteActionStatisticsItemList,
			BCnPermissionLevel aPromoteActionCarBrandFilterModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionStatisticsGenerationPermissionLevel,
			BCnPermissionLevel aExternalActionDataUpdatingPermissionLevel) {

		aPromoteActionStatisticsDataOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionStatisticsDataOTO.setDataSourceType(aPromoteActionVersionEO.getPromoteAction().getDataSourceType().getText());
		aPromoteActionStatisticsDataOTO.setPromoteActionCarBrand(aPromoteActionCarBrand);
		aPromoteActionStatisticsDataOTO.setPrimaryGroupingType(aPrimaryGroupingType);
		aPromoteActionStatisticsDataOTO.setSecondaryGroupingType(aSecondaryGroupingType);
		aPromoteActionStatisticsDataOTO.setForecastIncluded(aIsIncludeForecast);
		aPromoteActionStatisticsDataOTO.setItemList(aPromoteActionStatisticsItemList);

		aPromoteActionStatisticsDataOTO.setPromoteActionCarBrandFilterModificationPermissionLevel(
				aPromoteActionCarBrandFilterModificationPermissionLevel);
		aPromoteActionStatisticsDataOTO.setPromoteActionStatisticsGenerationPermissionLevel(aPromoteActionStatisticsGenerationPermissionLevel);
		aPromoteActionStatisticsDataOTO.setExternalActionDataUpdatingPermissionLevel(aExternalActionDataUpdatingPermissionLevel);

		return aPromoteActionStatisticsDataOTO;

	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsReportItemOTO}
	 *
	 * @param aPromoteActionStatisticsReportItemOTO TO to fill
	 * @return the filled TO
	 */
	public BCigdPromoteActionStatisticsReportItemOTO fillPromoteActionStatisticsReportItemOTO(
			BCigdPromoteActionStatisticsReportItemOTO aPromoteActionStatisticsReportItemOTO) {

		return aPromoteActionStatisticsReportItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionStatisticsReportDataOTO}
	 *
	 * @param aPromoteActionStatisticsReportDataOTO TO to fill
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aPromoteActionStatisticsItemList promote action statistics item OTO list
	 * @param aIsForecastIncluded is forecast included
	 * @param aIsForecastWithPrognosisIncluded is forecast with prognosis included
	 * @param aTreeHeight height of the tree
	 * @return the filled TO
	 */
	public BCigdPromoteActionStatisticsReportDataOTO fillPromoteActionStatisticsReportDataOTO(
			BCigdPromoteActionStatisticsReportDataOTO aPromoteActionStatisticsReportDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			List<BCiPromoteActionStatisticsItemOTO> aPromoteActionStatisticsItemList,
			boolean aIsForecastIncluded,
			Boolean aIsForecastWithPrognosisIncluded,
			Integer aTreeHeight) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		aPromoteActionStatisticsReportDataOTO.setPromoteActionName(promoteActionEO.getPromoteActionName());
		aPromoteActionStatisticsReportDataOTO.setVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionStatisticsReportDataOTO.setDataSourceType(aPromoteActionVersionEO.getPromoteAction().getDataSourceType());
		aPromoteActionStatisticsReportDataOTO.setForecastIncluded(aIsForecastIncluded);
		aPromoteActionStatisticsReportDataOTO.setForecastWithPrognosisIncluded(aIsForecastWithPrognosisIncluded);
		aPromoteActionStatisticsReportDataOTO.setItemList(aPromoteActionStatisticsItemList);
		aPromoteActionStatisticsReportDataOTO.setTreeHeight(aTreeHeight);

		return aPromoteActionStatisticsReportDataOTO;
	}

}

package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterBaselineBudgetOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCigdPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCigdPromoteActionAnalysisFilterBaselineBudgetOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCigdPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCigdPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionAnalysisReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionAnalysisReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisTOHelper}
 * </p>
 * <p>
 * Description: Promote Action Analysis T O Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.03.2023 7:56
 */
@Service
public class BCcPromoteActionAnalysisTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPromoteActionAnalysisFilterOTO}
	 *
	 * @param aPromoteActionAnalysisFilterOTO TO to fill
	 * @param aBaselineBudgetList baseline budget list
	 * @return filled TO
	 */
	public BCigdPromoteActionAnalysisFilterOTO fillPromoteActionAnalysisFilterOTO(
			BCigdPromoteActionAnalysisFilterOTO aPromoteActionAnalysisFilterOTO,
			List<BCiPromoteActionAnalysisFilterBaselineBudgetOTO> aBaselineBudgetList) {

		aPromoteActionAnalysisFilterOTO.setBaselineBudgetList(aBaselineBudgetList);

		return aPromoteActionAnalysisFilterOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionAnalysisFilterBaselineBudgetITO}
	 *
	 * @param aPromoteActionAnalysisFilterBaselineBudgetOTO TO to fill
	 * @param aCarBrand car brand
	 * @param aBaselineBudget baseline budget
	 * @return filled TO
	 */
	public BCigdPromoteActionAnalysisFilterBaselineBudgetOTO fillPromoteActionAnalysisFilterBaselineBudgetOTO(
			BCigdPromoteActionAnalysisFilterBaselineBudgetOTO aPromoteActionAnalysisFilterBaselineBudgetOTO,
			BCnCarBrand aCarBrand,
			BCiKeyValueOTO<BCcDataId, String> aBaselineBudget) {

		aPromoteActionAnalysisFilterBaselineBudgetOTO.setCarBrand(aCarBrand);
		aPromoteActionAnalysisFilterBaselineBudgetOTO.setBaselineBudget(aBaselineBudget);

		return aPromoteActionAnalysisFilterBaselineBudgetOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionAnalysisDataOTO}
	 *
	 * @param aPromoteActionAnalysisDataOTO TO to fill
	 * @param aItemList item list
	 * @param aTotalItem total item
	 * @param aPromoteActionAnalysisReportGeneratingPermissionLevel promote action analysis report generating permission level
	 * @return filled TO
	 */
	public BCigdPromoteActionAnalysisDataOTO fillPromoteActionAnalysisDataOTO(
			BCigdPromoteActionAnalysisDataOTO aPromoteActionAnalysisDataOTO,
			List<BCiPromoteActionAnalysisItemOTO> aItemList,
			BCiPromoteActionAnalysisItemOTO aTotalItem,
			BCnPermissionLevel aPromoteActionAnalysisReportGeneratingPermissionLevel) {

		aPromoteActionAnalysisDataOTO.setItemList(aItemList);
		aPromoteActionAnalysisDataOTO.setTotalItem(aTotalItem);
		aPromoteActionAnalysisDataOTO.setPromoteActionAnalysisReportGenerationPermissionLevel(
				aPromoteActionAnalysisReportGeneratingPermissionLevel);
		return aPromoteActionAnalysisDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionAnalysisReportDataOTO}
	 *
	 * @param aPromoteActionAnalysisReportDataOTO TO to fill
	 * @param aPromoteActionAnalysisType promote action analysis type
	 * @param aItemList item list
	 * @param aTotalItem total item
	 * @return filled TO
	 */
	public BCigdPromoteActionAnalysisReportDataOTO fillPromoteActionAnalysisReportDataOTO(
			BCigdPromoteActionAnalysisReportDataOTO aPromoteActionAnalysisReportDataOTO,
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			List<BCiPromoteActionAnalysisItemOTO> aItemList,
			BCiPromoteActionAnalysisItemOTO aTotalItem) {

		aPromoteActionAnalysisReportDataOTO.setPromoteActionAnalysisType(aPromoteActionAnalysisType);
		aPromoteActionAnalysisReportDataOTO.setItemList(aItemList);
		aPromoteActionAnalysisReportDataOTO.setTotalItem(aTotalItem);
		return aPromoteActionAnalysisReportDataOTO;
	}


	/**
	 * Fills {@link BCiPromoteActionAnalysisItemOTO}
	 *
	 * @param aPromoteActionAnalysisItemOTO TO to fill
	 * @param aItemId item id
	 * @param aItemName item name
	 * @param aPlannedUnits planned units
	 * @param aForecastUnits forecast units
	 * @param aDeltaUnits delta units
	 * @param aActualUnits actual units
	 * @param aPlannedUpe planned upe
	 * @param aForecastUpe forecast upe
	 * @param aDeltaUpe delta upe
	 * @param aPlannedAmountPerUnit planned amount per unit
	 * @param aForecastAmountPerUnit forecast amount per unit
	 * @param aActualAmountPerUnit actual amount per unit
	 * @param aDeltaAmountPerUnit delta amount per unit
	 * @param aPlannedAmount planned amount
	 * @param aForecastAmount forecast amount
	 * @param aActualAmount actual amount
	 * @param aDeltaAmount delta amount
	 * @return filled TO
	 */
	public BCigdPromoteActionAnalysisItemOTO fillPromoteActionAnalysisItemOTO(
			BCigdPromoteActionAnalysisItemOTO aPromoteActionAnalysisItemOTO,
			BCcDataId aItemId,
			String aItemName,
			String aItemCode,
			Integer aPlannedUnits,
			Integer aForecastUnits,
			Integer aActualUnits,
			Integer aDeltaUnits,
			BigDecimal aPlannedUpe,
			BigDecimal aForecastUpe,
			BigDecimal aDeltaUpe,
			BigDecimal aPlannedAmountPerUnit,
			BigDecimal aForecastAmountPerUnit,
			BigDecimal aActualAmountPerUnit,
			BigDecimal aDeltaAmountPerUnit,
			BigDecimal aPlannedAmount,
			BigDecimal aForecastAmount,
			BigDecimal aActualAmount,
			BigDecimal aDeltaAmount) {

		aPromoteActionAnalysisItemOTO.setItemId(aItemId);
		aPromoteActionAnalysisItemOTO.setItemName(aItemName);
		aPromoteActionAnalysisItemOTO.setItemCode(aItemCode);
		aPromoteActionAnalysisItemOTO.setIsSelected(false); /* HPTASK vojtech.foret 28.03.2023 12:09  */

		aPromoteActionAnalysisItemOTO.setPlannedUnits(aPlannedUnits);
		aPromoteActionAnalysisItemOTO.setForecastUnits(aForecastUnits);
		aPromoteActionAnalysisItemOTO.setActualUnits(aActualUnits);
		aPromoteActionAnalysisItemOTO.setDeltaUnits(aDeltaUnits);

		aPromoteActionAnalysisItemOTO.setPlannedUpe(aPlannedUpe);
		aPromoteActionAnalysisItemOTO.setForecastUpe(aForecastUpe);
		aPromoteActionAnalysisItemOTO.setDeltaUpe(aDeltaUpe);

		aPromoteActionAnalysisItemOTO.setPlannedAmountPerUnit(aPlannedAmountPerUnit);
		aPromoteActionAnalysisItemOTO.setForecastAmountPerUnit(aForecastAmountPerUnit);
		aPromoteActionAnalysisItemOTO.setActualAmountPerUnit(aActualAmountPerUnit);
		aPromoteActionAnalysisItemOTO.setDeltaAmountPerUnit(aDeltaAmountPerUnit);

		aPromoteActionAnalysisItemOTO.setPlannedAmount(aPlannedAmount);
		aPromoteActionAnalysisItemOTO.setForecastAmount(aForecastAmount);
		aPromoteActionAnalysisItemOTO.setActualAmount(aActualAmount);
		aPromoteActionAnalysisItemOTO.setDeltaAmount(aDeltaAmount);

		return aPromoteActionAnalysisItemOTO;
	}
}

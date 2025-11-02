package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisDataResolver}
 * </p>
 * <p>
 * Description: Budget analysis data resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2021 11:28
 */
public interface BCiBudgetAnalysisDataResolver {

	/**
	 * @param aGroupingType grouping type
	 * @param aKpiType kpi type
	 * @param aCarModelSetEO car model set EO
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSourceMonetaryBasisType source monetary basis type
	 * @param aSourceBaselineBudgetEO source baseline budget
	 * @param aSourceDataSourceType source data source type
	 * @param aSourceVolumeBasisVersionEO source volume basis version EO
	 * @param aSourcePenetrationPercentage penetration percentage
	 * @param aTargetMonetaryBasisType target monetary basis type
	 * @param aTargetBaselineBudgetEO target baseline budget
	 * @param aTargetVolumeBasisVersionEO target volume basis version EO
	 * @param aTargetDataSourceType target data source type
	 * @param aTargetPenetrationPercentage target penetration percentage
	 * @param aPromoteActionTypeBudgetGroupList group list
	 * @param aPromoteActionVersionList promote action version list
	 * @param aCarModelIdList car model id list
	 * @param aCustomerCategoryIdList customer category EO
	 * @return analysis data OTO
	 */
	BCiBudgetAnalysisDataOTO resolveBudgetAnalysisData(
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCnBudgetAnalysisKpiType aKpiType,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCnBudgetAnalysisMonetaryBasisType aSourceMonetaryBasisType,
			BCcBaselineBudgetEO aSourceBaselineBudgetEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BigDecimal aSourcePenetrationPercentage,
			BCnBudgetAnalysisMonetaryBasisType aTargetMonetaryBasisType,
			BCcBaselineBudgetEO aTargetBaselineBudgetEO,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			BigDecimal aTargetPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList);

	/**
	 * Resolves supported car model list
	 *
	 * @param aCarModelSetEO car model set
	 * @param aCarBrand car brand
	 * @param aSourceVolumeBasisVersionEO source volume basis version EO
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionEO target volume basis version EO
	 * @param aTargetDataSourceType target data source type
	 * @param aPromoteActionVersionList promote action version list
	 * @param aConverter converter
	 * @param <T> result type
	 * @return car model list
	 */
	<T> List<T> resolveSupportedCarModelList(
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			Function<BCcCarModelEO, T> aConverter);

	/**
	 * Resolves supported customer categories
	 *
	 * @param aSourceVolumeBasisVersionEO source volume basis version EO
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionEO target volume basis version EO
	 * @param aTargetDataSourceType target data source type
	 * @param aPromoteActionVersionList promote action version list
	 * @return supported customer categories
	 */
	BCiBudgetAnalysisCustomerCategoryData resolveSupportedCustomerCategoryData(
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList);

	interface BCiBudgetAnalysisCustomerCategoryData {

		/**
		 * @return customer category structure
		 */
		BCcCustomerCategoryStructureEO getCustomerCategoryStructure();

		/**
		 * @return supported customer categories
		 */
		List<BCiCustomerCategoryInfo> getCustomerCategoryList();

	}

}

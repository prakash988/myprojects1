package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisFacade}
 * </p>
 * <p>
 * Description: Promote action analysis facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.03.2023 22:03
 */
@Validated
public interface BCiPromoteActionAnalysisFacade {


	/**
	 * Gets promote action analysis filter data
	 *
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the existing filter (pass NULL for retrieving the default values)
	 * @return the promote action analysis filter data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionAnalysisFilterOTO getPromoteActionAnalysisFilter(
			@NotNull BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@Valid @ValidTO BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO);

	/**
	 * Gets promote action analysis data
	 *
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the  filter
	 * @return promote action analysis data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionAnalysisDataOTO getPromoteActionAnalysisData(
			@NotNull BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@NotNull @Valid @ValidTO BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO);

	/**
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the  filter
	 * @return the reference to the async process
	 */
	@NotNull
	String getPromoteActionAnalysisReportAsyncProcess(
			@NotNull BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@NotNull @Valid @ValidTO BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO);

	/**
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the  filter
	 * @return document id identifying the stored document
	 */
	@NotNull
	BCcDataId getPromoteActionAnalysisReport(
			@NotNull BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@NotNull @Valid @ValidTO BCiPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO);

	/**
	 * Gets the list of available planning sheets
	 *
	 * @param aYear the year
	 * @param aDataSourceTypeList the data source type list (filter)
	 * @return the list of available planning sheets
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPlanningSheetKeyValueOTO> getAvailablePlanningSheetList(
			@NotNull Integer aYear,
			List<BCnDataSourceType> aDataSourceTypeList);

	/**
	 * Gets the list of available baseline budgets
	 * @param aYear the year
	 * @param aCarBrand the car brand
	 * @return the list of available baseline budgets
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableBaselineBudgetList(@NotNull Integer aYear, @NotNull BCnCarBrand aCarBrand);

	/**
	 * Gets the list of available promote actions
	 *
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCustomerCategoryIdList customer category id list
	 * @return the list of available promote actions
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionList(
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			List<BCcDataId> aCustomerCategoryIdList);

	/**
	 * Gets the list of available car models
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @return the list of available car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(@NotNull Integer aYear);

	/**
	 * Gets the list of available customer categories
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @return the list of available customer categories
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryList(@NotNull Integer aYear);

	/**
	 * Gets the list of available promote action type groups
	 *
	 * @return the list of available promote action type groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionTypeGroupList();

	/**
	 * Gets the list of available data source types
	 *
	 * @return the list of available data source types
	 */
	@NotNull
	List<BCnDataSourceType> getAvailableDataSourceTypeList();

}

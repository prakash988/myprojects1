package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBenefitGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiNewBenefitITO;

/**
 * <p>
 * Title: {@link BCiBenefitFacade}
 * </p>
 * <p>
 * Description: Benefit Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 11:50
 */
@Validated
public interface BCiBenefitFacade {

	/**
	 * Gets browse view for the benefit
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the benefit
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenefitBrowseViewOTO getBenefitBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify benefit grid configuration according to given view type.
	 *
	 * @param aViewType benefit view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBenefitGridConfiguration(
			@NotNull BCnBenefitGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBenefitBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets benefit detail
	 *
	 * @param aBenefitId the identifier of the benefit
	 * @return benefit detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenefitDetailOTO getBenefitDetail(@NotNull BCcDataId aBenefitId);

	/**
	 * Gets benefit detail
	 *
	 * @return benefit
	 */
	@NotNull
	@ValidTO
	BCiBenefitDetailOTO getBenefitDetailForNew();

	/**
	 * Creates new benefit
	 *
	 * @param aNewBenefitITO the input data
	 * @return identifier of the new benefit
	 */
	@NotNull
	BCcDataId createBenefit(@NotNull @Valid @ValidTO BCiNewBenefitITO aNewBenefitITO);

	/**
	 * Modifies benefit
	 *
	 * @param aChangedBenefitITO the input data
	 */
	void modifyBenefit(@NotNull @Valid @ValidTO BCiChangedBenefitITO aChangedBenefitITO);

	/**
	 * Deletes benefit
	 *
	 * @param aBenefitId the identifier of the benefit
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteBenefit(@NotNull BCcDataId aBenefitId, @NotNull Long aChangeTimestamp);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

}

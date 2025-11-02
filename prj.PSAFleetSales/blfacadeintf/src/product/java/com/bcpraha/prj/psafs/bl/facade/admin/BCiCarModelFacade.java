package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiCarModelSetConditionTemplateDataITO;

/**
 * <p>
 * Title: {@link BCiCarModelFacade}
 * </p>
 * <p>
 * Description: Car model (admin) facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 30.5.2018 20:06:14
 */

@Validated
public interface BCiCarModelFacade {

	/* Car model set management */

	/**
	 * Gets browse view for the car model sets
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the car model sets
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aViewType car model set view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelSetGridConfiguration(
			@NotNull BCnCarModelSetGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelSetBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarModelSetBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets car model set detail
	 *
	 * @param aCarModelSetId the identifier of the car model set
	 * @return car model set detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetDetailOTO getCarModelSetDetail(@NotNull BCcDataId aCarModelSetId);

	/**
	 * Gets car model set detail
	 *
	 * @param aCarModelSetId the identifier of the car model set (the source of the copying)
	 * @return car model set detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelSetDetailOTO getCarModelSetDetailForNew(BCcDataId aCarModelSetId);

	/**
	 * Gets car model set member item
	 *
	 * @param aCarModelId the car model identifier
	 * @param aSortOrder sort order
	 * @return new car model set member
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetMemberItemOTO getNewCarModelSetMember(@NotNull BCcDataId aCarModelId, @NotNull Integer aSortOrder);

	/**
	 * Creates new car model set
	 *
	 * @param aNewCarModelSetITO the input data
	 * @return identifier of the new car model set
	 */
	@NotNull
	BCcDataId createCarModelSet(@NotNull @Valid @ValidTO BCiNewCarModelSetITO aNewCarModelSetITO);

	/**
	 * Modifies car model set
	 *
	 * @param aChangedCarModelSetITO the input data
	 */
	void modifyCarModelSet(@NotNull @Valid @ValidTO BCiChangedCarModelSetITO aChangedCarModelSetITO);

	/**
	 * Deletes car model set
	 *
	 * @param aCarModelSetId the identifier of the car model set
	 */
	void deleteCarModelSet(@NotNull BCcDataId aCarModelSetId);

	/**
	 * Validates car model set
	 *
	 * @param aCarModelIdList car model id list
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelSetValidationResultOTO validateCarModelSet(@NotNull List<BCcDataId> aCarModelIdList);

	/**
	 * Get identifier to the generated car model set condition template.
	 *
	 * @param aCarModelSetConditionTemplateDataITO data ITO
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCarModelSetConditionTemplate(@NotNull @Valid @ValidTO BCiCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCarModelSetConditionTemplateDataITO data ITO
	 * @return process ID
	 */
	@NotNull
	String getCarModelSetConditionTemplateAsyncProcess(@NotNull @Valid @ValidTO BCiCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO);


	/* Car model management */

	/**
	 * Gets browse view for the car models
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the car models
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelBrowseViewOTO getCarModelBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aViewType car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			@NotNull BCnCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarModelBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets car model  detail
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return car model  detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetail(@NotNull BCcDataId aCarModelId);

	/**
	 * Gets car model  detail
	 *
	 * @param aCarModelId the identifier of the car model (source for copying)
	 * @return car model  detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetailForNew(BCcDataId aCarModelId);

	/**
	 * Creates new car model
	 *
	 * @param aNewCarModelITO the input data
	 * @return identifier of the new car model
	 */
	@NotNull
	BCcDataId createCarModel(@NotNull @Valid @ValidTO BCiNewCarModelITO aNewCarModelITO);

	/**
	 * Modifies car model
	 *
	 * @param aChangedCarModelITO the input data
	 * @param aUpdateUsedCarModel update ued car model
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelModificationResultOTO modifyCarModel(
			@NotNull @Valid @ValidTO BCiChangedCarModelITO aChangedCarModelITO,
			boolean aUpdateUsedCarModel);

	/**
	 * Deletes car model
	 *
	 * @param aCarModelId the identifier of the car model
	 */
	void deleteCarModel(@NotNull BCcDataId aCarModelId);

	/**
	 * Get identifier to the exported affected lcdv codes.
	 *
	 * @param aCarModelId the car model identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getAffectedLcdvCodesReport(@NotNull BCcDataId aCarModelId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCarModelId the car model identifier
	 * @return process ID
	 */
	@NotNull
	String getAffectedLcdvCodesReportAsyncProcess(@NotNull BCcDataId aCarModelId);

	/* Support methods */

	/**
	 * Gets available car line list
	 *
	 * @param aSearchPattern search pattern
	 * @return available car line list
	 */
	@Valid
	@ValidTO
	@NotNull
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(String aSearchPattern);

	/**
	 * Gets available car model attribute value list
	 *
	 * @param aCarModelAttributeType the car model attribute type
	 * @param aCarLineId the identifier of the car line
	 * @param aSearchPattern the search pattern
	 * @return available car model attribute value list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			@NotNull BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aCarLineId,
			String aSearchPattern);

	/**
	 * Gets default car utilization
	 *
	 * @param aCarLineId the identifier of the car line
	 * @return default car utilization
	 */
	@Valid
	@ValidTO
	BCiKeyValueOTO<String, String> getDefaultCarUtilization(@NotNull BCcDataId aCarLineId);

	/**
	 * Gets available car model list
	 *
	 * @param aYear the year
	 * @param aSearchPattern the search pattern
	 * @param aExcludedCarModelIdList excluded car model ids
	 * @return car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			@NotNull Integer aYear,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList);

	/**
	 * Gets available year list
	 *
	 * @return year list
	 */
	List<Integer> getAvailableYearList();

	/**
	 * @return customer contract condition type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnCustomerContractConditionTemplateType> getAvailableCustomerContractConditionTemplateTypeList();

	/**
	 * Gets available customer contract condition contract type list
	 *
	 * @return contract type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerContractTypeList();

	/**
	 * @return available car model type list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiLocalizedEnumOTO> getAvailableCarModelTypeListForFilter();
}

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCapReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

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
	BCiCarModelSetBrowseViewOTO getCarModelSetBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	String getCarModelSetBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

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
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aCarModelSetId the identifier of the car model set (the source of the copying)
	 * @return car model set detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelSetDetailOTO getCarModelSetDetailForNew(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCarModelSetId);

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
	 * Pushes car model set
	 *
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aForcePublishing force publishing
	 * @return publishing result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO publishCarModelSet(@NotNull BCcDataId aCarModelSetId, boolean aForcePublishing);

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



	/* Car model management */

	/**
	 * Gets browse view for the car models
	 *
	 * @param aCarModelDefinitionTypeFilter car model definition type filter
	 * @param aDataFilter Data filter
	 * @return browse view for the car models
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelBrowseViewOTO getCarModelBrowseView(
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aViewType car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aCarModelDefinitionTypeFilter car model definition type filter
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelGridConfiguration(
			@NotNull BCnCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter);

	/**
	 * @param aCarModelDefinitionTypeFilter car model definition type filter
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelBrowseExportAsyncProcess(
			@NotNull BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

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
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @return car model  detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetailForNew(
			BCcDataId aCarModelId,
			BCcDataId aMarketId,
			BCcDataId aMandantId);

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
	 * @param aUpdateUsedCarModel update used car model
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

	/*  Car model version */

	/**
	 * @param aCarModelId the identifier of the  car model
	 * @return car model version list detail OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionListDetailOTO getCarModelVersionListDetail(@NotNull BCcDataId aCarModelId);

	/**
	 * @param aCarModelId the identifier of the  car model
	 * @param aDataFilter data filter
	 * @return car model default version assignment browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionBrowseViewOTO getCarModelVersionBrowseView(
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify  car model default version assignment grid configuration according to given view type.
	 *
	 * @param aCarModelId the identifier of the  car model
	 * @param aViewType car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelVersionGridConfiguration(
			@NotNull BCcDataId aCarModelId,
			@NotNull BCnCarModelVersionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCarModelId the identifier of the  car model
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelVersionBrowseExportAsyncProcess(
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Modifies car model version
	 *
	 * @param aCarModelId car model id
	 * @param aCarModelVersionId car model version id
	 */
	void modifyDefaultCarModelVersion(@NotNull BCcDataId aCarModelId, BCcDataId aCarModelVersionId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCarModelId the car model identifier
	 * @return process ID
	 */
	@NotNull
	String getAffectedCarModelVersionCodesReportAsyncProcess(@NotNull BCcDataId aCarModelId);

	/* Car model history management */

	/**
	 * Gets browse view for the car model history
	 *
	 * @param aCarModelId car model identifier
	 * @param aDataFilter Data filter
	 * @return browse view for the car model history
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelHistoryBrowseViewOTO getCarModelHistoryBrowseView(
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car model history grid configuration according to given view type.
	 *
	 * @param aCarModelId car model identifier
	 * @param aViewType car model history view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarModelHistoryGridConfiguration(
			@NotNull BCcDataId aCarModelId,
			@NotNull BCnCarModelHistoryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCarModelId car model identifier
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarModelHistoryBrowseExportAsyncProcess(
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* CAP reference management */

	/**
	 * Gets browse view for the CAP reference
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the CAP reference
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCapReferenceBrowseViewOTO getCapReferenceBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify CAP reference grid configuration according to given view type.
	 *
	 * @param aViewType CAP reference view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCapReferenceGridConfiguration(
			@NotNull BCnCapReferenceGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCapReferenceBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets CAP reference detail
	 *
	 * @param aExternalCarModelVersionId the identifier of the external car model version
	 * @return CAP reference detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCapReferenceDetailOTO getCapReferenceDetail(BCcDataId aExternalCarModelVersionId);

	/* Support methods */

	/**
	 * Gets available car line list
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aOriginType origin type
	 * @param aSearchPattern search pattern
	 * @return available car line list
	 */
	@Valid
	@ValidTO
	@NotNull
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			@NotNull BCnDataOriginType aOriginType,
			String aSearchPattern);

	/**
	 * Gets available car model attribute value list
	 *
	 * @param aCarModelAttributeType the car model attribute type
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aOriginType origin type
	 * @param aCarLineId the identifier of the car line
	 * @param aCarModelId the identifier of the car model
	 * @param aSearchPattern the search pattern
	 * @return available car model attribute value list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			@NotNull BCnCarModelAttributeType aCarModelAttributeType,
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			@NotNull BCnDataOriginType aOriginType,
			@NotNull BCcDataId aCarLineId,
			BCcDataId aCarModelId,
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
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aCarModelSetId car model set id
	 * @param aSearchPattern the search pattern
	 * @param aExcludedCarModelIdList excluded car model ids
	 * @return car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			@NotNull Integer aYear,
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aCarModelSetId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList);

	/**
	 * Gets available year list
	 *
	 * @return year list
	 */
	List<Integer> getAvailableYearList();

	/**
	 * @return available car model type list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiLocalizedEnumOTO> getAvailableFilterCarModelTypeList();

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForNewCarModelSet();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantListForNewCarModelSet(@NotNull BCcDataId aMarketId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCarModelSet();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForCarModelSet();

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketListForNewCarModel();

	/**
	 * @param aMarketId the market id
	 * @return available mandant list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantListForNewCarModel(@NotNull BCcDataId aMarketId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCarModel();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForCarModel();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForCapReference();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForCapReference();

}

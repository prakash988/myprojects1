package com.bcpraha.prj.psafs.bl.facade.admin;

import java.math.BigDecimal;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketMandantSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationValidationResultOTO;

/**
 * <p>
 * Title: {@link BCiSystemConfigurationFacade}
 * </p>
 * <p>
 * Description: system configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 9:20
 */
@Validated
public interface BCiSystemConfigurationFacade {

	/**
	 * Gets market system configuration browse view for the system configurations
	 *
	 * @param aDataFilter Data filter
	 * @return market system configuration browse view for the system configurations
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketSystemConfigurationBrowseViewOTO getMarketSystemConfigurationBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify market system configuration grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyMarketSystemConfigurationGridConfiguration(
			@NotNull BCnMarketSystemConfigurationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getMarketSystemConfigurationBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets market system configuration detail
	 *
	 * @param aMarketId the identifier of the market
	 * @return market system configuration detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketSystemConfigurationDetailOTO getMarketSystemConfigurationDetail(@NotNull BCcDataId aMarketId);

	/**
	 * Gets market system configuration base data
	 *
	 * @param aMarketId the identifier of the market
	 * @return market system configuration base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketSystemConfigurationBaseDataOTO getMarketSystemConfigurationBaseData(@NotNull BCcDataId aMarketId);

	/**
	 * Modifies market system configuration
	 *
	 * @param aMarketSystemConfigurationITO the input data
	 */
	void modifyMarketSystemConfiguration(@ValidTO @NotNull @Valid BCiMarketSystemConfigurationITO aMarketSystemConfigurationITO);

	/**
	 * Validates market system configuration attributes
	 *
	 * @param aMarketId the identifier of the market
	 * @param aIsProtocolManagementSupported Indicates whether the protocol management is supported
	 * @param aIsMultiMandantProtocolCreationSupported the flag
	 * @param aIsDefaultDiscountGeneratedInProtocolSolicitation the flag
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketSystemConfigurationValidationResultOTO validateMarketSystemConfigurationAttributes(
			@NotNull BCcDataId aMarketId,
			boolean aIsProtocolManagementSupported,
			boolean aIsMultiMandantProtocolCreationSupported,
	    boolean aIsDefaultDiscountGeneratedInProtocolSolicitation);

	/**
	 * Gets market mandant system configuration browse view for the system configurations
	 *
	 * @param aMarketId the identifier of the market
	 * @param aDataFilter Data filter
	 * @return market mandant system configuration browse view for the system configurations
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketMandantSystemConfigurationBrowseViewOTO getMarketMandantSystemConfigurationBrowseView(
			BCcDataId aMarketId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify market mandant system configuration grid configuration according to given view type.
	 *
	 * @param aMarketId the identifier of the market
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyMarketMandantSystemConfigurationGridConfiguration(
			BCcDataId aMarketId,
			@NotNull BCnMarketMandantSystemConfigurationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aMarketId the identifier of the market
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getMarketMandantSystemConfigurationBrowseExportAsyncProcess(
			BCcDataId aMarketId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets market mandant system configuration detail
	 *
	 * @param aSystemConfigurationId the identifier of the system configuration
	 * @return market mandant system configuration detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketMandantSystemConfigurationDetailOTO getMarketMandantSystemConfigurationDetail(@NotNull BCcDataId aSystemConfigurationId);

	/**
	 * Modifies market mandant system configuration
	 *
	 * @param aMarketMandantSystemConfigurationITO the input data
	 */
	void modifyMarketMandantSystemConfiguration(@ValidTO @NotNull @Valid BCiMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO);

	/**
	 * Validates market mandant system configuration attributes
	 *
	 * @param aSystemConfigurationId the identifier of the system configuration
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aIsProfitabilityStudyMandatoryForFinancialApproval is profitability study mandatory for financial approval
	 * @param aIsScoringToolSupported Is ScoringTool Supported
	 * @param aIsScoringToolSupportedForAllDealers is scoring tool suported for all dealers
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThreshold max automatic solicitation car pools ration threshold
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold max automatic solicitation car count ration threshold
	 * @param aMinAutomaticSolicitationCarCountThreshold minimum AutomaticSolicitation Car Count Threshold
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMarketMandantSystemConfigurationValidationResultOTO validateMarketMandantSystemConfigurationAttributes(
			@NotNull BCcDataId aSystemConfigurationId,
			boolean aIsFinancialApprovalSupported,
			boolean aIsProfitabilityStudyMandatoryForFinancialApproval,
			boolean aIsScoringToolSupported,
			boolean aIsScoringToolSupportedForAllDealers,
			BigDecimal aMaxAutomaticSolicitationCarPoolsRatioThreshold,
			BigDecimal aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
			Integer aMinAutomaticSolicitationCarCountThreshold);

	/**
	 * Gets external system configuration browse view for the system configurations
	 *
	 * @param aMarketId the identifier of the market
	 * @param aDataFilter Data filter
	 * @return external system configuration browse view for the system configurations
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalSystemConfigurationBrowseViewOTO getExternalSystemConfigurationBrowseView(
			BCcDataId aMarketId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify external system configuration grid configuration according to given view type.
	 *
	 * @param aMarketId the identifier of the market
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyExternalSystemConfigurationGridConfiguration(
			BCcDataId aMarketId,
			@NotNull BCnExternalSystemConfigurationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aMarketId the identifier of the market
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getExternalSystemConfigurationBrowseExportAsyncProcess(
			BCcDataId aMarketId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets external system configuration detail
	 *
	 * @param aExternalSystemConfigurationId the identifier of the external system configuration
	 * @return external system configuration detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalSystemConfigurationDetailOTO getExternalSystemConfigurationDetail(@NotNull BCcDataId aExternalSystemConfigurationId);

	/**
	 * @param aSystemConfigurationId the identifier of the system configuration
	 * @return list of central account actor types
	 */
	@NotNull
	List<String> getAvailableCentralAccountActorTypeList(@NotNull BCcDataId aSystemConfigurationId);

	/**
	 * Gets available language list for current user
	 *
	 * @return available language list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantList();
}

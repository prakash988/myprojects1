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
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailTemplateConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiNewEmailTemplateConfigurationITO;

/**
 * <p>
 * Title: {@link BCiEmailTemplateConfigurationFacade}
 * </p>
 * <p>
 * Description: Email template configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:44
 */
@Validated
public interface BCiEmailTemplateConfigurationFacade {

	/**
	 * Gets email template configuration browse view
	 *
	 * @param aDataFilter data filter
	 * @return email template configuration browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiEmailTemplateConfigurationBrowseViewOTO getEmailTemplateConfigurationBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies email template configuration grid configuration
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return email template configuration grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyEmailTemplateConfigurationGridConfiguration(
			@NotNull BCnEmailTemplateConfigurationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets email template configuration browse export async process
	 *
	 * @param aFilter filter
	 * @return email template configuration browse export async process
	 */
	@NotNull
	String getEmailTemplateConfigurationBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets email template configuration detail
	 *
	 * @param aEmailTemplateConfigurationId the identifier of the email template configuration
	 * @return email template configuration detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiEmailTemplateConfigurationDetailOTO getEmailTemplateConfigurationDetail(@NotNull BCcDataId aEmailTemplateConfigurationId);

	/**
	 * Gets email template configuration detail
	 *
	 * @return email template configuration
	 */
	@NotNull
	@ValidTO
	BCiEmailTemplateConfigurationDetailOTO getEmailTemplateConfigurationDetailForNew();

	/**
	 * Creates new email template configuration
	 *
	 * @param aNewFinancialApprovalEmailConfigurationITO the input data
	 * @return identifier of the new email template configuration
	 */
	@NotNull
	BCcDataId createEmailTemplateConfiguration(@NotNull @Valid @ValidTO BCiNewEmailTemplateConfigurationITO aNewFinancialApprovalEmailConfigurationITO);

	/**
	 * Modifies email template configuration
	 *
	 * @param aChangedFinancialApprovalEmailConfigurationITO the input data
	 */
	void modifyEmailTemplateConfiguration(@NotNull @Valid @ValidTO BCiChangedEmailTemplateConfigurationITO aChangedFinancialApprovalEmailConfigurationITO);

	/**
	 * Deletes email template configuration
	 *
	 * @param aEmailTemplateConfigurationId the identifier of the email template configuration
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteEmailTemplateConfiguration(@NotNull BCcDataId aEmailTemplateConfigurationId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the available market list
	 *
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId market id
	 * @return available email template types
	 */
	@NotNull
	@Valid
	List<BCnEmailTemplateContext> getAvailableEmailTemplateContextList(
			BCcDataId aMarketId);

	/**
	 * @param aMarketId market id
	 * @param aEmailTemplateContext email template context
	 * @return available email template types
	 */
	@NotNull
	@Valid
	List<BCnEmailTemplateType> getAvailableEmailTemplateTypeList(BCcDataId aMarketId, @NotNull BCnEmailTemplateContext aEmailTemplateContext);

	/**
	 * Gets the available language list
	 *
	 * @return available language list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available language name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterLanguageNameList();
}

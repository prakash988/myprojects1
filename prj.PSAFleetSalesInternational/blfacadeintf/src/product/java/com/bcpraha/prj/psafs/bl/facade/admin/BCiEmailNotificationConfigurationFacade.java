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
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailNotificationConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiNewEmailNotificationConfigurationITO;

/**
 * <p>
 * Title: {@link BCiEmailNotificationConfigurationFacade}
 * </p>
 * <p>
 * Description: Email notification configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.06.2023 15:18
 */
@Validated
public interface BCiEmailNotificationConfigurationFacade {

	/**
	 * Gets email notification configuration browse view
	 *
	 * @param aDataFilter data filter
	 * @return email notification configuration browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiEmailNotificationConfigurationBrowseViewOTO getEmailNotificationConfigurationBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies email notification configuration grid configuration
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return email notification configuration grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyEmailNotificationConfigurationGridConfiguration(
			@NotNull BCnEmailNotificationConfigurationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets email notification configuration browse export async process
	 *
	 * @param aFilter filter
	 * @return email notification configuration browse export async process
	 */
	@NotNull
	String getEmailNotificationConfigurationBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets email notification configuration detail
	 *
	 * @param aEmailNotificationConfigurationId the identifier of the email notification configuration
	 * @return email notification configuration detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiEmailNotificationConfigurationDetailOTO getEmailNotificationConfigurationDetail(@NotNull BCcDataId aEmailNotificationConfigurationId);

	/**
	 * Gets email notification configuration detail
	 *
	 * @return email notification configuration
	 */
	@NotNull
	@ValidTO
	BCiEmailNotificationConfigurationDetailOTO getEmailNotificationConfigurationDetailForNew();

	/**
	 * Creates new email notification configuration
	 *
	 * @param aNewFinancialApprovalEmailConfigurationITO the input data
	 * @return identifier of the new email notification configuration
	 */
	@NotNull
	BCcDataId createEmailNotificationConfiguration(@NotNull @Valid @ValidTO BCiNewEmailNotificationConfigurationITO aNewFinancialApprovalEmailConfigurationITO);

	/**
	 * Modifies email notification configuration
	 *
	 * @param aChangedFinancialApprovalEmailConfigurationITO the input data
	 */
	void modifyEmailNotificationConfiguration(@NotNull @Valid @ValidTO BCiChangedEmailNotificationConfigurationITO aChangedFinancialApprovalEmailConfigurationITO);

	/**
	 * Deletes email notification configuration
	 *
	 * @param aEmailNotificationConfigurationId the identifier of the email notification configuration
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteEmailNotificationConfiguration(@NotNull BCcDataId aEmailNotificationConfigurationId, @NotNull Long aChangeTimestamp);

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
	 * @param aSearchPattern search pattern
	 * @return available users for given market
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiEmailNotificationUserOTO> getAvailableUserList(@NotNull BCcDataId aMarketId, String aSearchPattern);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

}

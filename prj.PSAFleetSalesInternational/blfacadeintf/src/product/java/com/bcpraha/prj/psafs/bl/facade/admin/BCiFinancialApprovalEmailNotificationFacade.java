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
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalEmailNotificationGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationFacade}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 17:53
 */
@Validated
public interface BCiFinancialApprovalEmailNotificationFacade {

	/**
	 * Gets browse view for the financial approval email notification
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the financial approval email notification
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalEmailNotificationBrowseViewOTO getFinancialApprovalEmailNotificationBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval email notification grid configuration according to given view type.
	 *
	 * @param aViewType financial approval email notification view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalEmailNotificationGridConfiguration(
			@NotNull BCnFinancialApprovalEmailNotificationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalEmailNotificationBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval email notification detail
	 *
	 * @param aFinancialApprovalEmailNotificationId the identifier of the financial approval email notification
	 * @return financial approval email notification detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalEmailNotificationDetailOTO getFinancialApprovalEmailNotificationDetail(@NotNull BCcDataId aFinancialApprovalEmailNotificationId);

	/**
	 * Gets financial approval email notification detail
	 *
	 * @return financial approval email notification
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalEmailNotificationDetailOTO getFinancialApprovalEmailNotificationDetailForNew();

	/**
	 * Creates new financial approval email notification
	 *
	 * @param aNewFinancialApprovalEmailNotificationITO the input data
	 * @return identifier of the new financial approval email notification
	 */
	@NotNull
	BCcDataId createFinancialApprovalEmailNotification(@NotNull @Valid @ValidTO BCiNewFinancialApprovalEmailNotificationITO aNewFinancialApprovalEmailNotificationITO);

	/**
	 * Modifies financial approval email notification
	 *
	 * @param aChangedFinancialApprovalEmailNotificationITO the input data
	 */
	void modifyFinancialApprovalEmailNotification(@NotNull @Valid @ValidTO BCiChangedFinancialApprovalEmailNotificationITO aChangedFinancialApprovalEmailNotificationITO);

	/**
	 * Deletes financial approval email notification
	 *
	 * @param aFinancialApprovalEmailNotificationId the identifier of the financial approval email notification
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApprovalEmailNotification(@NotNull BCcDataId aFinancialApprovalEmailNotificationId, @NotNull Long aChangeTimestamp);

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
	 * Gets the available mandant list
	 *
	 * @param aMarketId Identifier of the market
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId);

	/**
	 * @return the available customer approval authorization group list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalAuthorizationGroupList();

	/**
	 * @return the available customer approval customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList();

	/**
	 * @return available financial approval car segment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCarSegmentList();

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
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMandantList();

	/**
	 * @return the available customer approval authorization group list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalAuthorizationGroupList();

	/**
	 * @return available financial approval customer category name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCustomerCategoryNameList();

	/**
	 * @return available financial approval car segment list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCarSegmentList();

}

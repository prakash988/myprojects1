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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeTypeGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermFacade}
 * </p>
 * <p>
 * Description: Payment term facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 10:39
 */
@Validated
public interface BCiPaymentTermFacade {

	/**
	 * Gets browse view for the payment term lead times
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the payment term lead times
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPaymentTermLeadTimeBrowseViewOTO getPaymentTermLeadTimeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPaymentTermLeadTimeConfiguration(
			@NotNull BCnPaymentTermLeadTimeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPaymentTermLeadTimeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the payment term lead time
	 *
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return payment term lead time detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPaymentTermLeadTimeDetailOTO getPaymentTermLeadTimeDetail(@NotNull BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Gets payment term lead time detail for new
	 *
	 * @return payment term lead time detail
	 */
	@NotNull
	@ValidTO
	BCiPaymentTermLeadTimeDetailOTO getPaymentTermLeadTimeDetailForNew();

	/**
	 * Creates new payment term lead time
	 *
	 * @param aNewPaymentTermLeadTimeITO Source data
	 * @return Identifier of new created payment term lead time
	 */
	@NotNull
	BCcDataId createPaymentTermLeadTime(@NotNull @Valid @ValidTO BCiNewPaymentTermLeadTimeITO aNewPaymentTermLeadTimeITO);

	/**
	 * Modifies payment term lead time data
	 *
	 * @param aChangedPaymentTermLeadTimeITO Changed payment term lead time data
	 */
	void modifyPaymentTermLeadTime(@NotNull @Valid @ValidTO BCiChangedPaymentTermLeadTimeITO aChangedPaymentTermLeadTimeITO);

	/**
	 * Deletes payment term lead time
	 *
	 * @param aPaymentTermLeadTimeId identifier of the payment term lead time
	 * @param aChangeTimestamp change time stamp
	 */
	void deletePaymentTermLeadTime(@NotNull BCcDataId aPaymentTermLeadTimeId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets browse view for the payment term lead time types
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the payment term lead time types
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPaymentTermLeadTimeTypeBrowseViewOTO getPaymentTermLeadTimeTypeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPaymentTermLeadTimeTypeConfiguration(
			@NotNull BCnPaymentTermLeadTimeTypeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPaymentTermLeadTimeTypeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the payment term lead time type
	 *
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return payment term lead time type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPaymentTermLeadTimeTypeDetailOTO getPaymentTermLeadTimeTypeDetail(@NotNull BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Gets payment term lead time type detail for new
	 *
	 * @return payment term lead time type detail
	 */
	@NotNull
	@ValidTO
	BCiPaymentTermLeadTimeTypeDetailOTO getPaymentTermLeadTimeTypeDetailForNew();

	/**
	 * Creates new payment term lead time type
	 *
	 * @param aNewPaymentTermLeadTimeTypeITO Source data
	 * @return Identifier of new created payment term lead time type
	 */
	@NotNull
	BCcDataId createPaymentTermLeadTimeType(@NotNull @Valid @ValidTO BCiNewPaymentTermLeadTimeTypeITO aNewPaymentTermLeadTimeTypeITO);

	/**
	 * Modifies payment term lead time type data
	 *
	 * @param aChangedPaymentTermLeadTimeTypeITO Changed payment term lead time type data
	 */
	void modifyPaymentTermLeadTimeType(@NotNull @Valid @ValidTO BCiChangedPaymentTermLeadTimeTypeITO aChangedPaymentTermLeadTimeTypeITO);

	/**
	 * Deletes payment term lead time type
	 *
	 * @param aPaymentTermLeadTimeTypeId identifier of the payment term lead time type
	 * @param aChangeTimestamp change time stamp
	 */
	void deletePaymentTermLeadTimeType(@NotNull BCcDataId aPaymentTermLeadTimeTypeId, @NotNull Long aChangeTimestamp);

	/* Payment term approval type */

	/**
	 * @return payment term approval for current market
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPaymentTermApprovalTypeDetailOTO getPaymentTermApprovalTypeDetail();

	/**
	 * @param aPaymentTermApprovalTypeITO payment term approval type ITO
	 */
	void modifyPaymentTermApprovalType(@NotNull @Valid @ValidTO BCiPaymentTermApprovalTypeITO aPaymentTermApprovalTypeITO);

	/**
	 * @param aExcludedPaymentTermApprovalAuthorizationGroupIdList excluded groups
	 * @return available authorization groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermApprovalAuthorizationGroupList(@NotNull List<BCcDataId> aExcludedPaymentTermApprovalAuthorizationGroupIdList);

	/* Support methods */

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterMarketList();
}

package com.bcpraha.prj.sdbp.bl.facade.admin;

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
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCustomerCategoryStructureGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiNewCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiNewCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryFacade}
 * </p>
 * <p>
 * Description: Customer category facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7 /24/2023 12:32 PM
 */
@Validated
public interface BCiCustomerCategoryFacade {

	/**
	 * Gets browse view for customer category structures
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for customer category structures
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureBrowseViewOTO getCustomerCategoryStructureBrowseView(
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer category structure grid configuration according to given view type.
	 *
	 * @param aViewType customer category structure view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerCategoryStructureGridConfiguration(
			@NotNull BCnCustomerCategoryStructureGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets customer category structure browse export async process.
	 *
	 * @param aFilter data filter
	 * @return process identifier
	 */
	@NotNull
	String getCustomerCategoryStructureBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer category structure browse export.
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document
	 */
	@NotNull
	BCcDataId getCustomerCategoryStructureBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets customer category structure detail
	 *
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureDetailOTO getCustomerCategoryStructureDetail(@NotNull BCcDataId aCustomerCategoryStructureId);

	/**
	 * Gets customer category structure detail
	 *
	 * @param aSourceCustomerCategoryStructureId source customer category structure identifier
	 * @return customer category structure detail
	 */
	@NotNull
	@ValidTO
	BCiCustomerCategoryStructureDetailOTO getCustomerCategoryStructureDetailForNew(BCcDataId aSourceCustomerCategoryStructureId);

	/**
	 * Creates new customer category structure
	 *
	 * @param aNewCustomerCategoryStructureITO the input data
	 * @return identifier of new customer category structure
	 */
	@NotNull
	BCcDataId createCustomerCategoryStructure(@NotNull @Valid @ValidTO BCiNewCustomerCategoryStructureITO aNewCustomerCategoryStructureITO);

	/**
	 * Modifies customer category structure
	 *
	 * @param aChangedCustomerCategoryStructureITO the input data
	 */
	void modifyCustomerCategoryStructure(@NotNull @Valid @ValidTO BCiChangedCustomerCategoryStructureITO aChangedCustomerCategoryStructureITO);

	/**
	 * Deletes customer category structure
	 *
	 * @param aCustomerCategoryStructureId the identifier of the customer category structure
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteCustomerCategoryStructure(@NotNull BCcDataId aCustomerCategoryStructureId, @NotNull Long aChangeTimestamp);

	/* Customer category structure members (categories/channels) */

	/**
	 * Starts customer category structure transaction
	 *
	 * @param aCustomerCategoryStructureId the identifier of the customer category structure
	 * @return transaction result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStartTransactionResultOTO startCustomerCategoryStructureTransaction(@NotNull BCcDataId aCustomerCategoryStructureId);

	/**
	 * Reverts customer category structure transaction
	 *
	 * @param aCustomerCategoryStructureId the identifier of the customer category structure
	 * @param aTransactionId transaction id
	 */
	void rollbackCustomerCategoryStructureTransaction(
			BCcDataId aCustomerCategoryStructureId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets customer category structure category member detail.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aCustomerCategoryId the customer category id
	 * @param aTransactionId the transaction id
	 * @return the customer category structure category member detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureMemberDetailOTO getCustomerCategoryStructureMemberDetail(
			BCcDataId aCustomerCategoryStructureId,
			@NotNull BCcDataId aCustomerCategoryId,
			BCcDataId aTransactionId);

	/**
	 * Gets customer category structure category member detail for new.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aParentCustomerCategoryId the parent customer category id
	 * @param aIsCustomerCategoryChannel the is customer category channel
	 * @param aTransactionId the transaction id
	 * @return the customer category structure category member detail for new
	 */
	@NotNull
	@ValidTO
	BCiCustomerCategoryStructureMemberDetailOTO getCustomerCategoryStructureMemberDetailForNew(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			boolean aIsCustomerCategoryChannel,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Create customer category structure member b ci customer category structure member modification result.
	 *
	 * @param aNewCustomerCategoryStructureMemberITO the new customer category structure member
	 * @return the customer category structure member modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureMemberModificationResultOTO createCustomerCategoryStructureMember(@NotNull @Valid @ValidTO BCiNewCustomerCategoryStructureMemberITO aNewCustomerCategoryStructureMemberITO);

	/**
	 * Modify customer category structure member b ci customer category structure member modification result.
	 *
	 * @param aChangedCustomerCategoryStructureMemberITO the changed customer category structure member
	 * @return the customer category structure member modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureMemberModificationResultOTO modifyCustomerCategoryStructureMember(@NotNull @Valid @ValidTO BCiChangedCustomerCategoryStructureMemberITO aChangedCustomerCategoryStructureMemberITO);

	/**
	 * Delete customer category structure member.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aCustomerCategoryId the customer category id
	 * @param aTransactionId the transaction id
	 */
	void deleteCustomerCategoryStructureMember(
			BCcDataId aCustomerCategoryStructureId,
			@NotNull BCcDataId aCustomerCategoryId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Order customer category structure members.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aParentCustomerCategoryId the parent customer category id
	 * @param aCustomerCategoryIdList the customer category id list
	 * @param aTransactionId the transaction id
	 * @return the customer category structure member modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCategoryStructureMemberModificationResultOTO orderCustomerCategoryStructureMembers(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aParentCustomerCategoryId,
			List<BCcDataId> aCustomerCategoryIdList,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Get identifier to the generated document
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @return generated document ID
	 */
	BCcDataId getCustomerCategoryStructureExport(@NotNull BCcDataId aCustomerCategoryStructureId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @return process ID
	 */
	String getCustomerCategoryStructureExportAsyncProcess(@NotNull BCcDataId aCustomerCategoryStructureId);

	/**
	 * Gets customer category structure planning level list
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aDataSourceType the data source type
	 * @return planning levels
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerCategoryStructurePlanningLevelTreeItemOTO> getCustomerCategoryStructurePlanningLevelList(
			@NotNull BCcDataId aCustomerCategoryStructureId,
			@NotNull BCnDataSourceType aDataSourceType);

	/**
	 * Modifies customer category structure planning levels
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aDataSourceType data source type
	 * @param aCustomerCategoryIdList customer category id list
	 */
	void modifyCustomerCategoryStructurePlanningLevels(
			@NotNull BCcDataId aCustomerCategoryStructureId,
			@NotNull BCnDataSourceType aDataSourceType,
			List<BCcDataId> aCustomerCategoryIdList);


	/* Support method */

	/**
	 * Gets available parent customer category list.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aCustomerCategoryId the customer category id
	 * @param aTransactionId the transaction id
	 * @return the available parent customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableParentCustomerCategoryList(
			BCcDataId aCustomerCategoryStructureId,
			@NotNull BCcDataId aCustomerCategoryId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets available customer category structure state list.
	 *
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aTransactionId the transaction id
	 * @return the available customer category structure state list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnCustomerCategoryStructureState> getAvailableCustomerCategoryStructureStateList(
			BCcDataId aCustomerCategoryStructureId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets available customer cluster list.
	 *
	 * @return the available customer cluster list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerClusterList();

	/**
	 * Gets available customer category kpi list.
	 *
	 * @return the available customer category kpi list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryKpiList();

	/**
	 * Gets available data sources
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @return data sources
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnDataSourceType> getAvailableDataSourceList(@NotNull BCcDataId aCustomerCategoryStructureId);

}



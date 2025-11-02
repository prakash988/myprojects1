package com.bcpraha.prj.psafs.bl.facade.bonus;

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
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentExportSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiBonusFacade}
 * </p>
 * <p>
 * Description: Bonus facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 8:55 AM
 */
@Validated
public interface BCiBonusFacade {

	/**
	 * Gets browse view for the bonus
	 *
	 * @param aCustomerId customer id
	 * @param aDataFilter Data filter
	 * @return browse view for the bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusBrowseViewOTO getBonusBrowseView(BCcDataId aCustomerId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify bonus grid configuration according to given view type.
	 *
	 * @param aViewType bonus view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBonusGridConfiguration(
			@NotNull BCnBonusGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId the customer id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBonusBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets bonus detail.
	 *
	 * @param aBonusId the bonus id
	 * @return the bonus detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusDetailOTO getBonusDetail(@NotNull BCcDataId aBonusId);

	/**
	 * Gets bonus detail for new.
	 *
	 * @param aCustomerId the customer id
	 * @return the bonus detail for new
	 */
	@NotNull
	@ValidTO
	BCiBonusDetailOTO getBonusDetailForNew(@NotNull BCcDataId aCustomerId);

	/**
	 * Create bonus.
	 *
	 * @param aNewBonusITO the new bonus ito
	 * @return identifier of the new bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusCreationResultOTO createBonus(@NotNull @Valid @ValidTO BCiNewBonusITO aNewBonusITO);

	/**
	 * Deletes bonus.
	 *
	 * @param aBonusId identifier of the bonus
	 * @param aChangeTimestamp change time stamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO deleteBonus(@NotNull BCcDataId aBonusId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets base data of the bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @return bonus base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusBaseDataOTO getBonusBaseData(@NotNull BCcDataId aBonusId);

	/**
	 * Gets bonus base data for new
	 *
	 * @param aCustomerId the customer id
	 * @return bonus base data
	 */
	@NotNull
	@ValidTO
	BCiBonusBaseDataOTO getBonusBaseDataForNew(@NotNull BCcDataId aCustomerId);

	/**
	 * Modifies bonus base data
	 *
	 * @param aChangedBonusBaseDataITO Changed bonus data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO modifyBonusBaseData(@NotNull @Valid @ValidTO BCiChangedBonusBaseDataITO aChangedBonusBaseDataITO);

	/**
	 * Validates bonus attributes
	 *
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 * @param aBonusId the bonus id
	 * @param aBonusOwnerAreaId The identifier of the bonus owner area
	 * @param aBonusType the bonus type
	 * @param aBonusState the bonus state
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusValidationResultOTO validateBonusAttributes(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aBonusId,
			BCcDataId aBonusOwnerAreaId,
			@NotNull BCnBonusType aBonusType,
			BCnBonusState aBonusState);

	/**
	 * Gets customer recipient data of the bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @return bonus customer recipient data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusCustomerRecipientDataOTO getBonusCustomerRecipientData(@NotNull BCcDataId aBonusId);

	/**
	 * Modifies bonus customer recipient data
	 *
	 * @param aChangedBonusCustomerRecipientDataITO Changed bonus customer recipient data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO modifyBonusCustomerRecipientData(@NotNull @Valid @ValidTO BCiChangedBonusCustomerRecipientDataITO aChangedBonusCustomerRecipientDataITO);

	/**
	 * @param aBonusId the bonus id
	 * @param aCustomerId the customer id
	 * @return bonus protocol for new protocol
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusCustomerItemOTO getBonusCustomerItemForNewCustomer(@NotNull BCcDataId aBonusId, @NotNull BCcDataId aCustomerId);

	/**
	 * @param aBonusId the bonus id
	 * @param aProtocolId the protocol id
	 * @return bonus protocol for new protocol
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusProtocolItemOTO getBonusProtocolItemForNewProtocol(@NotNull BCcDataId aBonusId, @NotNull BCcDataId aProtocolId);

	/**
	 * Gets configuration data of the bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @return bonus configuration data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusConfigurationDataOTO getBonusConfigurationData(@NotNull BCcDataId aBonusId);

	/**
	 * Modifies bonus configuration data
	 *
	 * @param aChangedBonusConfigurationDataITO Changed bonus configuration data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO modifyBonusConfigurationData(@NotNull @Valid @ValidTO BCiChangedBonusConfigurationDataITO aChangedBonusConfigurationDataITO);

	/**
	 * @param aBonusId the bonus id
	 * @param aBonusCalculationType calculation type
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusConfigurationValidationResultOTO validateBonusConfigurationAttributes(
			@NotNull BCcDataId aBonusId,
			@NotNull BCnBonusCalculationType aBonusCalculationType);

	/**
	 * @param aBonusId the bonus id
	 * @param aMaxBonusLevel max bonus level
	 * @return bonus protocol for new protocol
	 */
	@NotNull
	@ValidTO
	BCiBonusLevelOTO getBonusLevelForNew(@NotNull BCcDataId aBonusId, @NotNull Integer aMaxBonusLevel);

	/**
	 * @param aBonusId the bonus id
	 * @param aCarModelId the new car model id
	 * @param aBonusLevelList bonus level list
	 * @param aCarModelIdList other car model ids
	 * @return the bonus level list
	 */
	@NotNull
	@ValidTO
	BCiBonusCarModelAdditionResultOTO getBonusCarModelItemForNewCarModel(
			@NotNull BCcDataId aBonusId,
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO List<BCiBonusLevelITO> aBonusLevelList,
			@NotNull List<BCcDataId> aCarModelIdList);

	/**
	 * Finds car models
	 *
	 * @param aBonusId the bonus id
	 * @param aSearchPattern the search pattern
	 * @param aExcludedCarModelIdList excluded car model id list
	 * @return car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableBonusCarModelOTO> getAvailableBonusCarModelList(
			@NotNull BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList);

	/**
	 * Gets exclusions data of the bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @return bonus exclusions data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusExclusionsDataOTO getBonusExclusionsData(@NotNull BCcDataId aBonusId);

	/**
	 * Modifies bonus exclusions data
	 *
	 * @param aChangedBonusExclusionsDataITO Changed bonus exclusions data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO modifyBonusExclusionsData(@NotNull @Valid @ValidTO BCiChangedBonusExclusionsDataITO aChangedBonusExclusionsDataITO);

	/**
	 * @param aBonusId the bonus id
	 * @param aCustomerId the customer id
	 * @param aDescription the description
	 * @return new item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerExclusionItemOTO getCustomerExclusionItemForNewExclusion(
			@NotNull BCcDataId aBonusId,
			@NotNull BCcDataId aCustomerId,
			String aDescription);

	/**
	 * @param aBonusId the bonus id
	 * @param aCustomerId the customer id
	 * @param aDescription the description
	 * @return new item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryExclusionItemOTO getCustomerSubsidiaryExclusionItemForNewExclusion(
			@NotNull BCcDataId aBonusId,
			@NotNull BCcDataId aCustomerId,
			String aDescription);

	/**
	 * @param aBonusId the bonus id
	 * @param aLeaserId the customer id
	 * @param aDescription the description
	 * @return new item
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiLeaserExclusionItemOTO getLeaserExclusionItemForNewExclusion(
			@NotNull BCcDataId aBonusId,
			@NotNull BCcDataId aLeaserId,
			String aDescription);

	/**
	 * @param aBonusId the bonus id
	 * @param aCarModelId the car model id
	 * @param aDescription the description
	 * @return new item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelExclusionItemOTO getCarModelExclusionItemForNewExclusion(
			@NotNull BCcDataId aBonusId,
			@NotNull BCcDataId aCarModelId,
			String aDescription);

	/**
	 * Gets payment of the bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @return bonus payment
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusPaymentDataOTO getBonusPaymentData(@NotNull BCcDataId aBonusId);

	/**
	 * Modifies bonus payment
	 *
	 * @param aChangedBonusPaymentITO Changed bonus payment
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusModificationResultOTO modifyBonusPaymentData(@NotNull @Valid @ValidTO BCiChangedBonusPaymentDataITO aChangedBonusPaymentITO);

	/* Bonus payment */

	/**
	 * Gets browse payment view for the bonus
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter Data filter
	 * @return browse payment view for the bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusPaymentBrowseViewOTO getBonusPaymentBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify bonus payment grid configuration according to given view type.
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aViewType bonus view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBonusPaymentGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull BCnBonusPaymentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBonusPaymentBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Marks bonus payment as paid
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter the data filter
	 * @return process ID
	 */
	@NotNull
	String getMarkBonusPaymentAsPaidAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Marks bonus payment as unpaid
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter the data filter
	 * @return process ID
	 */
	@NotNull
	String getMarkBonusPaymentAsUnpaidAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Prepares the data for the bonus payment export selection browse
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter the data filter
	 * @return process ID
	 */
	@NotNull
	String getPrepareBonusPaymentExportSelectionAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/* Bonus payment export selection */

	/**
	 * Gets browse payment export selection view
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction id
	 * @param aDataFilter Data filter
	 * @return browse payment export selection view for the bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBonusPaymentExportSelectionBrowseViewOTO getBonusPaymentExportSelectionBrowseView(
			BCcDataId aCustomerId, BCcDataId aProtocolId, BCcDataId aBonusId, @NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify bonus payment export selection grid configuration according to given view type.
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aViewType bonus view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBonusPaymentExportSelectionGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull BCnBonusPaymentExportSelectionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBonusPaymentExportSelectionBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBonusPaymentExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aFilter);


	/* Supportive methods */

	/**
	 * @param aMarketId Identifier of the market
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

	/**
	 * @param aMarketId Identifier of the customer
	 * @param aMandantId Identifier of the mandant
	 * @param aBonusPerimeter bonus perimeter
	 * @param aBonusId Identifier of the bonus
	 * @param aSearchPattern Search pattern
	 * @return available bonus owner area list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAreaAssigmentOTO> getAvailableBonusOwnerAreaList(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			@NotNull BCnBonusPerimeter aBonusPerimeter,
			BCcDataId aBonusId,
			String aSearchPattern);

	/**
	 * Gets list of available bonus states
	 *
	 * @param aBonusId The identifier of the bonus
	 * @param aBonusOwnerAreaId The identifier of the bonus owner area
	 * @param aBonusType bonus type
	 * @return available bonus states
	 */
	@NotNull
	List<BCnBonusState> getAvailableBonusStateList(
			BCcDataId aBonusId,
			BCcDataId aBonusOwnerAreaId,
			@NotNull BCnBonusType aBonusType);

	/**
	 * Gets list of
	 *
	 * @param aBonusId The identifier of the bonus
	 * @return calculation types
	 */
	@NotNull
	List<BCnBonusCalculationType> getAvailableCalculationTypeList(@NotNull BCcDataId aBonusId);

	/**
	 * Finds customers to search pattern.
	 *
	 * @param aBonusId the identifier of the bonus
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomers(
			BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * Finds customers to search pattern.
	 *
	 * @param aBonusId the identifier of the bonus
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found subsidiaries
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomerForExclusion(
			@NotNull BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * Finds customers to search pattern.
	 *
	 * @param aBonusId the identifier of the bonus
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found subsidiaries
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomerSubsidiaries(
			@NotNull BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * Finds leasers
	 *
	 * @param aBonusId the identifier of the bonus
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findLeasers(
			@NotNull BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * Finds car models
	 *
	 * @param aBonusId the bonus id
	 * @param aSearchPattern the search pattern
	 * @param aExcludedCarModelIdList excluded car model id list
	 * @return car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCarModels(
			@NotNull BCcDataId aBonusId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCarModelIdList);

	/**
	 * Finds protocols
	 *
	 * @param aBonusId the bonus id
	 * @param aCustomerIdList the customer ids
	 * @param aExcludedProtocolIdList excluded protocol id list
	 * @return protocols
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolKeyValueOTO> findProtocols(
			@NotNull BCcDataId aBonusId,
			@NotNull List<BCcDataId> aCustomerIdList,
			List<BCcDataId> aExcludedProtocolIdList);

	/**
	 * Updates bonuses.
	 */
	void updateBonuses();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForBonusPayment();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForBonusPayment();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameListForBonusPaymentExportSelection();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForBonusPaymentExportSelection();

}



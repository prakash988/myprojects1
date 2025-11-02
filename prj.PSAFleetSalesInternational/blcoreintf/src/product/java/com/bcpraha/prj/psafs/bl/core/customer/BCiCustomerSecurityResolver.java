package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCustomerSecurityResolver}
 * </p>
 * <p>
 * Description: Customer security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:35:07
 */
public interface BCiCustomerSecurityResolver extends BCiCommonSecurityResolver<BCnCustomerSecurityAction> {

	/**
	 * Resolves permission level for customer overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer overview viewing
	 */
	BCnPermissionLevel resolveCustomerOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customers viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customers viewing
	 */
	BCnPermissionLevel resolveCustomerListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer exporting
	 */
	BCnPermissionLevel resolveCustomerListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer viewing
	 */
	BCnPermissionLevel resolveCustomerViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer creation
	 */
	BCnPermissionLevel resolveCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer creation
	 */
	BCnPermissionLevel resolveSimplifiedCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer modification
	 */
	BCnPermissionLevel resolveCustomerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer deletion
	 */
	BCnPermissionLevel resolveCustomerDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for external system customer data export scheduling
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId customer ID
	 * @return permission level for external system customer data export scheduling
	 */
	BCnPermissionLevel resolveExternalSystemCustomerDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer overview whether the context can be switched to another
	 * user
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer overview
	 */
	BCnPermissionLevel resolveCustomerOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer address data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer address data viewing
	 */
	BCnPermissionLevel resolveCustomerAddressDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer address data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer address data modification
	 */
	BCnPermissionLevel resolveCustomerAddressDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer care data viewing
	 */
	BCnPermissionLevel resolveCustomerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer care data modification
	 */
	BCnPermissionLevel resolveCustomerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data public company field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data public company field permission level
	 */
	BCnPermissionLevel resolveCustomerCarePublicCompanyFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer branch field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer branch field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerBranchFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer activity code field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer activity code field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerActivityCodeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer business classification field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer business classification field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerBusinessClassificationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer category field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer category field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerCategoryFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer branch experience field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer branch experience field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerBranchExperienceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer branch experience comment field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer branch experience comment field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerBranchExperienceCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer traffic light field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer traffic light field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerTrafficLightFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data customer traffic light comment field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data customer traffic light comment field permission level
	 */
	BCnPermissionLevel resolveCustomerCareCustomerTrafficLightCommentFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer care data external ifdb customer identification field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer care data external ifdb customer identification field permission level
	 */
	BCnPermissionLevel resolveCustomerCareExternalIfdbCustomerIdentificationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer profile data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer profile data viewing
	 */
	BCnPermissionLevel resolveCustomerProfileDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer profile data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer profile data modification
	 */
	BCnPermissionLevel resolveCustomerProfileDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves employee count field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return employee count field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileEmployeeCountFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves is psa supplier field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return is psa supplier field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileIsPsaSupplierFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves national turnover field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return national turnover field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileNationalTurnoverFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves supplier turnover field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return supplier turnover field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileSupplierTurnoverFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves first contact date field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return first contact date field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileFirstContactDateFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves currency field permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return currency field permission level
	 */
	BCnPermissionLevel resolveCustomerProfileCurrencyFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer scoring info viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer scoring info viewing permission level
	 */
	BCnPermissionLevel resolveCustomerScoringInfoViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer interest data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer interest data viewing
	 */
	BCnPermissionLevel resolveCustomerInterestDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer interest data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer interest data modification
	 */
	BCnPermissionLevel resolveCustomerInterestDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/* Customer subsidiary */

	/**
	 * Resolves permission level for customer subsidiary data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data viewing
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data modification
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for external slave customer document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for external slave customer document downloading
	 */
	BCnPermissionLevel resolveExternalSlaveCustomerDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary list viewing
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary list exporting
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerRelationId Identifier of the customer relation
	 * @return permission level for customer subsidiary viewing
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRelationId);

	/**
	 * Resolves permission level for customer subsidiary creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary creation
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerRelationId Identifier of the customer relation
	 * @return permission level for customer subsidiary modification
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRelationId);

	/**
	 * Resolves permission level for customer subsidiary deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerRelationId Identifier of the customer relation
	 * @return permission level for customer subsidiary deletion
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRelationId);

	/**
	 * Resolves permission level for customer subsidiary data import template generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data import template generation
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary data importing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data importing
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataImportingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for import of customer subsidiary data
	 *
	 * @param aSessionUser session user
	 * @return permission level for import of customer subsidiary data
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryGlobalDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customers updating
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customers updating
	 */
	BCnPermissionLevel resolveCustomersUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer profiles copying for new year
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customer profiles copying for new year
	 */
	BCnPermissionLevel resolveCustomerProfilesCopyForNewYearPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer report viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @return permission level for customer report viewing
	 */
	BCnPermissionLevel resolveCustomerReportViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @return permission level for customer report generation
	 */
	BCnPermissionLevel resolveCustomerReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer leaser protocol car model version report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the identifier of the customer
	 * @return permission level for customer leaser protocol car model version report generation
	 */
	BCnPermissionLevel resolveCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer report document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerReportDocumentId the identifier of the customer report document
	 * @return permission level for customer report document downloading
	 */
	BCnPermissionLevel resolveCustomerReportDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerReportDocumentId);

	/**
	 * Resolves permission level for main customer person viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing main customer person
	 */
	BCnPermissionLevel resolveCustomerMainCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer phone viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing customer phone
	 */
	BCnPermissionLevel resolveCustomerPhoneViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer protocol statistics viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing customer protocol statistics
	 */
	BCnPermissionLevel resolveCustomerProtocolStatisticsViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer national ident modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer national ident modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerNationalIdentFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer VAT ident modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer VAT ident modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerVatIdentFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer legal name modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer legal name modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerLegalNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer commercial name modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer commercial name modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerCommercialNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves duns number modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return duns number modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressDunsNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer type" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer type modification
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer market care type" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer market care type modification
	 */
	BCnPermissionLevel resolveCustomerCareTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer business type modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer business type modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCustomerBusinessTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves is leaser modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return is leaser modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressIsLeaserFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves "tco code" modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return "tco code" modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressTcoFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves "ccb code" modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return "ccb code" modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCcbFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer origin" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer origin modification
	 */
	BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves street modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return street modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressStreetFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves street number modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return street number modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressStreetNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves city modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return city modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCityFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves zip modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return zip modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressZipFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves province modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return province modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressProvinceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves country modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return country modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressCountryFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer address 1 modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer address 1 modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddress1FieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer address 2 modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return customer address 2 modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddress2FieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves phone modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return phone modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressPhoneFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves fax modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return fax modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressFaxFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves email modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return email modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressEmailFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves www modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return www modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressWwwFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves "language" modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer id
	 * @return "language" modification permission level
	 */
	BCnPermissionLevel resolveCustomerAddressLanguageFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer DVLA list" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for "customer DVLA list" field modification
	 */
	BCnPermissionLevel resolveCustomerDvlaListFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care kam district fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerCareType customer care type
	 * @return permission level for customer care kam district fields
	 */
	BCnPermissionLevel resolveCustomerCareKamDistrictFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerCareType aCustomerCareType);

	/**
	 * Resolves permission level for customer care sales area fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerCareType customer care type
	 * @return permission level for customer care sales area fields
	 */
	BCnPermissionLevel resolveCustomerCareSalesAreaFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerCareType aCustomerCareType);

	/**
	 * Resolves permission level for customer sales area modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSalesAreaId Identifier of the customer
	 * @return permission level for customer care sales area modification
	 */
	BCnPermissionLevel resolveCustomerSalesAreaModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSalesAreaId);

	/**
	 * Resolves permission level for customer sales area deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSalesAreaId Identifier of the customer
	 * @return permission level for customer care sales area deletion
	 */
	BCnPermissionLevel resolveCustomerSalesAreaDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSalesAreaId);

	/**
	 * @param aSessionUser the session user
	 * @param aWritableAccess writable access
	 * @return customer sales area security condition
	 */
	BCiGeneralMarketMandantSecurityCondition resolveCustomerSalesAreaSecurityCondition(BCiSessionUser aSessionUser, boolean aWritableAccess);

	/**
	 * Resolves permission level for "customer direct care" field viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "customer direct care" viewing
	 */
	BCnPermissionLevel resolveCustomerDirectCareViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for "customer classification name" field viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "customer classification" viewing
	 */
	BCnPermissionLevel resolveCustomerClassificationNameViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer profile fields
	 *
	 * @param aSessionUser session user
	 * @return permission level for customer profile fields
	 */
	BCnPermissionLevel resolveCustomerProfileFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer protocol statistics fields
	 *
	 * @param aSessionUser session user
	 * @return permission level for customer protocol statistics fields
	 */
	BCnPermissionLevel resolveCustomerProtocolStatisticsFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer car count field
	 *
	 * @param aSessionUser session user
	 * @return permission level for customer car count field
	 */
	BCnPermissionLevel resolveCustomerCarCountFieldViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer payment term fields
	 *
	 * @param aSessionUser session user
	 * @return permission level for customer payment term fields
	 */
	BCnPermissionLevel resolveCustomerPaymentTermFieldsViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer market field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer market field
	 */
	BCnPermissionLevel resolveCustomerMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves the security condition for the customer entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer entity
	 */
	BCiCustomerSecurityCondition resolveCustomerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer entity
	 *
	 * @param aSessionUser Session user
	 * @param aIsProtocolManagementSupported Indicates whether the protocol management is supported / required
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer entity
	 */
	BCiCustomerSecurityCondition resolveCustomerSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with customer protocols
	 * @return the security condition for the customer entity fields
	 */
	BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerProtocolRequired);

	/**
	 * Resolves whether all customer mandatory fields have been filled
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with customer protocols
	 * @return <code>true</code> if the fields are filled; otherwise <code>false</code>
	 */
	boolean resolveAllCustomerMandatoryFieldsFilled(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aCustomerProtocolRequired);

	/**
	 * Resolves the status of mandatory fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with customer protocols
	 * @return fields status
	 */
	BCiCustomerMandatoryFieldsStatus resolveCustomerMandatoryFieldsStatus(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aCustomerProtocolRequired);

	/* Customer person */

	/**
	 * Resolves permission level for customer's persons viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customers viewing
	 */
	BCnPermissionLevel resolveCustomerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's persons exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customers export
	 */
	BCnPermissionLevel resolveCustomerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer persons viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer persons viewing
	 */
	BCnPermissionLevel resolveCustomerPersonsViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's person viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer's person
	 * @return permission level for customer viewing
	 */
	BCnPermissionLevel resolveCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer person creation
	 */
	BCnPermissionLevel resolveCustomerPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer persons modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer persons modification
	 */
	BCnPermissionLevel resolveCustomerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer person modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person modification
	 */
	BCnPermissionLevel resolveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person deletion
	 */
	BCnPermissionLevel resolveCustomerPersonDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person "is active" flag modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person "is active" flag modification
	 */
	BCnPermissionLevel resolveIsActiveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person "is main" flag modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person "is main" flag modification
	 */
	BCnPermissionLevel resolveIsMainCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for "secretary" customer person modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for "secretary" customer person modification
	 */
	BCnPermissionLevel resolveSecretaryCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves the security condition for the customer person entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with protocols
	 * @return the security condition for the customer person entity fields
	 */
	BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerProtocolRequired);

	/**
	 * Resolves the security condition for the customer person entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with customer protocols
	 * @return the security condition for the customer person entity fields
	 */
	BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerProtocolRequired);

	/* Customer document */

	/**
	 * Resolves permission level for customer's documents viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer documents viewing
	 */
	BCnPermissionLevel resolveCustomerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's documents exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer documents export
	 */
	BCnPermissionLevel resolveCustomerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's document viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer's document
	 * @return permission level for customer document viewing
	 */
	BCnPermissionLevel resolveCustomerDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer document creation
	 */
	BCnPermissionLevel resolveCustomerDocumentCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer document modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @return permission level for customer document modification
	 */
	BCnPermissionLevel resolveCustomerDocumentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @return permission level for customer document deletion
	 */
	BCnPermissionLevel resolveCustomerDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document internality modification
	 *
	 * @param aSessionUser session user
	 * @param aCustomerDocumentId customer document ID
	 * @return permission level for customer document internality modification
	 */
	BCnPermissionLevel resolveCustomerDocumentInternalityModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document internality column displaying
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveCustomerDocumentInternalityColumnDisplayPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer's document
	 * @return permission level for customer document downloading
	 */
	BCnPermissionLevel resolveCustomerDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves the security condition for the customer document entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer document entity
	 */
	BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer document entity
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer document entity
	 */
	BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess);

	/* Customer RRDI number relation */

	/**
	 * Resolves permission level for customer rrdi number relation list viewing
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerId customer id
	 * @return permission level for customer rrdi number relation list viewing
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberRelationListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer rrdi number relation list export
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerId customer id
	 * @return permission level for customer rrdi number relation list export
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberRelationListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer rrdi number relation viewing
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerRrdiNumberId customer rrdi number id
	 * @return permission level for customer rrdi number relation viewing
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberRelationViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRrdiNumberId);

	/**
	 * Resolves permission level for customer rrdi number relation creation
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerId customer id
	 * @return permission level for customer rrdi number relation creation
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberRelationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer rrdi number relation deactivation
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerRrdiNumberId customer rrdi number id
	 * @return permission level for customer rrdi number relation deactivation
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberRelationDeactivationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId);

	/**
	 * Resolves permission level for customer rrdi number market field
	 *
	 * @param aSessionUser session user
	 * @param aCustomerRrdiNumberId Identifier of the customer rrdi number
	 * @return permission level for customer rrdi number market field
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRrdiNumberId);

	/**
	 * Resolves permission level for customer rrdi number mandant field
	 *
	 * @param aSessionUser session user
	 * @param aCustomerRrdiNumberId Identifier of the customer rrdi number
	 * @return permission level for customer rrdi number mandant field
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRrdiNumberId);

	/**
	 * Resolves permission level for customer rrdi number field
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer rrdi number field
	 */
	BCnPermissionLevel resolveCustomerRrdiNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves the security condition for the customer rrdi number relation entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer rrdi number relation entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveCustomerRrdiNumberRelationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Customer payment terms */

	/**
	 * Resolves permission level for customer's payment terms viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer payment terms viewing
	 */
	BCnPermissionLevel resolveCustomerPaymentTermListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's payment terms exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer payment terms export
	 */
	BCnPermissionLevel resolveCustomerPaymentTermListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's payment term viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermId Identifier of the customer's payment term
	 * @return permission level for customer payment term viewing
	 */
	BCnPermissionLevel resolveCustomerPaymentTermViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermId);

	/**
	 * Resolves permission level for customer payment term creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer payment term creation
	 */
	BCnPermissionLevel resolveCustomerPaymentTermCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer payment term modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermId Identifier of the customer payment term
	 * @return permission level for customer payment term modification
	 */
	BCnPermissionLevel resolveCustomerPaymentTermModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermId);

	/**
	 * Resolves permission level for customer payment term releasing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermId Identifier of the customer payment term
	 * @return permission level for customer payment term releasing
	 */
	BCnPermissionLevel resolveCustomerPaymentTermReleasingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermId);

	/**
	 * Resolves permission level for customer payment term releasing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermId Identifier of the customer payment term
	 * @return permission level for customer payment term releasing
	 */
	BCnPermissionLevel resolveCustomerPaymentTermTerminationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermId);

	/**
	 * Resolves permission level for customer payment term releasing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPaymentTermId Identifier of the customer payment term
	 * @return permission level for customer payment term releasing
	 */
	BCnPermissionLevel resolveCustomerPaymentTermCancellationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermId);

	/* Customer payment term approval */

	/**
	 * Resolves permission level for customer payment term approval list viewing
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @return permission level
	 */
	BCnPermissionLevel resolveCustomerPaymentTermApprovalListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId);

	/**
	 * Resolves permission level for customer payment term approval list export
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @return permission level
	 */
	BCnPermissionLevel resolveCustomerPaymentTermApprovalListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId);

	/**
	 * Resolves the security condition for the customer payment term approval  entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer payment term approval  entity
	 */
	BCiGeneralMarketSecurityCondition resolveCustomerPaymentTermApprovalSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/**
	 * Resolves permission level for customer payment term approval authorization viewing
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalAuthorizationId customer payment term approval authorization id
	 * @return permission level
	 */
	BCnPermissionLevel resolveCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId);

	/**
	 * Resolves permission level for customer payment term approval authorization modification
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalAuthorizationId customer payment term approval authorization id
	 * @return permission level
	 */
	BCnPermissionLevel resolveCustomerPaymentTermApprovalAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId);

	interface BCiCustomerMandatoryFieldsStatus {

		/**
		 * True if all mandatory fields are filled
		 *
		 * @return valid
		 */
		boolean isValid();

		/**
		 * @return true if main contact person is not defined
		 */
		boolean isMainCustomerPersonMissing();

		/**
		 * @return the missing customer fields
		 */
		List<BCnCustomerField> getMissingCustomerFieldList();

		/**
		 * @return the missing customer peron fields
		 */
		List<BCnCustomerPersonField> getMissingCustomerPersonFieldList();
	}

}

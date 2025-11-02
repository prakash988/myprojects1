package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCiProtocolTOResolver}
 * </p>
 * <p>
 * Description: Protocol TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.11.2020 9:56
 */
public interface BCiProtocolTOResolver {

	/**
	 * Finds protocols data
	 *
	 * @param aSessionUser Session user
	 * @param aMarketMandantId Identification of the market mandant
	 * @param aCustomerIdCollection collection of customer IDs
	 * @param aValidSince valid since date
	 * @param aValidUntil valid until date
	 * @param aExcludedProtocolIdCollection collection of excluded protocol IDs
	 * @return List of found protocols
	 */
	List<BCiProtocolKeyValueOTO> findProtocols(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Collection<BCcDataId> aExcludedProtocolIdCollection);

	/**
	 * Appends protocol creation problems
	 *
	 * @param aCustomerMandatoryFieldsStatus customer mandatory fields status
	 * @param aProtocolCreationProblemList problem list
	 */
	void appendProtocolCreationProblems(
			BCiCustomerSecurityResolver.BCiCustomerMandatoryFieldsStatus aCustomerMandatoryFieldsStatus,
			List<String> aProtocolCreationProblemList);

	/**
	 * Resolves protocol owner info
	 *
	 * @param aProtocolEO the protocol EO
	 * @param aIncludeUserRole include user role
	 * @return the protocol owner info
	 */
	String resolveOwnerInfo(BCcProtocolEO aProtocolEO, boolean aIncludeUserRole);

	/**
	 * Resolves available protocol type list
	 *
	 * @param aCustomerEO customer EO
	 * @param aMarketMandantEO market mandant EO
	 * @param aOriginTypeCollection the origin type collection
	 * @param aProtocolCarModelSetType protocol car model set type
	 * @param aProtocolValidSince protocol valid since
	 * @return available protocol type list
	 */
	List<BCcProtocolTypeEO> resolveAvailableProtocolTypeList(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			BCnProtocolCarModelSetType aProtocolCarModelSetType,
			Date aProtocolValidSince);

	/**
	 * Resolves available TCO codes
	 *
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @return available tco codes
	 */
	List<String> resolveAvailableTcoCodeList(BCcProtocolBaseConditionEO aProtocolBaseConditionEO);

	/**
	 * @param aCustomerEO customer EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aCcbType ccb type
	 * @return available ccb code list
	 */
	List<String> resolveAvailableCcbCodeList(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolBaseConditionCcbType aCcbType);

	/**
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aTcoCode tco code
	 * @return default tco code
	 */
	String resolveDefaultTcoCode(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aTcoCode);

	/**
	 * @param aCustomerEO customer EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aCashCcbCode cash ccb code
	 * @return default cash ccb code
	 */
	String resolveDefaultCashCcbCode(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aCashCcbCode);

	/**
	 * @param aCustomerEO customer EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aLeaserCcbCode leaser ccb code
	 * @param aCashCcbCode
	 * @return leaser ccb code
	 */
	String resolveDefaultLeaserCcbCode(
			BCcCustomerEO aCustomerEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			String aLeaserCcbCode, String aCashCcbCode);

	/**
	 * Resolves the list of available protocol dealer access types
	 *
	 * @param aProtocolBaseConditionEO the protocol base condition
	 * @param aProtocolEO the protocol (optional)
	 * @return the list of available protocol dealer access types
	 */
	List<BCnProtocolDealerAccessType> resolveAvailableProtocolDealerAccessTypeList(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO);

	/**
	 * Creates the custom protocol base condition car model
	 *
	 * @param aProtocolBaseConditionEO the protocol base condition EO
	 * @param aCarModelEO the custom car model EO
	 * @param aProtocolEO the protocol EO
	 * @param aLastSortOrder the last sort order (optional)
	 * @return the new protocol base condition car model
	 */
	BCcProtocolBaseConditionCarModelEO createCustomProtocolBaseConditionCarModel(
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcCarModelEO aCarModelEO,
			BCcProtocolEO aProtocolEO,
			Integer aLastSortOrder);

	/**
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @return protocol car model selection type
	 */
	BCnProtocolCarModelSelectionType resolveProtocolCarModelSelectionType(BCcProtocolBaseConditionEO aProtocolBaseConditionEO);

	/**
	 * Validates customer for protocol creation
	 *
	 * @param aCustomerEO customer
	 * @param aProtocolEO protocol
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 */
	void validateProtocolCustomer(
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Validates protocol released
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolEO protocol EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aProtocolStateChanged is protocol state changed
	 * @param aIsProtocolRequest is protocol request context
	 */
	void validateProtocolReleasedState(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aProtocolStateChanged,
			boolean aIsProtocolRequest);

	/**
	 * Validates protocol cancelled state
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolEO protocol EO
	 */
	void validateProtocolCancelledState(BCiSessionUser aSessionUser, BCcProtocolEO aProtocolEO);

	/**
	 * Validates protocol dates and promo codes
	 *
	 * @param aCustomerEO customer
	 * @param aMarketMandantEO market mandant EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aProtocolEO protocol EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aPromoCodeList promo code list
	 * @param aValidSinceFieldPermissionLevel permission
	 * @param aValidUntilFieldPermissionLevel permission
	 * @param aPromoCodeFieldPermissionLevel permission
	 * @param aPromoCodeDeletionPermissionLevel permission
	 * @param aWarningList warning collectors
	 * @param aStrictValidation if true exception is thrown even for warnings
	 * @param aValidateOnlyChanges validations are executed only if data are changed
	 */
	void validateProtocolDatesAndPromoCodes(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			List<String> aWarningList,
			boolean aStrictValidation,
			boolean aValidateOnlyChanges);

	/**
	 * Resolve default protocol valid until
	 *
	 * @param aCustomerEO customer
	 * @param aProtocolEO protocol
	 * @param aProtocolBaseConditionEO protocol base condition
	 * @param aPromoCodeList promo code list
	 * @param aValidSince valid since
	 * @param aPreferredValidUntil preferred valid until
	 * @param aIgnoreCurrentProtocolValidUntil the current protocol valid until is not considered
	 * @return max protocol valid until
	 */
	Date resolveDefaultProtocolValidUntil(
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			List<BCcDataId> aPromoCodeList,
			Date aValidSince,
			Date aPreferredValidUntil,
			boolean aIgnoreCurrentProtocolValidUntil);

	/**
	 * Rejects protocol
	 *
	 * @param aSessionUser the session user
	 * @param aModificationContext the data modification context
	 * @param aProtocolEO protocol
	 */
	void rejectProtocol(BCiSessionUser aSessionUser, BCiDataModificationContext aModificationContext, BCcProtocolEO aProtocolEO);

	/**
	 * Terminates protocol to the given date
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolEO the protocol
	 * @param aMaxValidUntil valid until
	 */
	void terminateProtocol(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			Date aMaxValidUntil);

	/**
	 * Terminates protocol leaser
	 *
	 * @param aModificationContext the session user
	 * @param aProtocolLeaserEO protocol leaser
	 * @param aMaxValidUntil valid until
	 */
	void terminateProtocolLeaser(BCiDataModificationContext aModificationContext, BCcProtocolLeaserEO aProtocolLeaserEO, Date aMaxValidUntil);

	/**
	 * Resolves the list of overlapped customer contracts
	 *
	 * @param aCustomerEO Customer EO (required)
	 * @param aMarketMandantEO Market/mandant context (required)
	 * @param aProtocolEO Customer contract EO (can be null)
	 * @param aValidSince Valid since
	 * @param aValidUntil Valid until
	 * @param aPromoCodeList the list of associated promo-codes
	 * @return the list of overlapped customer contracts
	 */
	List<BCcProtocolEO> resolveOverlappedProtocolList(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeList);

	/**
	 * Updates protocol promo code list
	 *
	 * @param aProtocolEO protocol EO
	 * @param aPromoCodeIdList promo code id list
	 * @param aOldValidSince old valid since
	 * @param aOldValidUntil old valid until
	 * @return true if the protocol promo codes have been changed
	 */
	boolean updateProtocolPromoCodeList(
			BCcProtocolEO aProtocolEO,
			List<BCcDataId> aPromoCodeIdList,
			Date aOldValidSince,
			Date aOldValidUntil);

	/**
	 * Updates protocol benefit list
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolEO protocol EO
	 * @param aProtocolBenefitList the list of protocol benefits
	 * @return true if the protocol benefits have been changed
	 */
	boolean updateProtocolBenefitList(
			BCiDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			List<BCiProtocolBenefitITO> aProtocolBenefitList);

	/**
	 * Updates protocol benefit list
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestEO protocol request EO
	 * @param aProtocolBenefitList the list of protocol benefits
	 * @return true if the protocol benefits have been changed
	 */
	boolean updateProtocolRequestBenefitList(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiProtocolBenefitITO> aProtocolBenefitList);

	/**
	 * @param aProtocolEO protocol EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aOnlySelectableCarModels only selectable car models
	 * @param aLimitMaxCount limit max count
	 * @param aSearchPattern search pattern
	 * @param aExcludedProtocolBaseConditionCarModelIdSet exclude protocol base condition car model id set
	 * @return list of available car models
	 */
	List<BCiProtocolBaseConditionCarModelOTO> resolveAvailableCarModelList(
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aOnlyOpenCarModels,
			boolean aOnlySignificantCarModels,
			boolean aOnlySelectableCarModels,
			boolean aLimitMaxCount,
			String aSearchPattern,
			Set<BCcDataId> aExcludedProtocolBaseConditionCarModelIdSet);

	/**
	 * Gets the available protocol type name list for filter
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aSearchPattern the search pattern
	 * @return the available protocol type name list
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableFilterProtocolTypeNameList(
			BCiMarketMandantCondition aMarketMandantCondition,
			String aSearchPattern);

	/**
	 * Resolves protocol report info list
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerEO customer EO
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerEO leaser customer
	 * @param aProtocolTypeId protocol type id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aProtocolSelectionResolver resolves if protocol is selected
	 * @return protocol report info list
	 */
	List<BCiProtocolReportInfoItemOTO> resolveProtocolReportInfoList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCcCustomerEO aLeaserCustomerEO,
			BCcDataId aProtocolTypeId, Date aValidSince,
			Date aValidUntil,
			Function<BCcDataId, Boolean> aProtocolSelectionResolver);

	/**
	 * Resolves protocol report data
	 *
	 * @param aSessionUser session user
	 * @param aTemplateMarketEO the template market
	 * @param aLanguageEO preferred language
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aProtocolEO the protocol
	 * @param aLeaserCustomerEO leaser name
	 * @param aValidSince the protocol valid since
	 * @param aValidUntil the protocol valid until
	 * @param aIsProtocolValidityPeriodFilterUsedForCarModels is protocol validity period filter used for car models
	 * @return the protocol report data
	 */
	BCiProtocolReportDataOTO resolveProtocolReportData(
			BCiSessionUser aSessionUser,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcProtocolEO aProtocolEO,
			BCcCustomerEO aLeaserCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsProtocolValidityPeriodFilterUsedForCarModels);

	/**
	 * Resolves customer leaser protocol car model version report data
	 *
	 * @param aLeaserCustomerEO the identifier of the customer
	 * @param aValidSince protocol valid since
	 * @param aValidUntil protocol valid until
	 * @param aProtocolIdList protocol list
	 * @return the customer leaser protocol car model version report data
	 */
	BCiProtocolCarModelVersionReportDataOTO resolveProtocolCarModelVersionReportData(
			List<BCcDataId> aProtocolIdList,
			BCcCustomerEO aLeaserCustomerEO,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Updates cars from document
	 *
	 * @param aSessionUser session user
	 * @param aDocumentId document id
	 * @param aProtocolConsumer consumer
	 * @param aProcessTask the process task
	 */
	void processProtocols(
			BCiSessionUser aSessionUser,
			BCcDataId aDocumentId,
			Consumer<BCcProtocolEO> aProtocolConsumer,
			BCcProcessTask<?> aProcessTask);

	/**
	 * Creates new protocol request
	 *
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolEO protocol EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aProtocolRequestType protocol request type
	 * @param aValidSince valid since
	 * @return protocol request
	 */
	BCcProtocolRequestEO createProtocolRequest(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnProtocolRequestType aProtocolRequestType,
			Date aValidSince);

	/**
	 * Rejects open protocol requests
	 *
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolEO protocol EO
	 */
	void rejectOpenProtocolRequests(BCiSessionUser aSessionUser, BCcDataModificationContext aModificationContext, BCcProtocolEO aProtocolEO);

	/**
	 * @param aProtocolRequestEO protocol request EO
	 * @return protocol request protocol minimal valid since
	 */
	Date resolveProtocolRequestProtocolMinimalValidSince(BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * @param aProtocolRequestEO protocol request EO
	 * @return protocol request protocol maximal valid since
	 */
	Date resolveProtocolRequestProtocolMaximalValidSince(BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestEO protocol request EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aPromoCodeIdList promo code id list
	 */
	void validateProtocolRequestProtocolData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestEO aProtocolRequestEO,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aPromoCodeIdList);

	/**
	 * @param aProtocolTypeEO protocol type EO
	 * @return default protocol dealer access type
	 */
	BCnProtocolDealerAccessType resolveDefaultProtocolDealerAccessType(BCcProtocolTypeEO aProtocolTypeEO);

}

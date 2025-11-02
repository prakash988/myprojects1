package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiCustomerTOResolver}
 * </p>
 * <p>
 * Description: Customer TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.3.2013 22:05:41
 */
public interface BCiCustomerTOResolver {

	/**
	 * Finds customers data according to specified search pattern
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identification of the market
	 * @param aMarketCondition market condition (if null standard market condition for customer context is used)
	 * @param aCustomerTypes Array of the customer types
	 * @param aCustomerCareType customer care type (if not null the security restriction might be applied)
	 * @param aMasterCustomerRelationIdCollection master customers
	 * @param aCustomerLeaserIdCollection leaser customers
	 * @param aLeaserCustomerIdCollection leaser customer id collection
	 * @param aIsLeaser the "leaser" filter
	 * @param aCustomerRelationTypes Array of the customer relation types
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found customers
	 */
	List<BCiCustomerKeyValueOTO> findCustomers(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCcDataId> aMasterCustomerRelationIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection,
			Boolean aIsLeaser,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aExcludedCustomerIds,
			String aSearchPattern,
			boolean aWriteableAccess);

	/**
	 * Finds customer persons data according to specified search pattern
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found customer persons
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			String aSearchPattern,
			boolean aWriteableAccess);

	/**
	 * @param aCustomerPersonEO customer person EO
	 * @param aUserEO user EO
	 * @param aCurrentDate current date
	 * @return data processing
	 */
	BCcConsentToPersonalDataProcessingEO createDefaultConsentToPersonalDataProcessing(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcUserEO aUserEO,
			Date aCurrentDate);

	/**
	 * Gets the list of customer branches
	 *
	 * @param aMarketId market id
	 * @param aActive Activity flag
	 * @return the list of customer branches
	 */
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCcDataId aMarketId, Boolean aActive);

	/**
	 * Finds the responsible KAM user for given customer
	 *
	 * @param aCustomerEO the customer EO
	 * @return the responsible KAM user or <code>null</code>
	 */
	BCcUserEO findResponsibleKamUser(BCcCustomerEO aCustomerEO);

	/**
	 * Finds the responsible B2B user for given customer
	 *
	 * @param aMandantId mandant id
	 * @param aCustomerEO the customer EO
	 * @return the responsible B2B user or <code>null</code>
	 */
	BCcUserEO findResponsibleZoneManagerUser(BCcDataId aMandantId, BCcCustomerEO aCustomerEO);

	/**
	 * Resolves customer owner
	 *
	 * @param aMandantId the mandant id
	 * @param aCustomerEO the customer EO
	 * @return the customer owner
	 */
	BCcUserEO resolveCustomerOwner(BCcDataId aMandantId, BCcCustomerEO aCustomerEO);

	/**
	 * Resolves customer owner info
	 *
	 * @param aCustomerEO the customer EO
	 * @param aIncludeAreaInfo include area info
	 * @param aIncludeUserRole include user role
	 * @return the customer owner info
	 */
	String resolveOwnerInfo(BCcCustomerEO aCustomerEO, boolean aIncludeAreaInfo, boolean aIncludeUserRole);

	/**
	 * Resolves customer owner area info
	 *
	 * @param aCustomerEO the customer EO
	 * @return the customer owner area info
	 */
	String resolveOwnerAreaInfo(BCcCustomerEO aCustomerEO);

	/**
	 * Updates customer care type
	 *
	 * @param aCustomerEO customer EO
	 * @param aCustomerCareType care type
	 * @param aProtocolValidUntil protocol valid until
	 * @param aCustomerOriginEO customer origin EO
	 * @param aCustomerBusinessTypeEO customer branch EO
	 * @param aCustomerAreaAssignmentUpdater customer area assignment updater
	 * @param aProtocolTerminator protocol terminator
	 * @return is data changed
	 */
	boolean updateCustomerCareType(
			BCcCustomerEO aCustomerEO,
			BCnCustomerCareType aCustomerCareType,
			Date aProtocolValidUntil,
			BCcCustomerOriginEO aCustomerOriginEO,
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			Consumer<BCcCustomerEO> aCustomerAreaAssignmentUpdater,
			BiConsumer<BCcProtocolEO, Date> aProtocolTerminator);

	/**
	 * @return resolve minimal valid until
	 */
	Date resolveMinimalProtocolValidUntilForCustomerCareTypeModification();

	/**
	 * Validates customer business type
	 *
	 * @param aCustomerBusinessTypeEO customer business type
	 * @param aMarketEO market
	 * @param aCustomerCareType customer care type
	 */
	void validateCustomerBusinessType(
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			BCcMarketEO aMarketEO,
			BCnCustomerCareType aCustomerCareType);

	/**
	 * Validates the customer origin
	 *
	 * @param aNewCustomerOriginEO New customer origin
	 * @param aMarketEO Market
	 * @param aCustomerCareType customer care type
	 */
	void validateCustomerOrigin(
			BCcCustomerOriginEO aNewCustomerOriginEO,
			BCcMarketEO aMarketEO,
			BCnCustomerCareType aCustomerCareType);

	/**
	 * @param aCustomerBusinessTypeEO customer business type
	 * @param aLeaser leaser
	 * @param aLeaserType leaser type
	 * @param aTcoCode tco code
	 */
	void validateCustomerLeaser(
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			boolean aLeaser,
			BCnCustomerLeaserType aLeaserType,
			String aTcoCode);

	/**
	 * Resolves the main customer person name
	 *
	 * @param aCustomerId the customer identifier
	 * @return the customer identifier
	 */
	String resolveMainCustomerPersonName(BCcDataId aCustomerId);

	/**
	 * @param aCustomerEO customer EO
	 * @return resolves current customer payment term
	 */
	BCcCustomerPaymentTermEO resolveCurrentCustomerPaymentTerm(BCcCustomerEO aCustomerEO);

	/**
	 * @param aTemplateMarketEO template market EO
	 * @param aLanguageEO language EO
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aCustomerEO leaser customer EO
	 * @param aProtocolFilterValidSince protocol filter valid since
	 * @param aProtocolFilterValidUntil protocol filter valid until
	 * @param aIsValidityPeriodFilterUsedForCarModels is validity period filter used for car models
	 * @param aCustomerReportPartList customer report list
	 * @return customer report data
	 */
	BCiCustomerReportDataOTO resolveCustomerReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcCustomerEO aCustomerEO,
			Date aProtocolFilterValidSince,
			Date aProtocolFilterValidUntil,
			boolean aIsValidityPeriodFilterUsedForCarModels,
			List<BCnCustomerReportPart> aCustomerReportPartList);

	/**
	 * @param aTemplateMarketEO template market EO
	 * @param aLanguageEO language EO
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aCustomerEO customer EO
	 * @return subsidiary report data
	 */
	BCiCustomerSubsidiaryReportDataOTO resolveCustomerSubsidiaryReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportFormattingLocale,
			BCcCustomerEO aCustomerEO);

	/**
	 * @param aTemplateMarketEO template market EO
	 * @param aLanguageEO language EO
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aProtocolEO protocol EO
	 * @return subsidiary report data
	 */
	BCiCustomerSubsidiaryReportDataOTO resolveCustomerSubsidiaryReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportFormattingLocale,
			BCcProtocolEO aProtocolEO);

}

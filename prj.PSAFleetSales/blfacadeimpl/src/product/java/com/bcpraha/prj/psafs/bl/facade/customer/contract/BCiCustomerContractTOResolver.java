package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendix1ReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendixBReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractFleetCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCiCustomerContractTOResolver}
 * </p>
 * <p>
 * Description: Customer contract TO resolver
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
public interface BCiCustomerContractTOResolver {

	/**
	 * Resolves customer contract detail
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aSlaveCustomerContext Indicates whether the customer contract detail is shown in the
	 * 		slave customer context
	 * @return customer contract detail
	 */
	BCiCustomerContractDetailOTO resolveCustomerContractDetail(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			boolean aSlaveCustomerContext);

	/**
	 * Resolves current customer contract detail
	 *
	 * @param aSessionUser Session user
	 * @return current customer contract detail
	 */
	BCiCurrentCustomerContractDetailOTO resolveCurrentCustomerContractDetail(BCiSessionUser aSessionUser);

	/**
	 * Resolves customer contract detail for the new customer contract
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aOnlyDefaultData Indicates whether the default data or data for the bew customer
	 * 		contract is generated
	 * @param aSlaveCustomerContext Indicates whether the customer contract detail is shown in the
	 * 		slave customer context
	 * @return customer contract detail for the new customer contract
	 */
	BCiCustomerContractDetailOTO resolveCustomerContractDetailForNewCustomerContract(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aOnlyDefaultData,
			boolean aSlaveCustomerContext);

	/**
	 * Resolves the new customer contract period for modification from the given source
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractBonusITO The data source
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @return the new customer contract period for modification
	 */
	BCiNewCustomerContractPeriodForModificationOTO resolveNewCustomerContractPeriodForModification(
			BCiSessionUser aSessionUser,
			BCiCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Resolves customer contract bonus for the given customer contract period or directly for the
	 * customer contract condition and other attributes (used for new contract)
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractPeriodEO Customer contract period EO
	 * @param aCustomerContractConditionEO Customer contract condition EO
	 * @param aPreferCustomerContractCondition Indicates whether customer contract condition is
	 * 		preferred
	 * @param aIsCustomerContractPeriodSplit Indicates whether the customer contract period has been
	 * 		split
	 * @param aForceDisableCustomerContractPeriodSplitting Indicates whether the customer contract
	 * 		period splitting should be disabled or not
	 * @param aSourceCustomerContractBonusITO Source data for copying of the values
	 * @param aCustomerContractAdvertisingSubsidyDataITO the current customer contract advertising
	 * 		subsidy data
	 * @return the customer contract bonus
	 */
	BCiCustomerContractBonusOTO resolveCustomerContractBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			boolean aPreferCustomerContractCondition,
			boolean aIsCustomerContractPeriodSplit,
			boolean aForceDisableCustomerContractPeriodSplitting,
			BCiCustomerContractBonusITO aSourceCustomerContractBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Resolves the new customer contract car model bonus
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO the customer contract EO
	 * @param aCustomerContractPeriodEO the customer contract period EO
	 * @param aCustomerContractConditionEO the customer contract condition EO
	 * @param aCustomerContractConditionCarModelEO the customer contract condition car model EO
	 * @param aCarModelITO the new car model data
	 * @param aCustomerContractAdvertisingSubsidyDataITO the customer contract advertising subsidy
	 * 		data
	 * @return the new customer contract car model bonus
	 */
	BCiCustomerContractCarModelBonusOTO resolveNewCustomerContractCarModelBonus(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCiCarModelITO aCarModelITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Updates the customer contract
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract to update
	 * @param aCustomerContractITO New customer contract data
	 * @return The message for the user or <code>null</code>
	 */
	BCiMessageOTO updateCustomerContract(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCiCustomerContractITO aCustomerContractITO);

	/**
	 * Validates the customer contract attributes
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId The identifier of the dealer
	 * @param aCustomerId The identifier of the customer
	 * @param aCustomerContractId The identifier of the customer contract (<code>null</code> if the
	 * 		new contract is being created)
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerContractConditionId Identifier of the current customer contract condition
	 * @param aCustomerContractState The current customer contract state
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @return The result of the validation
	 */
	BCiCustomerContractValidationResultOTO validateCustomerContractAttributes(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerContractConditionId,
			BCnCustomerContractState aCustomerContractState,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Validates the business customer number
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerEO Customer EO
	 * @param aBusinessCustomerNumber Tested business customer number
	 */
	void validateBusinessCustomerNumber(BCcDataId aMandantId, BCcCustomerEO aCustomerEO, String aBusinessCustomerNumber);

	/**
	 * Validates the dealer number for customer
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerContractTypeEO Customer contract type EO
	 * @param aCustomerEO Customer EO
	 * @param aDealerNumberForCustomer the dealer number for customer
	 */
	void validateDealerNumberForCustomer(
			BCcDataId aMandantId,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCcCustomerEO aCustomerEO,
			String aDealerNumberForCustomer);

	/**
	 * Resolves list of available customer contract types
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Dealer EO
	 * @param aCustomerContractValidSince customer contract valid since
	 * @return list of available customer contract types
	 */
	List<BCcCustomerContractTypeEO> resolveAvailableCustomerContractTypeList(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			Date aCustomerContractValidSince);

	/**
	 * Resolves list of available customer contract states
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO the dealer EO
	 * @param aCustomerEO The customer EO
	 * @param aCustomerContractEO Customer contract EO
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractTypeEO Customer contract type EO
	 * @param aAdvertisingSubsidySupported Indicates whether the advertising subsidy is supported or
	 * 		not
	 * @return list of available customer contract states
	 */
	List<BCnCustomerContractState> resolveAvailableCustomerContractStateList(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO, BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			Date aValidSince,
			Date aValidUntil,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			boolean aAdvertisingSubsidySupported);

	/**
	 * Resolves the available responsible user roles
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO The customer EO
	 * @param aCustomerContractEO customer contract EO
	 * @param aCustomerContractTypeEO customer contact type EO
	 * @param aCustomerContractState The current customer contract state
	 * @return the available responsible user roles
	 */
	BCcCustomerContractUserRoles resolveAvailableResponsibleUserRoles(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState);

	/**
	 * Resolves the available responsible user roles
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO The customer EO
	 * @param aCustomerContractEO customer contract EO
	 * @param aCustomerKamSalesAreaEO Customer KAM sales area EO
	 * @param aCustomerCareType The customer care type
	 * @param aCustomerContractTypeEO customer contact type EO
	 * @param aCustomerContractState The current customer contract state
	 * @return the available responsible user roles
	 */
	BCcCustomerContractUserRoles resolveAvailableResponsibleUserRoles(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcSalesAreaEO aCustomerKamSalesAreaEO,
			BCnCustomerCareType aCustomerCareType,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState);

	/**
	 * Resolves the customer contract bonus for the car model and the dependent value
	 *
	 * @param aCustomerContractConditionCarModelEO Customer contract condition car model EO
	 * @param aDependentValue the dependent value
	 * @param aOnlyDefault Indicates whether the default value is considered
	 * @return the customer contract bonus data
	 */
	BCiCustomerContractConditionCarModelBonusData resolveCustomerContractConditionCarModelBonus(
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BigDecimal aDependentValue,
			boolean aOnlyDefault);

	/**
	 * Resolves data for the customer contract report
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractReportType report type
	 * @return the data for the customer contract report
	 */
	BCiCustomerContractReportDataOTO resolveCustomerContractReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCnCustomerContractReportType aCustomerContractReportType);

	/**
	 * Resolves data for the customer contract report
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractReportType report type
	 * @return the data for the customer contract report
	 */
	BCiCustomerContractReportDataOTO resolveCustomerContractBonusReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCnCustomerContractReportType aCustomerContractReportType);

	/**
	 * Resolves data for the customer contract report (Appendix 1)
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return the data for the customer contract report
	 */
	BCiCustomerContractAppendix1ReportDataOTO resolveCustomerContractAppendix1ReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves data for the customer contract report (Appendix B)
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return the data for the customer contract report
	 */
	BCiCustomerContractAppendixBReportDataOTO resolveCustomerContractAppendixBReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves data for the customer contract report (Fleet certificate)
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return the data for the customer contract report
	 */
	BCiCustomerContractFleetCertificateReportDataOTO resolveCustomerContractFleetCertificateReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves data for the customer contract condition template report data
	 *
	 * @param aCarModelSetId Identifier of the car model set
	 * @param aCustomerContractConditionTemplateType template type
	 * @param aCustomerContractTypeIdList contract type id list
	 * @return report data
	 */
	BCiCustomerContractConditionTemplateReportDataOTO resolveCustomerContractConditionTemplateReportData(
			BCcDataId aCarModelSetId,
			BCnCustomerContractConditionTemplateType aCustomerContractConditionTemplateType,
			List<BCcDataId> aCustomerContractTypeIdList);

	/**
	 * Resolves data for the customer contract condition template report data
	 *
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return report data
	 */
	BCiCustomerContractConditionTemplateReportDataOTO resolveCustomerContractConditionTemplateReportData(BCcDataId aCustomerContractConditionId);

}

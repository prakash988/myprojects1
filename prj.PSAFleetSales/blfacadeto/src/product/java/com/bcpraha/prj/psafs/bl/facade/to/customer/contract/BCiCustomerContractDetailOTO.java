package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractDetailOTO}
 * </p>
 * <p>
 * Description: Customer contract detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 10. 1. 2014 15:25:41
 */
@PlTO
public interface BCiCustomerContractDetailOTO extends BCiCustomerContractInfoOTO, BCiVersionable {

	/**
	 * @return the dealer identifier
	 */
	@Nullable(true)
	BCcDataId getDealerId();

	/**
	 * @return the customer identifier
	 */
	@Nullable(true)
	BCcDataId getCustomerId();

	/**
	 * @return the customer's sales area identifier
	 */
	@Nullable(true)
	BCcDataId getCustomerKamSalesAreaId();

	/**
	 * @return the customer care type
	 */
	@Nullable(true)
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return the business customer number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	String getBusinessCustomerNumber();

	/**
	 * @return the customer contract state composite
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_HISTORY_ENTITY.CONTRACT_STATE_NULLABLE)
	BCiCustomerContractStateOTO getCustomerContractState();

	/**
	 * @return indicates whether the customer contract state has to be modified after opening the data in edit-mode
	 */
	boolean isCustomerContractStateModificationRequired();

	/**
	 * @return the contract comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the contract internal comment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

	/**
	 * @return Indicates whether the certificate for subsidiaries exists
	 */
	@Nullable(true)
	/* it is set to true because of the PL */
	boolean isCertificateSubsidiaries();

	/**
	 * @return Indicates whether the certificate for employee exists
	 */
	@Nullable(true)
	/* it is set to true because of the PL */
	boolean isCertificateEmployee();

	/**
	 * @return Indicates whether there is generated appendix A
	 */
	@Nullable(true)
	/* it is set to true because of the PL */
	boolean isAppendixA();

	/**
	 * @return the maximal number of employee certificates that could be generated
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.MAX_EMPLOYEE_CERTIFICATES_NULLABLE)
	Integer getMaximalEmployeeCertificateCount();

	/**
	 * @return the current number of already generated employee certificates
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.MAX_EMPLOYEE_CERTIFICATES_NULLABLE)
	Integer getGeneratedEmployeeCertificateCount();

	/**
	 * @return Indicates whether there is supported advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	boolean isAdvertisingSubsidy();

	/**
	 * @return Type of the advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_TYPE_NULLABLE)
	BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType();

	/**
	 * @return Type of the advertising subsidy
	 */
	@Size(max = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_NULLABLE)
	String getDealerNumberForCustomer();

	/**
	 * @return Type of the advertising subsidy assignment
	 */
	@Nullable(value = false)
	BCnCustomerContractAdvertisingSubsidyAssignmentType getAdvertisingSubsidyAssignmentType();

	/**
	 * @return the global advertising subsidy. The value has to be <code>not null</code> in case of
	 * 		assignment type is
	 * 		{@link BCnCustomerContractAdvertisingSubsidyAssignmentType#ALL_CAR_MODELS}. Otherwise
	 * 		the value has to be <code>null</code>.
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.GLOBAL_ADVERTISING_SUBSIDY_NULLABLE)
	BigDecimal getGlobalAdvertisingSubsidy();

	/**
	 * @return the list of advertising subsidy steps. The list has to contain at least one step in
	 * 		case of assignment type is
	 * 		{@link BCnCustomerContractAdvertisingSubsidyAssignmentType#APPLICATION_DEPENDENT_STEPS}
	 * 		. Otherwise the list has to be empty.
	 */
	@Valid
	@Nullable(value = false)
	List<BCiCustomerContractAdvertisingSubsidyOTO> getAdvertisingSubsidyList();

	/**
	 * @return the customer contract bonus
	 */
	@Valid
	@Nullable(false)
	BCiCustomerContractBonusOTO getContractBonus();

	/* Action securities */

	/**
	 * Indicates whether "customer contract" can be modified or not
	 *
	 * @return permission level for the "customer contract" modification
	 */
	BCnPermissionLevel getCustomerContractModificationPermissionLevel();

	/**
	 * Indicates whether "customer contract" can be deleted or not
	 *
	 * @return permission level for the "customer contract" deletion
	 */
	BCnPermissionLevel getCustomerContractDeletionPermissionLevel();

	/**
	 * Indicates whether "customer contract report" can be generated or not
	 *
	 * @return permission level for the "customer contract report" generation
	 */
	BCnPermissionLevel getCustomerContractReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract bonus report" can be generated or not
	 *
	 * @return permission level for the "customer contract bonus report" generation
	 */
	BCnPermissionLevel getCustomerContractBonusReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract Appendix 1 report" can be generated or not
	 *
	 * @return permission level for the "customer contract Appendix 1 report" generation
	 */
	BCnPermissionLevel getCustomerContractAppendix1ReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract Appendix A report" can be generated or not
	 *
	 * @return permission level for the "customer contract Appendix 1 report" generation
	 */
	BCnPermissionLevel getCustomerContractAppendixAReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract Appendix B report" can be generated or not
	 *
	 * @return permission level for the "customer contract Appendix B report" generation
	 */
	BCnPermissionLevel getCustomerContractAppendixBReportGenerationPermissionLevel();

	/**
	 * Indicates whether "customer contract fleet certificate report" can be generated or not
	 *
	 * @return permission level for the "customer contract fleet certificate report" generation
	 */
	BCnPermissionLevel getCustomerContractFleetCertificateReportGenerationPermissionLevel();

	/* Field modification securities */

	/**
	 * Indicates whether "valid since" can be modified or not
	 *
	 * @return permission level for the "valid since" modification
	 */
	BCnPermissionLevel getValidSinceModificationPermissionLevel();

	/**
	 * Indicates whether "valid until" can be modified or not
	 *
	 * @return permission level for the "valid until" modification
	 */
	BCnPermissionLevel getValidUntilModificationPermissionLevel();

	/**
	 * Indicates whether "contract type" can be modified or not
	 *
	 * @return permission level for the "contract type" modification
	 */
	BCnPermissionLevel getContractTypeModificationPermissionLevel();

	/**
	 * Indicates whether "contract state" can be modified or not
	 *
	 * @return permission level for the "contract state" modification
	 */
	BCnPermissionLevel getContractStateModificationPermissionLevel();

	/**
	 * Indicates whether "contract extension type" can be modified or not
	 *
	 * @return permission level for the "contract extension type" modification
	 */
	BCnPermissionLevel getContractExtensionTypeModificationPermissionLevel();

	/**
	 * Indicates whether "responsible user role" can be modified or not
	 *
	 * @return permission level for the "responsible user role" modification
	 */
	BCnPermissionLevel getResponsibleUserRoleModificationPermissionLevel();

	/**
	 * Indicates whether "comment" can be modified or not
	 *
	 * @return permission level for the "comment" modification
	 */
	BCnPermissionLevel getCommentModificationPermissionLevel();

	/**
	 * Indicates whether "internal comment" can be modified or not
	 *
	 * @return permission level for the "internal comment" modification
	 */
	BCnPermissionLevel getInternalCommentModificationPermissionLevel();

	/**
	 * Indicates whether "certificate subsidiaries flag" can be modified or not
	 *
	 * @return permission level for the "certificate subsidiaries flag" modification
	 */
	BCnPermissionLevel getCertificateSubsidiariesFlagModificationPermissionLevel();

	/**
	 * Indicates whether "certificate employee flag" can be modified or not
	 *
	 * @return permission level for the "certificate employee flag" modification
	 */
	BCnPermissionLevel getCertificateEmployeeFlagModificationPermissionLevel();

	/**
	 * Indicates whether "appendix-A flag" can be modified or not
	 *
	 * @return permission level for the "appendix-A flag" modification
	 */
	BCnPermissionLevel getAppendixAFlagModificationPermissionLevel();

	/**
	 * Indicates whether "maximal employee certificate count count" can be modified or not
	 *
	 * @return permission level for the "maximal employee certificate count" modification
	 */
	BCnPermissionLevel getMaximalEmployeeCertificateCountModificationPermissionLevel();

	/**
	 * Indicates whether "data of the advertising subsidy" can be modified or not
	 *
	 * @return permission level for the "data of the advertising subsidy" modification
	 */
	BCnPermissionLevel getAdvertisingSubsidyDataModificationPermissionLevel();

	/* Available data */

	/**
	 * @return the list of available contract extension types
	 */
	List<BCnCustomerContractExtensionType> getAvailableContractExtensionTypeList();

	/**
	 * @return the maximal customer contract duration in days. <code>null</code> represents
	 * 		"unlimited"
	 */
	Integer getMaximalCustomerContractDurationInDays();

}

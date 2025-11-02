package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>
 * Title: {@link BCiCustomerDetailOTO}
 * </p>
 * <p>
 * Description: Customer detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.9.2013 14:53:00
 */
@PlTO
public interface BCiCustomerDetailOTO extends BCiCustomerInfoOTO {

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return the fax
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FAX_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FAX_LENGTH)
	String getFax();

	/**
	 * @return the mail
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the web page
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.WWW_LENGTH)
	String getWww();

	/**
	 * @return the broker ident of customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BROKER_IDENT_LENGTH)
	String getCustomerBrokerIdent();

	/**
	 * @return the sales area name and its responsible KAM user name
	 */
	@Nullable(value = true)
	String getSalesAreaNameAndResponsibleUsers();

	/**
	 * @return the customer classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerClassification();

	/**
	 * @return the customer origin
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerOrigin();

	/**
	 * @return the customer relation type
	 */
	@Nullable(value = false)
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * @return the master customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getMasterCustomer();

	/**
	 * @return the name of the main customer person
	 */
	@Nullable(value = true)
	String getMainCustomerPersonName();

	/**
	 * @return links to the customer data of the other mandants
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks();

	/* Action securities */

	/**
	 * Indicates whether "customer" can be deleted or not
	 *
	 * @return permission level for the "customer" deletion
	 */
	BCnPermissionLevel getCustomerDeletionPermissionLevel();

	/**
	 * Indicates whether "customer" can be linked to other mandant data or not
	 *
	 * @return permission level for the "customer" linking
	 */
	BCnPermissionLevel getCustomerOtherMandantLinkingPermissionLevel();

	/**
	 * Indicates whether "customer" can be unlinked from other mandant data or not
	 *
	 * @return permission level for the "customer" unlinking
	 */
	BCnPermissionLevel getCustomerOtherMandantUnlinkingPermissionLevel();

	/**
	 * Indicates whether a new "car bonus application" can be created or not
	 *
	 * @return permission level for the "car bonus application" creation
	 */
	BCnPermissionLevel getCarBonusApplicationCreationPermissionLevel();

	/**
	 * @return permission level for accessing customer contact list
	 */
	BCnPermissionLevel getViewCustomerContactListPermissionLevel();

	/**
	 * @return permission level for accessing customer person list
	 */
	BCnPermissionLevel getViewCustomerPersonListPermissionLevel();

	/**
	 * @return permission level for accessing customer document list
	 */
	BCnPermissionLevel getViewCustomerDocumentListPermissionLevel();

	/**
	 * @return permission level for accessing customer address data
	 */
	BCnPermissionLevel getViewCustomerAddressDataPermissionLevel();

	/**
	 * @return permission level for accessing customer care data
	 */
	BCnPermissionLevel getViewCustomerCareDataPermissionLevel();

	/**
	 * @return permission level for accessing customer profile data
	 */
	BCnPermissionLevel getViewCustomerProfileDataPermissionLevel();

	/**
	 * @return permission level for accessing customer interest data
	 */
	BCnPermissionLevel getViewCustomerInterestDataPermissionLevel();

	/**
	 * @return permission level for accessing customer contract data
	 */
	BCnPermissionLevel getViewCustomerContractDataPermissionLevel();

	/**
	 * @return permission level for accessing car bonus application list
	 */
	BCnPermissionLevel getViewCarBonusApplicationListPermissionLevel();

	/**
	 * @return permission level for accessing car bonus application (advertising subsidy) list
	 */
	BCnPermissionLevel getViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel();

	/**
	 * @return permission level for accessing customer dealer access data
	 */
	BCnPermissionLevel getViewCustomerDealerAccessDataPermissionLevel();

	/**
	 * @return permission level for accessing customer subsidiary data
	 */
	BCnPermissionLevel getViewCustomerSubsidiaryDataPermissionLevel();

	/**
	 * @return permission level for accessing customer user management data
	 */
	BCnPermissionLevel getViewCustomerUserManagementDataPermissionLevel();

	/* Field securities */

	/**
	 * @return permission level for viewing main customer person
	 */
	BCnPermissionLevel getViewCustomerMainCustomerPersonPermissionLevel();

	/**
	 * @return permission level for viewing customer phone
	 */
	BCnPermissionLevel getViewCustomerPhonePermissionLevel();

	/**
	 * @return permission level for viewing responsible sales area "B2B" user
	 */
	BCnPermissionLevel getViewResponsibleSalesAreaB2bUserPermissionLevel();

}

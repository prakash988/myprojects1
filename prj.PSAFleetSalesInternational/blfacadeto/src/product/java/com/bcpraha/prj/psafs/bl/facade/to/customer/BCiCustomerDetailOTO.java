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
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportAwareOTO;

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
public interface BCiCustomerDetailOTO extends BCiCustomerInfoOTO, BCiExternalSystemDataExportAwareOTO {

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
	 * @return owner info
	 */
	@Nullable(value = true)
	String getOwnerInfo();

	/**
	 * @return owner area info
	 */
	@Nullable(value = true)
	String getOwnerAreaInfo();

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
	 * @return customer statistics
	 */
	@Valid
	@Nullable(value = true)
	BCiCustomerProtocolStatisticsOTO getCustomerProtocolStatistics();

	/* Action securities */

	/**
	 * Indicates whether "customer" can be deleted or not
	 *
	 * @return permission level for the "customer" deletion
	 */
	BCnPermissionLevel getCustomerDeletionPermissionLevel();

	/**
	 * @return permission level for accessing customer report data
	 */
	BCnPermissionLevel getViewCustomerReportPermissionLevel();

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
	 * @return permission level for accessing customer rrdi number relation list
	 */
	BCnPermissionLevel getViewCustomerRrdiNumberRelationListPermissionLevel();

	/**
	 * @return permission level for accessing customer protocol list
	 */
	BCnPermissionLevel getViewCustomerProtocolListPermissionLevel();

	/**
	 * @return permission level for accessing customer protocol request list
	 */
	BCnPermissionLevel getViewCustomerProtocolRequestListPermissionLevel();

	/**
	 * @return permission level for accessing the bonus list
	 */
	BCnPermissionLevel getViewCustomerBonusListPermissionLevel();

	/**
	 * @return permission level for accessing the bonus payment list
	 */
	BCnPermissionLevel getViewCustomerBonusPaymentListPermissionLevel();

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
	 * @return permission level for accessing customer subsidiary data
	 */
	BCnPermissionLevel getViewCustomerSubsidiaryDataPermissionLevel();

	/**
	 * @return permission level for accessing customer subsidiary list
	 */
	BCnPermissionLevel getViewCustomerSubsidiaryListPermissionLevel();

	/**
	 * @return permission level for accessing customer
	 */
	BCnPermissionLevel getViewCustomerPaymentTermListPermissionLevel();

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
	 * @return permission level for viewing master customer detail
	 */
	BCnPermissionLevel getViewMasterCustomerPermissionLevel();

	/**
	 * @return permission level for viewing customer protocol statistics
	 */
	BCnPermissionLevel getViewCustomerProtocolStatistics();

}

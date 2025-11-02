package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;

/**
 * <p>
 * Title: {@link BCiProtocolDetailOTO}
 * </p>
 * <p>
 * Description: The protocol detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.09.2020 13:37
 */
@PlTO
public interface BCiProtocolDetailOTO
		extends BCiVersionable, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiExternalSystemDataExportAwareOTO,
		BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the protocol code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_CODE_NULLABLE)
	String getProtocolCode();

	/**
	 * @return the protocol type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	String getProtocolTypeName();

	/**
	 * @return the list of promo codes
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	String getPromoCodes();

	/**
	 * @return the protocol level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCnProtocolSalesType getSalesType();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_NULLABLE)
	BCnProtocolState getProtocolState();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	BCnProtocolResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return is confidential
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	boolean isConfidential();

	/**
	 * @return the customer identifier
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the customer legal name
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	String getCustomerLegalName();

	/**
	 * @return the street and number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH
			+ BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH + 1)
	String getStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE || BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH + BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH + 1)
	String getZipAndCity();

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return the customerType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	BCnCustomerType getCustomerType();

	/**
	 * @return the customer relation type
	 */
	@Nullable(value = false)
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * @return the name of the main customer person
	 */
	@Nullable(value = true)
	String getMainCustomerPersonName();

	/**
	 * @return owner info
	 */
	@Nullable(value = true)
	String getOwnerInfo();

	/**
	 * @return the customerCareType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	BCnCustomerMarketDependentCareType getCustomerCareType();

	/**
	 * @return the customer classification name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	String getCustomerClassificationName();

	/**
	 * @return the dynamic list of protocol requests
	 */
	List<BCiProtocolRequestViewDescriptorOTO> getProtocolRequestList();

	/**
	 * @return the list of messages
	 */
	List<BCiMessageOTO> getMessageList();

	/* Security actions */

	/**
	 * Indicates whether "phone" field can be visible or not
	 *
	 * @return permission level for phone field
	 */
	BCnPermissionLevel getPhoneFieldPermissionLevel();

	/**
	 * Indicates whether "main customer person name" field can be visible or not
	 *
	 * @return permission level for main customer person name field
	 */
	BCnPermissionLevel getMainCustomerPersonNameFieldPermissionLevel();

	/**
	 * @return permission level for link to the customer data
	 */
	BCnPermissionLevel getViewCustomerPermissionLevel();

	/**
	 * @return protocol state modification permission level
	 */
	BCnPermissionLevel getProtocolStateModificationPermissionLevel();

	/**
	 * Indicates whether "protocol" can be deleted or not
	 *
	 * @return permission level for the "promo code" deletion
	 */
	BCnPermissionLevel getProtocolDeletionPermissionLevel();

	/**
	 * @return permission level for accessing protocol base data
	 */
	BCnPermissionLevel getViewProtocolBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing protocol discount data
	 */
	BCnPermissionLevel getViewProtocolDiscountDataPermissionLevel();

	/**
	 * @return permission level for accessing protocol dealer access data
	 */
	BCnPermissionLevel getViewProtocolDealerAccessDataPermissionLevel();

	/**
	 * @return permission level for accessing protocol leaser data
	 */
	BCnPermissionLevel getViewProtocolLeaserDataPermissionLevel();

	/**
	 * @return permission level for accessing protocol history list
	 */
	BCnPermissionLevel getViewProtocolProtocolHistoryListPermissionLevel();

	/**
	 * @return permission level for accessing the bonus payment list
	 */
	BCnPermissionLevel getViewProtocolBonusPaymentListPermissionLevel();
}

package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiContactInfoOTO}
 * </p>
 * <p>
 * Description: Contact info OTO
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
 * @date 2.5.2013 8:28:31
 */
@PlTO
public interface BCiContactInfoOTO extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject {

	/**
	 * @return the identifier of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	BCcDataId getContactId();

	/**
	 * @return the internal number of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	String getContactNumber();

	/**
	 * @return contact target type
	 */
	@Nullable(false)
	BCnContactTargetType getContactTargetType();


	/* Dealer data - valid only if the contact target type is DEALER */

	/**
	 * @return the dealerId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the dealerName
	 */
	@Size(max = BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NAME_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DSY_DEALER_ENTITY.DEALER_NAME_NULLABLE)
	String getDealerName();

	/* Customer data - valid only if the contact target type is CUSTOMER */

	/**
	 * @return the customerId
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the customerName
	 */
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	String getCustomerNationalIdent();

	/**
	 * @return the customerName
	 */
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	String getCustomerLegalName();

	/**
	 * @return the customerType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_TYPE_NULLABLE)
	BCnCustomerType getCustomerType();

	/* Common data - valid both for the dealer and the customer */

	/**
	 * @return owner info
	 */
	@Nullable(value = true)
	String getOwnerInfo();

	/**
	 * @return the street and number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	String getStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	String getZipAndCity();

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	String getPhone();

	/**
	 * @return the fax
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE
			|| BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	String getFax();

	/* Contact data */

	/**
	 * @return the type of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_TYPE_NULLABLE)
	BCnContactType getContactType();

	/**
	 * @return the state of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_STATE_NULLABLE)
	BCnContactState getContactState();

	/**
	 * @return the category of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getContactCategory();

	/**
	 * @return the date and start time of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_START_DATE_NULLABLE)
	Date getContactStartDate();

	/**
	 * @return the date and start time of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_END_DATE_NULLABLE)
	Date getContactEndDate();

	/**
	 * @return id and name of responsible user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * @return the name of the user who created the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_BY_NULLABLE)
	String getContactCreatedByUserName();

	/**
	 * @return the date when the contact was created
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_CREATED_AT_NULLABLE)
	Date getContactCreatedAt();

	/**
	 * @return the name of the user who changed the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CHANGE_USER_ID_NULLABLE)
	String getContactChangedByUserName();

	/**
	 * @return the date when the contact was changed
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CHANGE_DATE_NULLABLE)
	Date getContactChangedAt();

	/**
	 * @return the confidential flag
	 */
	@Nullable(true)
	Boolean getIsConfidential();

	/**
	 * @return contact traffic light
	 */
	//@Nullable(value = false)
	BCnContactTrafficLight getTrafficLight();

}

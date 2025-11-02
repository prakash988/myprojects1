package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;


/**
 * <p>Title: {@link BCiNewContactITO}</p>
 * <p>Description: The new contact ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 2.5.2013 9:41:19
 * @version $Rev$
 *
 */
@PlTO
public interface BCiNewContactITO extends BCiInputDataObject {
	
	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();
	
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
	 * @return the identifier of the contact category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_CATEGORY_ID_NULLABLE)
	BCcDataId getContactCategoryId();
	
	/**
	 * @return the date and start time of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_START_DATE_NULLABLE)
	Date getContactStartDate(); 

	/**
	 * @return the date and end time of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_END_DATE_NULLABLE)
	Date getContactEndDate(); 

	/**
	 * @return the identifier of the contact responsible user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCcDataId getResponsibleUserId();
	
}

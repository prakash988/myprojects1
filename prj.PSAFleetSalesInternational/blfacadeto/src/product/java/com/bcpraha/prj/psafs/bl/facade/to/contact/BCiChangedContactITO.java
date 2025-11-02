package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;

/**
 * <p>
 * Title: {@link BCiChangedContactITO}
 * </p>
 * <p>
 * Description: The changed contact ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 2.5.2013 9:41:19
 * @version $Rev$
 */
@PlTO
public interface BCiChangedContactITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the contact
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.CONTACT_ID_NULLABLE)
	BCcDataId getContactId();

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

	/**
	 * @return <code>true</code> if the contact is confidential.
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_ENTITY.IS_CONFIDENTIAL_NULLABLE)
	Boolean getIsConfidential();
	
	/**
	 * Gets list of all contact participants (selected dealer persons)
	 * 
	 * @return list of all contact participants (selected dealer persons)
	 */
	@Valid
	List<BCiContactParticipantITO> getContactParticipantList();

	/**
	 * Gets list of contact protocols
	 * 
	 * @return the list of contact protocols
	 */
	@Valid
	List<BCiContactProtocolItemITO> getContactProtocolList();

	/**
	 * Gets list of contact documents
	 * 
	 * @return the list of contact documents
	 */
	@Valid
	List<BCiDataDocumentItemITO> getContactDocumentList();

}

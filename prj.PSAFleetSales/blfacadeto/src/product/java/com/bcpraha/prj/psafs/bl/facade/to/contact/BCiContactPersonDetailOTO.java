package com.bcpraha.prj.psafs.bl.facade.to.contact;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiContactPersonDetailOTO}
 * </p>
 * <p>
 * Description: Contact person info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.9.2013 14:38:37
 * @version $Rev: 437 $
 */
@PlTO
public interface BCiContactPersonDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the contact person
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.CONTACT_PERSON_ID_NULLABLE)
	BCcDataId getContactPersonId();

	/**
	 * @return the salutation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.SALUTATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalutation();

	/**
	 * @return the firstName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the lastName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * @return the phone
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * @return the email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCO_CONTACT_PERSON_ENTITY.EMAIL_LENGTH)
	String getEmail();
	
	/* Action securities */

	/**
	 * Indicates whether "contact person" can be modified or not
	 * 
	 * @return permission level for the "contact person" modification
	 */
	BCnPermissionLevel getContactPersonModificationPermissionLevel();
	
}

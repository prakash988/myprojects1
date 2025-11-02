package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;

/**
 * <p>
 * Title: {@link BCiNewContactForModificationOTO}
 * </p>
 * <p>
 * Description: The new contact for modification OTO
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
public interface BCiNewContactForModificationOTO extends BCiOutputDataObject {

	/**
	 * @return type of the contact type
	 */
	BCnContactTargetType getContactTargetType();

	/**
	 * @return dealer identifier and name (number)
	 */
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return customer identifier and name (number)
	 */
	BCiKeyValueOTO<BCcDataId, String> getCustomer();

	/**
	 * @return the category of the contact
	 */
	BCiKeyValueOTO<BCcDataId, String> getContactCategory();

	/**
	 * @return the type of the contact
	 */
	BCnContactType getContactType();

	/**
	 * @return the state of the contact
	 */
	BCnContactState getContactState();

	/**
	 * @return the date and start time of the contact
	 */
	Date getContactStartDate();

	/**
	 * @return the date and end time of the contact
	 */
	Date getContactEndDate();

	/**
	 * @return id and name of responsible user
	 */
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/* Field modification permissions */

	/**
	 * Indicates whether contact target type can be modified or not
	 * 
	 * @return permission level for the contact target type modification
	 */
	BCnPermissionLevel getContactTargetTypeModificationPermissionLevel();

	/**
	 * Indicates whether contact target (dealer or customer) can be modified or not
	 * 
	 * @return permission level for the contact target (dealer or customer) modification
	 */
	BCnPermissionLevel getContactTargetModificationPermissionLevel();

	/**
	 * Indicates whether contact state can be modified or not
	 * 
	 * @return permission level for the contact state modification
	 */
	BCnPermissionLevel getContactStateModificationPermissionLevel();

}

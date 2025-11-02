package com.bcpraha.prj.psafs.bl.facade.to.contact;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;

/**
 * <p>
 * Title: {@link BCiContactBrowseViewOTO}
 * </p>
 * <p>
 * Description: Contact browse view OTO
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
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiContactBrowseViewOTO extends BCiBaseDataListOTO<BCiContactItemOTO> {

	/**
	 * @return number of page where the record was found
	 */
	Integer getPage();

	/* Action permissions */

	/**
	 * Indicates whether a new contact can be created or not
	 *
	 * @return permission level for the contact creation
	 */
	BCnPermissionLevel getContactCreationPermissionLevel();

	/**
	 * Indicates whether the global modification will be enabled or not
	 *
	 * @return permission level for global modification
	 */
	BCnPermissionLevel getContactsModificationPermissionLevel();

	/**
	 * Indicates whether a contact list can be exported
	 *
	 * @return permission level for the contact list export
	 */
	BCnPermissionLevel getContactListExportPermissionLevel();

}

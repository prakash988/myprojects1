package com.bcpraha.prj.psafs.bl.facade.to.contact;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiContactModificationResultOTO}
 * </p>
 * <p>
 * Description: Contact modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 3. 2. 2016 9:29:10
 * @version $Rev$
 */
@PlTO
public interface BCiContactModificationResultOTO extends BCiOutputDataObject {

	/**
	 * Gets list of all contact participants (selected dealer persons)
	 * 
	 * @return list of all contact participants (selected dealer persons)
	 */
	List<BCcDataId> getNewContactParticipantIdList();

	/**
	 * Gets list of contact protocols
	 * 
	 * @return the list of contact protocols
	 */
	List<BCcDataId> getNewContactProtocolIdList();

	/**
	 * Gets list of contact documents
	 * 
	 * @return the list of contact documents
	 */
	List<BCcDataId> getNewContactDocumentIdList();

	/* Action securities */

	/**
	 * @return the permission level
	 */
	BCnPermissionLevel getCopyAndLinkContactDataWithOtherMandantPermissionLevel();

}

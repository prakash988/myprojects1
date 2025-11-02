package com.bcpraha.prj.psafs.bl.facade.to.common;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiOtherMandantDataLinkOTO}
 * </p>
 * <p>
 * Description: Other mandant data link OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.9.2013 14:07:31
 * @version $Rev$
 */
@PlTO
public interface BCiOtherMandantDataLinkOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject {

	/**
	 * @return permission level for the data link
	 */
	BCnPermissionLevel getDataLinkPermissionLevel();

	/**
	 * @return identifier of the linked data or <code>null</code> if the link is not enabled
	 */
	BCcDataId getLinkedDataId();

	/**
	 * @return short information about the linked data (e.g. name of the customer, dealer ...)
	 */
	String getLinkedDataLabel();

	/**
	 * @return information about the linked data
	 */
	@Valid
	T getLinkedData();

	/**
	 * @return mandant context of the linked data or <code>null</code> if the link is not enabled
	 */
	BCnMandant getMandant();

	/**
	 * @return the code of user/mandant context of the linked data or <code>null</code> if the link is not enabled
	 */
	String getUserContextCode();

	/**
	 * @return indicates whether user is already logged in the mandant context
	 */
	boolean isUserLogged();

}

package com.bcpraha.prj.psafs.bl.facade.to.common;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiOtherMandantDataLinksOTO}
 * </p>
 * <p>
 * Description: Other mandant data links OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 10.10.2018 15:16:31
 * @version $Rev$
 */
@PlTO
public interface BCiOtherMandantDataLinksOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject {

	/**
	 * @return permission level for the data link
	 */
	@NotNull
	BCnPermissionLevel getDataLinkPermissionLevel();

	/**
	 * Gets the
	 * @return the list of other mandant data links
	 */
	@Valid
	@NotNull
	List<BCiOtherMandantDataLinkOTO<T>> getOtherMandantDataLinkList();

}

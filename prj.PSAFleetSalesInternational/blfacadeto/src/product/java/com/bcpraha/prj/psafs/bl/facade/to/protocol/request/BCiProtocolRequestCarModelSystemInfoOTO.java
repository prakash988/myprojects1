package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelSystemInfoOTO}
 * </p>
 * <p>
 * Description: The protocol request car model system info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.12.2020 23:11
 */
@PlTO
public interface BCiProtocolRequestCarModelSystemInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the list of informative messages
	 */
	List<String> getInfoMessageList();

	/**
	 * @return the solution for the conflict
	 */
	BCnProtocolRequestCarModelConflictSolutionType getConflictSolutionType();

	/**
	 * @return the list of "conflict" messages
	 */
	List<String> getConflictMessageList();

	/**
	 * @return the permission level for "conflict solution type" attribute
	 */
	BCnPermissionLevel getConflictSolutionTypePermissionLevel();

	/**
	 * @return the "system info" warning flag
	 */
	boolean isSystemInfoWarning();

}

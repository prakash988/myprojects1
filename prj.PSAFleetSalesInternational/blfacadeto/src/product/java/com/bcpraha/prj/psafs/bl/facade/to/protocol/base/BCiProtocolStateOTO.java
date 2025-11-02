package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>Title: {@link BCiProtocolStateOTO}</p>
 * <p>Description: Protocol state OTO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 10. 2020 17:34:12
 */
@PlTO
public interface BCiProtocolStateOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol state
	 */
	@NotNull
	BCnProtocolState getProtocolState();

	/**
	 * @return the list of available responsible user groups
	 */
	@NotNull
	List<BCnProtocolResponsibleUserGroup> getAvailableResponsibleUserGroupList();

	/**
	 * @return the default responsible user group; can be <code>null</code>
	 */
	BCnProtocolResponsibleUserGroup getDefaultResponsibleUserGroup();

	/**
	 * Indicates whether protocol state is highlighted
	 *
	 * @return <code>true</code> if the protocol state is highlighted; otherwise <code>false</code>
	 */
	boolean isHighlighted();

}

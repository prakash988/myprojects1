package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnSystemMessageType;

/**
 * <p>Title: {@link BCiSystemMessageOTO}</p>
 * <p>Description: System message OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 16. 4. 2014 13:48:50
 */
@PlTO
public interface BCiSystemMessageOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the system message
	 */
	BCcDataId getSystemMessageId();

	/**
	 * @return the code of the system message
	 */
	String getSystemMessageCode();

	/**
	 * @return the system message type
	 */
	BCnSystemMessageType getSystemMessageType();

}

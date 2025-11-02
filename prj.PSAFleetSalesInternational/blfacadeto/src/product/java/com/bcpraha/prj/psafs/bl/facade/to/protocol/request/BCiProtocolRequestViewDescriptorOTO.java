package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestViewDescriptorOTO}
 * </p>
 * <p>
 * Description: The protocol request view descriptor OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.11.2020 17:56
 */
@PlTO
public interface BCiProtocolRequestViewDescriptorOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of protocol request
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return the protocol request identification
	 */
	String getProtocolRequestIdent();

	/**
	 * @return the view title
	 */
	String getTitle();

	/**
	 * @return protocol request type
	 */
	BCnProtocolRequestType getProtocolRequestType();

}

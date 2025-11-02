package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCreationResultOTO}
 * </p>
 * <p>
 * Description: Protocol request creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.02.2021 12:03
 */
@PlTO
public interface BCiProtocolRequestCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isValidSinceNeeded();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return view descriptor for new request
	 */
	@ValidTO
	BCiProtocolRequestViewDescriptorOTO getProtocolRequestViewDescriptor();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelTransactionResultOTO}
 * </p>
 * <p>
 * Description: The protocol car model transaction result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21.10.2020 21:34
 */
@PlTO
public interface BCiProtocolCarModelTransactionResultOTO extends BCiOutputDataObject {

	/**
	 * @return message
	 */
	@Valid
	BCiMessageOTO getMessage();

}

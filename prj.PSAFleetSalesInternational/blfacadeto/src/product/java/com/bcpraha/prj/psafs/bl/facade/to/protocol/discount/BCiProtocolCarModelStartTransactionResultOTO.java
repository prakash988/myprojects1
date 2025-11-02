package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelStartTransactionResultOTO}
 * </p>
 * <p>
 * Description: The result for the start transaction operation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 08.11.2020 20:51
 */
@PlTO
public interface BCiProtocolCarModelStartTransactionResultOTO extends BCiStartTransactionResultOTO {

	/**
	 * @return the information data for the current protocol car model modification
	 */
	@Nullable(false)
	@Valid
	BCiProtocolCarModelModificationInfoOTO getProtocolCarModelModificationInfo();

}

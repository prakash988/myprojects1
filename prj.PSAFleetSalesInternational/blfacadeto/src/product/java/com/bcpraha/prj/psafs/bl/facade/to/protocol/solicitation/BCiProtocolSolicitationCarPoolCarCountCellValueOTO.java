package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarPoolCarCountCellValueOTO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.09.2023 9:44
 */
@PlTO
public interface BCiProtocolSolicitationCarPoolCarCountCellValueOTO extends BCiIntegerCellValueOTO {

	/**
	 * @return is same as compared value
	 */
	boolean isHighlighted();

}

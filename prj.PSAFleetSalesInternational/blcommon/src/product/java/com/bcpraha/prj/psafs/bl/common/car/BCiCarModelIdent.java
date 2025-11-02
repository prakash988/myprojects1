package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCarModelIdent}
 * </p>
 * <p>
 * Description: Car model ident
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.11.2020 13:57
 */
public interface BCiCarModelIdent {

	/**
	 * @return the carModelId
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the carModelTransactionId
	 */
	BCcDataId getCarModelTransactionId();
}

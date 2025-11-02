package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingValidityKeyValueOTO}
 * </p>
 * <p>
 * Description: Key value with validity period
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 9:57
 */
@PlTO
public interface BCiProtocolAccountingValidityKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolMassModificationProtocolBrowseViewOTO}
 * </p>
 * <p>
 * Description: Available protocol mass modification protocol browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 13:03
 */
@PlTO
public interface BCiAvailableProtocolMassModificationProtocolBrowseViewOTO
		extends BCiBaseDataListOTO<BCiAvailableProtocolMassModificationProtocolItemOTO> {

	/**
	 * @return transaction id
	 */
	@NotNull
	BCcDataId getTransactionId();

}

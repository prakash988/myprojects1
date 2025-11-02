package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionImportDataITO}
 * </p>
 * <p>
 * Description: Protocol accounting definition import data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2023 14:30
 */
public interface BCiProtocolAccountingDefinitionImportDataITO extends BCiInputDataObject {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return item list
	 */
	List<BCiProtocolAccountingDefinitionImportItemITO> getImportItemList();

}

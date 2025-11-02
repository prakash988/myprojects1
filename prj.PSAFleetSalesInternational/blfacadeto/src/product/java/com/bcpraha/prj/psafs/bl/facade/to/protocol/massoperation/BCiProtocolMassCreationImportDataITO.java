package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationImportDataITO}
 * </p>
 * <p>
 * Description: Protocol mass creation import data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 10:37
 */
public interface BCiProtocolMassCreationImportDataITO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return import item list
	 */
	List<BCiProtocolCreationImportItemITO> getImportItemList();

}

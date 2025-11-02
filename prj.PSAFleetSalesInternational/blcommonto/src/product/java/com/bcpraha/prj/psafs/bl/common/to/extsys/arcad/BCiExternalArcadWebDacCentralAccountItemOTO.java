package com.bcpraha.prj.psafs.bl.common.to.extsys.arcad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalArcadWebDacCentralAccountItemOTO}
 * </p>
 * <p>
 * Description: external arcad webdac central account item oto
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 16.07.2024 14:39
 */
@BlTO
public interface BCiExternalArcadWebDacCentralAccountItemOTO extends BCiOutputDataObject {

	/**
	 * @return arcad web dac reference id
	 */
	BCcDataId getArcadWebDacReferenceId();

	/**
	 * @return central account id
	 */
	BCcDataId getCentralAccountId();

	/**
	 * @return web dac number
	 */
	String getWebDacNumber();

}

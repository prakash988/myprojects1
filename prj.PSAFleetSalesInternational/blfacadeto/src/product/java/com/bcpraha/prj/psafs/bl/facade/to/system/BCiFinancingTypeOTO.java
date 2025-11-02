package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancingTypeOTO}
 * </p>
 * <p>
 * Description: The financing type OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 21. 3. 2014 13:15:56
 * @version $Rev$
 */
@PlTO
public interface BCiFinancingTypeOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return <code>true</code> if the financing type is "cash"
	 */
	boolean isCash();

	/**
	 * @return <code>true</code> if the financing type is leasing
	 */
	boolean isLeasing();

}

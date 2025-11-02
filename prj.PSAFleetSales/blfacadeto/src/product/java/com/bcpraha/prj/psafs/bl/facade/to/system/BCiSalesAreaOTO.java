package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSalesAreaOTO}
 * </p>
 * <p>
 * Description: Sales area OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 20. 2. 2014 21:12:16
 * @version $Rev$
 */
@PlTO
public interface BCiSalesAreaOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return The id of the responsible "KAM" user for the sales area
	 */
	BCcDataId getResponsibleKamUserId();

	/**
	 * @return The name of the responsible "KAM" user for the sales area
	 */
	String getResponsibleKamUserName();

	/**
	 * @return The id of the responsible "B2B Small fleet" user for the sales area
	 */
	BCcDataId getResponsibleB2bUserId();

	/**
	 * @return The name of the responsible "B2B Small fleet" user for the sales area
	 */
	String getResponsibleB2bUserName();

}

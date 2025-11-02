package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;

/**
 * <p>
 * Title: {@link BCiSalesAreaAssigmentOTO}
 * </p>
 * <p>
 * Description: Sales area assigment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2020 9:45
 */
@PlTO
public interface BCiSalesAreaAssigmentOTO extends BCiAreaAssigmentOTO {

	/**
	 * @return sales area type
	 */
	BCnSalesAreaType getSalesAreaType();

}

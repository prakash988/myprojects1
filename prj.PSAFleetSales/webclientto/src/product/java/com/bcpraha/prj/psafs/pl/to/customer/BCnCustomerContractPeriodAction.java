package com.bcpraha.prj.psafs.pl.to.customer;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnCustomerContractPeriodAction}
 * </p>
 * <p>
 * Description: List of the states for contract periods
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @date 29. 4. 2015 13:38:02
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerContractPeriodAction {
	READ, SPLIT, EDITED
}

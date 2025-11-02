package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountCellValueOTO}
 * </p>
 * <p>
 * Description: Discount Cell Value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 23.05.2024 14:13
 */
@PlTO
public interface BCiProtocolMassModificationCarModelDiscountCellValueOTO extends BCiBigDecimalCellValueOTO {

	/**
	 * @return whether the field is mandatory
	 */
	boolean isMandatory();

}

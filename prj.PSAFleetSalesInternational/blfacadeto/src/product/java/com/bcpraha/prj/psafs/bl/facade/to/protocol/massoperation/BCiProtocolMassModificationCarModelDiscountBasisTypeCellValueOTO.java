package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO}
 * </p>
 * <p>
 * Description: Discount Basis Type Cell Value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 23.05.2024 14:22
 */
@PlTO
public interface BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO
		extends BCiCellValueOTO<BCnProtocolMassModificationCarModelDiscountBasisType> {

	/**
	 * @return collection of available values
	 */
	@NotNull
	List<BCnProtocolMassModificationCarModelDiscountBasisType> getAvailableValueList();

}

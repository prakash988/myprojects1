package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO}
 * </p>
 * <p>
 * Description: Car Model Update Rule Cell Value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 23.05.2024 14:25
 */
@PlTO
public interface BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO extends BCiCellValueOTO<BCnProtocolMassModificationCarModelUpdateRule> {

	/**
	 * @return collection of available values
	 */
	@NotNull
	List<BCnProtocolMassModificationCarModelUpdateRule> getAvailableValueList();

}

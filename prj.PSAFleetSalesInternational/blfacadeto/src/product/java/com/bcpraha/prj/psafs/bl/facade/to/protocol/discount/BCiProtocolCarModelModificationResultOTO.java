package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: The protocol car model modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 10. 2020 18:12:32
 */
@PlTO
public interface BCiProtocolCarModelModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return profitability study data
	 */
	@Valid
	BCiProfitabilityStudyDataOTO getProfitabilityStudyData();

	/**
	 * @return the "current" for the protocol car model browse view  If the current item was not changed, the method returns <code>null</code>
	 */
	@Valid
	BCiProtocolCarModelItemOTO getCurrentProtocolCarModelItem();

	/**
	 * @return message
	 */
	@Valid
	BCiMessageOTO getMessage();

}

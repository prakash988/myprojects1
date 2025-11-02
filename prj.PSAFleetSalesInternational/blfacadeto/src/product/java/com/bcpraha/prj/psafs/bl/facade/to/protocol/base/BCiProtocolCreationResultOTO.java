package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolCreationResultOTO}
 * </p>
 * <p>
 * Description: The protocol creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.10.2020 10:27
 */
@PlTO
public interface BCiProtocolCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of just created protocol
	 */
	BCcDataId getProtocolId();

	/**
	 * @return the identifier of the transaction for protocol car model (discount) modification. NOT NULL for {@link BCnProtocolModificationStep#PROTOCOL_DISCOUNT_MODIFICATION}
	 */
	BCcDataId getTransactionId();

	/**
	 * @return information about the next step
	 */
	BCnProtocolModificationStep getNextStep();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBusinessRuleMessageOTO;

/**
 * <p>
 * Title: {@link BCiProtocolModificationResultOTO}
 * </p>
 * <p>
 * Description: The protocol modification result OTO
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
public interface BCiProtocolModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the transaction for protocol car model (discount) modification. NOT NULL for {@link BCnProtocolModificationStep#PROTOCOL_DISCOUNT_MODIFICATION}
	 */
	BCcDataId getTransactionId();

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return information about the next step
	 */
	BCnProtocolModificationStep getNextStep();

	/**
	 * @return message list
	 */
	@Valid
	List<BCiMessageOTO> getMessageList();

	/**
	 * @return business rule message list
	 */
	@Valid
	List<BCiProtocolBusinessRuleMessageOTO> getBusinessRuleMessageList();

}

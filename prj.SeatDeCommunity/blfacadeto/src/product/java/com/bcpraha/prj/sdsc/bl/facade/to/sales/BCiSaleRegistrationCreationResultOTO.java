package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationCreationResultOTO}
 * </p>
 * <p>
 * Description: The sale registration creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24. 2. 2016 12:50:24
 */
@PlTO
public interface BCiSaleRegistrationCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is validation success
	 */
	boolean isSuccess();

	/**
	 * Gets a text of the message
	 *
	 * @return the text of the message
	 */
	List<String> getMessageList();

	/**
	 * @return sale registration
	 */
	@Valid
	BCiSaleRegistrationInfoOTO getSaleRegistration();

	/**
	 * @return <code>true</code> if the validation can be skipped
	 */
	boolean isPossibleSkipSaleRegistrationValidation();

	/**
	 * @return sale registration position
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getSaleRegistrationRecordPosition();
}

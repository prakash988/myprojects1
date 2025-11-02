package com.bcpraha.prj.sdsc.pl.exception.handler;

import java.util.Map;

import com.bcpraha.common.spring.web.exception.handler.BCcUserNotLoggedInExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;

/**
 * <p>
 * Title: {@link BCcSeatdescUserNotLoggedInExceptionHandler}
 * </p>
 * <p>
 * Description: Custom {@link BCxUserNotLoggedInException} exception handler.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 4.3.2013 21:53:49
 * @version $Rev: 467 $
 */
public class BCcSeatdescUserNotLoggedInExceptionHandler extends BCcUserNotLoggedInExceptionHandler {

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		Map<String, Object> modelMap = super.handleException(aException, aExceptionLogNumber);
		modelMap.put(BCsJsonSerializerConstants.IS_USER_NOT_LOGGED_IN, true);
		modelMap.put(BCsJsonSerializerConstants.RESPONSE_STATUS, 403);
		return modelMap;
	}

	
	
}

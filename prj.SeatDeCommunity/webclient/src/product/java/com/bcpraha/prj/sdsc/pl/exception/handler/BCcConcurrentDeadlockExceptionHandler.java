package com.bcpraha.prj.sdsc.pl.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.hibernate.exception.LockAcquisitionException;
import org.springframework.dao.CannotAcquireLockException;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.spring.web.exception.handler.BCcAbstractExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;

/**
 * <p>
 * Title: {@link BCcConcurrentDeadlockExceptionHandler}
 * </p>
 * <p>
 * Description: Concurrent deadlock exception handler implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 14. 2. 2014 14:06:29
 * @version $Rev$
 */
public class BCcConcurrentDeadlockExceptionHandler extends BCcAbstractExceptionHandler {

	@Override
	public Map<String, Object> handleException(Exception aException, String aExceptionLogNumber) {
		Map<String, Object> modelMap = new HashMap<>();
		initializeExceptionModel(modelMap, aExceptionLogNumber, BCnMessageType.ERROR);
		modelMap.put(BCsJsonSerializerConstants.RESPONSE_MSG, "DEADLOCK"/*
																																		 * BCsLocalizator.getText(
																																		 * BCrgSDRPBundle
																																		 * .COMMON_EXC_DEADLOCK_TEXT)
																																		 */);
		return modelMap;
	}

	@Override
	public Boolean matches(Exception aException) {
		return (aException instanceof CannotAcquireLockException) || (aException instanceof LockAcquisitionException);
	}

}

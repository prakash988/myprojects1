package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisor;

/**
 * <p>
 * Title: {@link BCiCommonConcurrencyAdvisor}
 * </p>
 * <p>
 * Description: Default concurrency advisor marker interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 10. 2. 2014 14:02:46
 * @version $Rev$
 */
public interface BCiCommonConcurrencyAdvisor extends BCiCommonAdvisor {

	/**
	 * @param aCommand a command to execute
	 * @param <T> type of the command
	 * @return result
	 */
	<T> T executeAdvisedWrapped(BCiCommonAdvisedCommand<T> aCommand);

}

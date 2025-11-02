package com.bcpraha.prj.psafs.bl.facade.news;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiNewsTestParameter}
 * </p>
 * <p>
 * Description: News test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev$
 */
public interface BCiNewsTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiNewsExpectedExceptions> {

	/**
	 * Gets expected number of news
	 * 
	 * @return expected number of news
	 */
	Integer getExpectedNewsCount();

	/**
	 * Gets the "news" identifier
	 * 
	 * @return "news" identifier
	 */
	BCcDataId getNewsId();
}

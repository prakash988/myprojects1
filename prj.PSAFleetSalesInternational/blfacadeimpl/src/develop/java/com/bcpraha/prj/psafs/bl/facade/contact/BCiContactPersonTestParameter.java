package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiContactPersonTestParameter}
 * </p>
 * <p>
 * Description: Contact person test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 16. 12. 2013 14:20:20
 * @version $Rev$
 *
 */
public interface BCiContactPersonTestParameter  extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets identifier of the dealer's person
	 * 
	 * @return identifier of the dealer's person
	 */
	BCcDataId getContactPersonId();
}

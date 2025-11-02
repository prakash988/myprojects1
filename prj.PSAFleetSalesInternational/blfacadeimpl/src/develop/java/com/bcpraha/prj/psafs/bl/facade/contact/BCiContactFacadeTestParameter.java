package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiContactFacadeTestParameter}
 * </p>
 * <p>
 * Description: Contact facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 16. 12. 2013 14:19:54
 * @version $Rev$
 */
public interface BCiContactFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return contact test parameter
	 */
	BCiContactTestParameter getContactTestParameter();

	/**
	 * @return contact person test parameter
	 */
	BCiContactPersonTestParameter getContactPersonTestParameter();
}

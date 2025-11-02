package com.bcpraha.prj.sdsc.pl.system;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCsSystemHelper}
 * </p>
 * <p>
 * Description: Helper for system
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 16.5.2013 14:50:49
 * @version $Rev$
 */

@Component
public class BCsSystemHelper implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Autowired
	private BCiSystemFacade systemFacade;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

}

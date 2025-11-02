package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;

/**
 * <p>
 * Title: {@link BCiAdministrationConsoleITO}
 * </p>
 * <p>
 * Description: Administration console ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:30
 */
@PlTO
public interface BCiAdministrationConsoleITO extends BCiInputDataObject {

	/**
	 * @return action list
	 */
	@Valid
	List<BCnAdministrationConsoleAction> getActionList();

}

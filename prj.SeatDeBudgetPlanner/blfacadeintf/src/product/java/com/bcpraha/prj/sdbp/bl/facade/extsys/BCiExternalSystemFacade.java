package com.bcpraha.prj.sdbp.bl.facade.extsys;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

/**
 * <p>
 * Title: {@link BCiExternalSystemFacade}
 * </p>
 * <p>
 * Description: The external system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 9:25 AM
 */
@Validated
public interface BCiExternalSystemFacade {

	/**
	 * Creates an asynchronous DWH import task
	 *
	 * @return process ID
	 */
	@NotNull
	String getImportExternalDwhDataAsyncProcess();

	/**
	 * Imports external dwh data
	 */
	void importExternalDwhData();
}

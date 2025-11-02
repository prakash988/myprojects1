package com.bcpraha.prj.hdsm.bl.common.async;

import java.util.Date;

import com.bcpraha.common.util.async.BCiProcessContext;
import com.bcpraha.prj.hdsm.bl.common.system.BCnProcessType;

/**
 * <p>
 * Title: {@link BCiHdsmProcessContext}
 * </p>
 * <p>
 * Description: Process context holder for SDP scope
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar, Stefan Felber
 * @date 3.6.2013 8:59:39, 09.04.2019 13:35:31
 * @version $Rev$
 */
public interface BCiHdsmProcessContext extends BCiProcessContext {

	/**
	 * @return start date of the process
	 */
	Date getStartDate();

	/**
	 * @param aStartDate start date of the process
	 */
	void setStartDate(Date aStartDate);

	/**
	 * @return role name
	 */
	String getRoleName();

	/**
	 * @param aRoleName role name
	 */
	void setRoleName(String aRoleName);

	/**
	 * @return role identifier
	 */
	String getIdRole();

	/**
	 * @param aIdRole role identifier
	 */
	void setIdRole(String aIdRole);

	/**
	 * @return <code>true</code> if the process should be visible in the process manager,
	 *         <code>false</code> otherwise.
	 */
	Boolean getIsVisibleInManager();

	/**
	 * @param aIsVisibleInManager <code>true</code> if the process should be visible in the process
	 *        manager, <code>false</code> otherwise.
	 */
	void setIsVisibleInManager(Boolean aIsVisibleInManager);

	/**
	 * @return user identifier who interrupted the process
	 */
	Long getIdUserInterrupt();

	/**
	 * @param aIdUserInterrupt user identifier who interrupted the process
	 */
	void setIdUserInterrupt(Long aIdUserInterrupt);

	/**
	 * @return process type (e.g. Data Import, Lw Planer evaluation, etc.)
	 */
	BCnProcessType getProcessType();

	/**
	 * @param aProcessType process type (e.g. Data Import, Lw Planer evaluation, etc.)
	 */
	void setProcessType(BCnProcessType aProcessType);

}

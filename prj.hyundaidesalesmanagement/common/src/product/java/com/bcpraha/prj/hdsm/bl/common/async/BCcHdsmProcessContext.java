package com.bcpraha.prj.hdsm.bl.common.async;

import java.util.Date;

import com.bcpraha.common.util.async.BCcBasicProcessContext;
import com.bcpraha.prj.hdsm.bl.common.system.BCnProcessType;

/**
 * <p> Title: {@link BCcHdsmProcessContext} </p> <p> Description: Process context holder for SDP scope </p> <p> Copyright: Copyright (c) 2013
 * Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author martin.krcmar, Stefan Felber
 * @version $Rev$
 * @date 3.6.2013 8:59:55, 09.04.2019 13:35:31
 */
public class BCcHdsmProcessContext extends BCcBasicProcessContext implements BCiHdsmProcessContext {

	private Date startDate;

	private String roleName;

	private String idRole;

	private Boolean isVisibleInManager;

	private Long idUserInterrupt;

	private BCnProcessType processType;

	/**
	 * @param aProcessName process name
	 * @param aExecutorUserName executor name
	 * @param aStartDate start date
	 * @param aRoleName role name
	 * @param aIdRole role identifier
	 * @param aIsVisibleInManager <code>true</code> if the process should be visible in the process manager
	 * @param aProcessType process type (e.g. Data Import, LW Planer evaluation, etc.) - this might be null if the process is not visible in
	 * the process manager
	 */
	public BCcHdsmProcessContext(
			final String aProcessName,
			final String aExecutorUserName,
			final Date aStartDate,
			final String aRoleName,
			final String aIdRole,
			final Boolean aIsVisibleInManager,
			final BCnProcessType aProcessType) {

		super(aProcessName, aExecutorUserName);
		this.startDate = aStartDate;
		this.roleName = aRoleName;
		this.idRole = aIdRole;
		this.isVisibleInManager = aIsVisibleInManager;
		this.processType = aProcessType;
	}

	@Override
	public Date getStartDate() {
		return this.startDate;
	}

	@Override
	public void setStartDate(final Date aStartDate) {
		this.startDate = aStartDate;
	}

	@Override
	public String getRoleName() {
		return this.roleName;
	}

	@Override
	public void setRoleName(final String aRoleName) {
		this.roleName = aRoleName;
	}

	@Override
	public String getIdRole() {
		return this.idRole;
	}

	@Override
	public void setIdRole(final String aIdRole) {
		this.idRole = aIdRole;
	}

	@Override
	public Boolean getIsVisibleInManager() {
		return this.isVisibleInManager;
	}

	@Override
	public void setIsVisibleInManager(final Boolean aIsVisibleInManager) {
		this.isVisibleInManager = aIsVisibleInManager;
	}

	@Override
	public Long getIdUserInterrupt() {
		return idUserInterrupt;
	}

	@Override
	public void setIdUserInterrupt(Long aIdUserInterrupt) {
		this.idUserInterrupt = aIdUserInterrupt;
	}

	@Override
	public BCnProcessType getProcessType() {
		return this.processType;
	}

	@Override
	public void setProcessType(BCnProcessType aProcessType) {
		this.processType = aProcessType;
	}

}

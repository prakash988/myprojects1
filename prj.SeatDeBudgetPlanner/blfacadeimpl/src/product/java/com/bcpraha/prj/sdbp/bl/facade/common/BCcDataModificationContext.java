package com.bcpraha.prj.sdbp.bl.facade.common;

import java.util.Date;

import org.hibernate.LockMode;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcDataModificationContext}
 * </p>
 * <p>
 * Description: Data modification context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.05.2021 12:37
 */
public class BCcDataModificationContext {

	private final BCiDaoManager daoManager;
	private boolean isLoaded;
	private final BCiSessionUser sessionUser;

	private BCcUserEO currentUser = null;
	private Date currentDate = null;

	/**
	 * @param aSessionUser session user
	 * @param aDaoManager dao manager
	 */
	public BCcDataModificationContext(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager) {
		if (aSessionUser == null || aDaoManager == null) {
			throw new IllegalArgumentException("Invalid arguments");
		}

		daoManager = aDaoManager;
		sessionUser = aSessionUser;
		isLoaded = false;
	}

	/**
	 * @return the currentUser
	 */
	public BCcUserEO getCurrentUser() {
		loadModificationContext();
		return currentUser;
	}

	/**
	 * @return the currentDate
	 */
	public Date getCurrentDate() {
		loadModificationContext();
		return currentDate;
	}

	private synchronized void loadModificationContext() {
		if (isLoaded) {
			return;
		}
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserEO userEO = sessionUser.getUserId() != null ? systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE) : null;

		isLoaded = true;
		this.currentUser = userEO;
		this.currentDate = BCsDateTimeUtils.createCurrentDate();
	}

}

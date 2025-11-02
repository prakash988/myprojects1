package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.Date;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
public class BCcDataModificationContext implements BCiDataModificationContext {

	private final BCiDaoManager daoManager;
	private boolean isModificationUserLoaded;
	private final BCcDataId modificationUserId;

	private BCcUserEO modificationUser = null;
	private final Date modificationDate;

	/**
	 * @param aSessionUser session user
	 * @param aDaoManager dao manager
	 */
	public BCcDataModificationContext(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager) {
		this(aSessionUser == null ? null: aSessionUser.getUserId(), aDaoManager);
	}

	/**
	 * @param aUserId the identification of the user
	 * @param aDaoManager dao manager
	 */
	public BCcDataModificationContext(BCcDataId aUserId, BCiDaoManager aDaoManager) {
		if (aUserId == null || aDaoManager == null) {
			throw new IllegalArgumentException("Invalid arguments. User and DaoManager have to be specified!");
		}

		daoManager = aDaoManager;
		modificationUserId = aUserId;
		modificationDate = BCsDateTimeUtils.createCurrentDate();
		isModificationUserLoaded = false;
	}

	/**
	 * @return the modificationUser
	 */
	public BCcUserEO getModificationUser() {
		loadModificationUser();
		return modificationUser;
	}

	@Override
	public BCcDataId getModificationUserId() {
		return modificationUserId;
	}

	@Override
	public Date getModificationDate() {
		return modificationDate;
	}

	private synchronized void loadModificationUser() {
		if (isModificationUserLoaded) {
			return;
		}
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(modificationUserId, LockMode.NONE);

		isModificationUserLoaded = true;
		this.modificationUser = userEO;
	}

}

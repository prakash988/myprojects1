package com.bcpraha.prj.hdsm.dal.common;

import java.io.Serializable;

import org.hibernate.EmptyInterceptor;
import org.hibernate.type.Type;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcCommonInterceptor}
 * </p>
 * <p>
 * Description: Hibernate interceptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.8.2013 8:39:30
 */
public class BCcCommonInterceptor extends EmptyInterceptor {

	private BCiDaoManager daoManager;

	private BCiCurrentBenutzerProvider currentUserProvider;

	/**
	 * Constructs {@link BCcCommonInterceptor}
	 */
	public BCcCommonInterceptor() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see org.hibernate.EmptyInterceptor#findDirty(java.lang.Object, java.io.Serializable,
	 *    java.lang.Object[], java.lang.Object[], java.lang.String[], org.hibernate.type.Type[])
	 */
	@Override
	public int[] findDirty(
			Object aEntity,
			Serializable aId,
			Object[] aCurrentState,
			Object[] aPreviousState,
			String[] aPropertyNames,
			Type[] aTypes) {

		if ((aEntity instanceof BCcCommonPersistentEO)) {
			BCcCommonPersistentEO commonEO = (BCcCommonPersistentEO) aEntity;
			if (commonEO.isForceDirty()) {
				int[] indices = new int[aPropertyNames.length];
				for (int i = 0; i < indices.length; i++) {
					indices[i] = i;
				}
				return indices;
			}
		}
		return super.findDirty(aEntity, aId, aCurrentState, aPreviousState, aPropertyNames, aTypes);
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see org.hibernate.EmptyInterceptor#onFlushDirty(java.lang.Object, java.io.Serializable,
	 *    java.lang.Object[], java.lang.Object[], java.lang.String[], org.hibernate.type.Type[])
	 */
	@Override
	public boolean onFlushDirty(
			Object aEntity,
			Serializable aId,
			Object[] aCurrentState,
			Object[] aPreviousState,
			String[] aPropertyNames,
			Type[] aTypes) {

		if (aEntity instanceof BCcCommonPersistentEO) {
			BCcCommonPersistentEO locPersistentEO = (BCcCommonPersistentEO) aEntity;
			updateHistoryData(locPersistentEO, aCurrentState, aPropertyNames, false);
		}

		return super.onFlushDirty(aEntity, aId, aCurrentState, aPreviousState, aPropertyNames, aTypes);
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see org.hibernate.EmptyInterceptor#onSave(java.lang.Object, java.io.Serializable,
	 *    java.lang.Object[], java.lang.String[], org.hibernate.type.Type[])
	 */
	@Override
	public boolean onSave(Object aEntity, Serializable aId, Object[] aState, String[] aPropertyNames, Type[] aTypes) {

		if (aEntity instanceof BCcCommonPersistentEO) {
			BCcCommonPersistentEO locPersistentEO = (BCcCommonPersistentEO) aEntity;
			updateHistoryData(locPersistentEO, aState, aPropertyNames, true);
		}

		return super.onSave(aEntity, aId, aState, aPropertyNames, aTypes);
	}

	/**
	 * Updates history data
	 *
	 * @param aData Data
	 * @param aNewRecord Indicates whether it is new record or not
	 */
	private void updateHistoryData(BCcCommonPersistentEO aData, Object[] aNewState, String[] aPropertyNames, boolean aNewRecord) {

		Long idCurrentUser = getCurrentUserProvider().getCurrentIdBenutzer();

		if (idCurrentUser == null) {
			/* Only for case of logging process */
			return;
		}

		if (aNewRecord || !BCsObjectUtils.objectsEqual(idCurrentUser, aData.getChangeUserId())) {

			/* HPTASK ladislav.nagy 06.05.2019 6:56  4LN - Ensure that the Benutzer admin has a same ID in all databases and use it below. */
			if (idCurrentUser == null) {
				// this can happen if new user has to be created in the database before real user really logs in
				idCurrentUser = null; // 74L;    --- use ID of Benutzer Admin here
			}

			// Timestamp currentDate = new Timestamp(System.currentTimeMillis());
			// Date currentDate = Calendar.getInstance().getTime();

			BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
			BCcBenutzerEO userEO = benutzerDAO.getBenutzer(idCurrentUser);

			if (aNewRecord) {
				aData.setCreateUser(userEO);
				int index = findPropertyIndex(aPropertyNames, BCcgEOMetadata.BENUTZER_EO.CREATE_USER);
				aNewState[index] = userEO;

				/* LPTASK ladislav.nagy 06.05.2019 7:10  4LN - perhaps set also time here even if it is overwritten by triggers. */
				// Time is set by the triggers
				// aData.setCreateDate(currentDate);
				// index = findPropertyIndex(aPropertyNames, BCcgEOMetadata.USER_EO.CREATE_DATE);
				// aNewState[index] = currentDate;
			}
			aData.setChangeUser(userEO);
			int index = findPropertyIndex(aPropertyNames, BCcgEOMetadata.BENUTZER_EO.CHANGE_USER);
			aNewState[index] = userEO;

			// Time is set by the triggers
			// aData.setChangeDate(currentDate);
			// index = findPropertyIndex(aPropertyNames, BCcgEOMetadata.USER_EO.CHANGE_DATE);
			// aNewState[index] = currentDate;

		}
	}

	/**
	 * Finds index of the property
	 *
	 * @param aPropertyNames Array of property names
	 * @param aPropertyName Name of the property
	 * @return index of the property
	 */
	private int findPropertyIndex(String[] aPropertyNames, String aPropertyName) {
		for (int i = 0; i < aPropertyNames.length; i++) {
			if (aPropertyNames[i].equals(aPropertyName)) {
				return i;
			}
		}

		throw new IllegalStateException("Property [" + aPropertyName + "] was not found!");
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	private BCiDaoManager getDaoManager() {
		if (daoManager == null) {
			daoManager = BCsApplicationContext.getApplicationContext().getBean(BCiDaoManager.class);
		}
		return daoManager;
	}

	/**
	 * @return the current user provider
	 */
	private BCiCurrentBenutzerProvider getCurrentUserProvider() {
		if (currentUserProvider == null) {
			currentUserProvider = BCsApplicationContext.getApplicationContext().getBean(BCiCurrentBenutzerProvider.class);
		}
		return currentUserProvider;
	}

	/**
	 * Serial version UID
	 */
	private static final long serialVersionUID = 1L;

}

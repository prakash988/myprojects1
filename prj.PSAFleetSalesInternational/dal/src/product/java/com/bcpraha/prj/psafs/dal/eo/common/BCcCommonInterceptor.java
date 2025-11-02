package com.bcpraha.prj.psafs.dal.eo.common;

import java.io.Serializable;

import org.hibernate.EmptyInterceptor;
import org.hibernate.type.Type;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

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
public class BCcCommonInterceptor extends EmptyInterceptor implements ApplicationContextAware {

	private ApplicationContext applicationContext;
	private BCiCurrentUserProvider currentUserProvider;

	/**
	 * Constructs {@link BCcCommonInterceptor}
	 */
	public BCcCommonInterceptor() {
	}

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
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
		BCcDataId currentUserId = getCurrentUserProvider().getCurrentUserId();

		if (currentUserId == null) {
			/* Only for case of logging process */
			return;
		}

		if (aNewRecord || !BCsObjectUtils.objectsEqual(currentUserId, aData.getChangeUserId())) {

			if (aNewRecord) {
				aData.setCreateUserId(currentUserId);
				int index = findPropertyIndex(aPropertyNames, BCcgEntityMetadata.USER_EO.CREATE_USER_ID);
				aNewState[index] = currentUserId;
			}

			aData.setChangeUserId(currentUserId);
			int index = findPropertyIndex(aPropertyNames, BCcgEntityMetadata.USER_EO.CHANGE_USER_ID);
			aNewState[index] = currentUserId;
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
	 * @return the current user provider
	 */
	private BCiCurrentUserProvider getCurrentUserProvider() {
		if (currentUserProvider == null) {
			currentUserProvider = applicationContext.getBean(BCiCurrentUserProvider.class);
		}
		return currentUserProvider;
	}

	/**
	 * Serial version UID
	 */
	private static final long serialVersionUID = 1L;

}

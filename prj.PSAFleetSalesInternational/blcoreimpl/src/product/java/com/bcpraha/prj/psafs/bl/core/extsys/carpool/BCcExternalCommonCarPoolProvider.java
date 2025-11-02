package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcExternalCommonCarPoolProvider}
 * </p>
 * <p>
 * Description: The external common car pool provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.10.2023 14:13
 */
public abstract class BCcExternalCommonCarPoolProvider implements BCiExternalSpecificCarPoolProvider {

	@Autowired
	private BCiDaoManager daoManager;

	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected final BCiExternalCarPoolResult createExternalCarPoolResult(Throwable aException) {
		return new BCcExternalCarPoolResult(false, aException, null);
	}

	protected final BCiExternalCarPoolResult createExternalCarPoolResult(List<BCiExternalCarPoolData> carPoolDataList) {
		return new BCcExternalCarPoolResult(true, null, carPoolDataList);
	}

	private static final class BCcExternalCarPoolResult implements BCiExternalCarPoolResult {

		private final boolean isSuccess;
		private final Throwable exception;
		private final List<BCiExternalCarPoolData> carPoolDataList;

		private BCcExternalCarPoolResult(
				boolean aIsSuccess,
				Throwable aException,
				List<BCiExternalCarPoolData> aCarPoolDataList) {
			isSuccess = aIsSuccess;
			exception = aException;
			carPoolDataList = aCarPoolDataList;
		}

		@Override
		public boolean isSuccess() {
			return isSuccess;
		}

		@Override
		public Throwable getException() {
			return exception;
		}

		@Override
		public List<BCiExternalCarPoolData> getCarPoolDataList() {
			return carPoolDataList;
		}
	}

}

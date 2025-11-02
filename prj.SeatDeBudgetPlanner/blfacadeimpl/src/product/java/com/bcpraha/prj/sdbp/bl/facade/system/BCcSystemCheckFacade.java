package com.bcpraha.prj.sdbp.bl.facade.system;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.core.system.BCiApplicationConfigurationProvider;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCcgdSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCiSystemCheckItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckState;
import com.bcpraha.prj.sdbp.bl.facade.to.system.BCnSystemCheckType;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcSystemCheckFacade}
 * </p>
 * <p>
 * Description: System check facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 17.7.2022 22:02:25
 */
@Service
public class BCcSystemCheckFacade extends BCcCommonFacade implements BCiSystemCheckFacade {

	@Autowired
	private BCcSystemCheckTOHelper systemCheckTOHelper;

	@Autowired
	private BCiApplicationConfigurationProvider applicationConfigurationProvider;

	@Override
	public List<BCiSystemCheckItemOTO> getSystemCheckItemList(Set<BCnSystemCheckType> aPreferredSystemCheckTypeSet) {

		List<BCiSystemCheckItemOTO> systemCheckItemList = new ArrayList<>();
		Map<BCnSystemCheckType, BCnSystemCheckState> systemCheckStateMap = new HashMap<>();

		/* The types have to be resolved in the particular order */
		for (BCnSystemCheckType systemCheckType : BCnSystemCheckType.values()) {
			if (aPreferredSystemCheckTypeSet != null && !aPreferredSystemCheckTypeSet.contains(systemCheckType)) {
				continue;
			}

			switch (systemCheckType) {
			case DB_CONNECTION_CHECK:
				BCiSystemCheckItemOTO databaseConnectionCheckItemOTO = resolveDatabaseConnectionCheck(systemCheckStateMap);
				systemCheckItemList.add(databaseConnectionCheckItemOTO);
				break;
			case DB_VERSION:
				BCiSystemCheckItemOTO databaseVersionItemOTO = resolveDatabaseVersion(systemCheckStateMap);
				systemCheckItemList.add(databaseVersionItemOTO);
				break;
			case DB_PERFORMANCE:
				BCiSystemCheckItemOTO databasePerformanceItemOTO = resolveDatabasePerformance(systemCheckStateMap);
				systemCheckItemList.add(databasePerformanceItemOTO);
				break;
			case GROUP_DMS_ALIVE:
				BCiSystemCheckItemOTO groupDmsAliveItemOTO = resolveGroupDmsAlive(systemCheckStateMap);
				systemCheckItemList.add(groupDmsAliveItemOTO);
				break;
			case LOGS_FREE_SPACE:
				/* The server logs and free space */
				BCiSystemCheckItemOTO logFreeSpaceItemOTO = resolveLogFreeSpace(systemCheckStateMap);
				systemCheckItemList.add(logFreeSpaceItemOTO);
				break;
			default:
				throw new IllegalStateException("Unknown system check type: " + systemCheckType);
			}
		}

		return systemCheckItemList;
	}

	/**
	 * Resolves {@link BCnSystemCheckType#DB_CONNECTION_CHECK}
	 *
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check information
	 */
	private BCiSystemCheckItemOTO resolveDatabaseConnectionCheck(Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnSystemCheckState state;
		try {
			getTransactionalConcurrencyMediator().execute(
					systemDAO::getCurrentDatabaseSchemaVersion,
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"");
			state = BCnSystemCheckState.OK;
		}
		catch (Throwable ex) {
			state = BCnSystemCheckState.ERROR;
		}

		BCiSystemCheckItemOTO systemCheckItemOTO = createSystemCheckItem(
				BCnSystemCheckType.DB_CONNECTION_CHECK,
				state,
				null,
				null,
				aSystemCheckStateMap);
		return systemCheckItemOTO;
	}

	/**
	 * Resolves {@link BCnSystemCheckType#DB_VERSION}
	 *
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check information
	 */
	private BCiSystemCheckItemOTO resolveDatabaseVersion(Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnSystemCheckState state;
		String value;

		BCnSystemCheckState dbConnectionState = aSystemCheckStateMap.get(BCnSystemCheckType.DB_CONNECTION_CHECK);
		if (BCnSystemCheckState.OK.equals(dbConnectionState)) {
			try {
				value = getTransactionalConcurrencyMediator().execute(
						systemDAO::getCurrentDatabaseSchemaVersion,
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"");
				state = BCnSystemCheckState.OK;
			}
			catch (Throwable ex) {
				getLog().error("Database version analysis failed!", ex);

				state = BCnSystemCheckState.ERROR;
				value = null;
			}
		}
		else {
			state = BCnSystemCheckState.SKIPPED;
			value = null;
		}

		BCiSystemCheckItemOTO systemCheckItemOTO = createSystemCheckItem(
				BCnSystemCheckType.DB_VERSION,
				state,
				value,
				null,
				aSystemCheckStateMap);
		return systemCheckItemOTO;
	}

	/**
	 * Resolves {@link BCnSystemCheckType#DB_PERFORMANCE}
	 *
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check information
	 */
	private BCiSystemCheckItemOTO resolveDatabasePerformance(Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCnSystemCheckState state;
		String value;

		BCnSystemCheckState dbConnectionState = aSystemCheckStateMap.get(BCnSystemCheckType.DB_CONNECTION_CHECK);
		if (BCnSystemCheckState.OK.equals(dbConnectionState)) {
			try {
				long start = System.currentTimeMillis();
				getTransactionalConcurrencyMediator().execute(
						() -> carDAO.getCarCount(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"");
				long duration = System.currentTimeMillis() - start;
				if (duration < 2 * BCsDateTimeUtils.MILLISECONDS_PER_SECOND) {
					state = BCnSystemCheckState.OK;
				}
				else if (duration < 5 * BCsDateTimeUtils.MILLISECONDS_PER_SECOND) {
					state = BCnSystemCheckState.WARN;
				}
				else {
					state = BCnSystemCheckState.ERROR;
				}
				value = BCsLocalizator.getText(
						BCrgSDBPBundle.SYSTEMCHECK_FACADE_DBPERFORMANCE,
						BCsCommonConsts.DEFAULT_LOCALE, duration);
			}
			catch (Throwable ex) {
				getLog().error("Database performance analysis failed!", ex);

				state = BCnSystemCheckState.ERROR;
				value = null;
			}
		}
		else {
			state = BCnSystemCheckState.SKIPPED;
			value = null;
		}

		BCiSystemCheckItemOTO systemCheckItemOTO = createSystemCheckItem(
				BCnSystemCheckType.DB_PERFORMANCE,
				state,
				value,
				null,
				aSystemCheckStateMap);
		return systemCheckItemOTO;
	}

	/**
	 * Resolves {@link BCnSystemCheckType#GROUP_DMS_ALIVE}
	 *
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check information
	 */
	private BCiSystemCheckItemOTO resolveGroupDmsAlive(Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {

		//HINT: for the SEAPR-2100 future  implementation -> use: BCiVwgDocmngClientBusinessFacade

		BCiSystemCheckItemOTO systemCheckItemOTO = createSystemCheckItem(
				BCnSystemCheckType.GROUP_DMS_ALIVE,
				BCnSystemCheckState.INFO,
				BCsLocalizator.getText(
						BCrgSDBPBundle.SYSTEMCHECK_FACADE_NOTUSED,
						BCsCommonConsts.DEFAULT_LOCALE),
				null,
				aSystemCheckStateMap);
		return systemCheckItemOTO;
	}

	/**
	 * Resolves {@link BCnSystemCheckType#LOGS_FREE_SPACE}
	 *
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check information
	 */
	private BCiSystemCheckItemOTO resolveLogFreeSpace(Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {
		BCnSystemCheckState state;
		String value;

		try {
			File file = new File(applicationConfigurationProvider.getLogFileDirectory());
			long freeSpaceBytes = file.getFreeSpace();

			/* "if free space < 500 MB, then ERROR else if the free space < 10 GB, then WARN" */
			if (freeSpaceBytes < 500 * 1024 * 1024L) {
				state = BCnSystemCheckState.ERROR;
			}
			else if (freeSpaceBytes < 10 * 1024 * 1024 * 1024L) {
				state = BCnSystemCheckState.WARN;
			}
			else {
				state = BCnSystemCheckState.OK;
			}

			String yesNo = BCnSystemCheckState.OK.equals(state) || BCnSystemCheckState.WARN.equals(state)
					? BCsLocalizator.getText(BCrBCBundle.COMMON_COMMON_YES_TEXT)
					: BCsLocalizator.getText(BCrBCBundle.COMMON_COMMON_NO_TEXT);
			value = BCsLocalizator.getText(
					BCrgSDBPBundle.SYSTEMCHECK_FACADE_FREESPACE,
					yesNo,
					FileUtils.byteCountToDisplaySize(freeSpaceBytes),
					BCsCommonConsts.DEFAULT_LOCALE);
		}
		catch (Throwable ex) {
			getLog().error("Log free space analysis failed!", ex);

			state = BCnSystemCheckState.ERROR;
			value = null;
		}

		BCiSystemCheckItemOTO systemCheckItemOTO = createSystemCheckItem(
				BCnSystemCheckType.LOGS_FREE_SPACE,
				state,
				value,
				null,
				aSystemCheckStateMap);
		return systemCheckItemOTO;
	}

	/**
	 * Creates the system check item OTO
	 *
	 * @param aSystemCheckType the system check type
	 * @param aState the state
	 * @param aValue the value
	 * @param aComment the comment
	 * @param aSystemCheckStateMap the system check state map (previously resolved values)
	 * @return the system check item OTO
	 */
	private BCiSystemCheckItemOTO createSystemCheckItem(
			BCnSystemCheckType aSystemCheckType,
			BCnSystemCheckState aState,
			String aValue,
			String aComment,
			Map<BCnSystemCheckType, BCnSystemCheckState> aSystemCheckStateMap) {

		if (aSystemCheckType == null) {
			throw new IllegalArgumentException("The system check type has to be specified!");
		}

		BCnSystemCheckState previousState = aSystemCheckStateMap.put(aSystemCheckType, aState);
		if (previousState != null) {
			throw new IllegalStateException("The system check [" + aSystemCheckType + "] was already evaluated!");
		}

		return systemCheckTOHelper.fillSystemCheckItemOTO(new BCcgdSystemCheckItemOTO(), aSystemCheckType, aState, aValue, aComment);
	}

}
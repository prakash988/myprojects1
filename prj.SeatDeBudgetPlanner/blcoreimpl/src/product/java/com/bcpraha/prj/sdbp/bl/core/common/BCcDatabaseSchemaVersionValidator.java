package com.bcpraha.prj.sdbp.bl.core.common;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextException;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDatabaseSchemaVersionValidator}
 * </p>
 * <p>
 * Description: database schema version validator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/24/2021 5:15 PM
 */
@Component
public class BCcDatabaseSchemaVersionValidator implements ApplicationListener<ContextRefreshedEvent>  {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiSystemDAO systemDAO;

	@Override
	public void onApplicationEvent(ContextRefreshedEvent aEvent) {
		String currentDatabaseSchemaVersion = transactionalConcurrencyMediator.execute(
				() -> systemDAO.getCurrentDatabaseSchemaVersion(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Get Current Database Schema Version");

		if (!StringUtils.equalsIgnoreCase(currentDatabaseSchemaVersion, BCcgMetadata.SCHEMA_VERSION)) {
			throw new ApplicationContextException(
					"The expected database schema version is [" + BCcgMetadata.SCHEMA_VERSION + "]. However the current database schema version is ["
							+ currentDatabaseSchemaVersion
							+ "]. Please make sure you are using the latest resources and the latest database schema!");
		}
		else {
			log.info("The current database schema version is [" + currentDatabaseSchemaVersion + "]!");
		}
	}
}

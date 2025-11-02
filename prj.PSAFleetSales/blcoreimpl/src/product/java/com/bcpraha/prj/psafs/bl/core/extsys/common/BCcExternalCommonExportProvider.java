package com.bcpraha.prj.psafs.bl.core.extsys.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcExternalCommonExportProvider}
 * </p>
 * <p>
 * Description: Abstract export provider parent
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 6. 12. 2013 11:36:15
 */
public abstract class BCcExternalCommonExportProvider implements BCiExternalCommonExportProvider {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiCarCoreService carCoreService;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/**
	 * @return the carCoreService
	 */
	protected final BCiCarCoreService getCarCoreService() {
		return carCoreService;
	}

	protected final Logger getLogger() {
		return log;
	}

	@Override
	public BCiDocumentOTO createDocumentOTO(byte[] aData, String aDataExtension) {
		BCigdDocumentOTO newDoc = new BCcgdDocumentOTO();
		newDoc.setDocumentData(aData);
		newDoc.setDocumentExtension(aDataExtension);
		newDoc.setDocumentName(aData == null || aData.length == 0 ? "empty" : "Export_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd-HHmmss",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale()));
		return newDoc;
	}
}

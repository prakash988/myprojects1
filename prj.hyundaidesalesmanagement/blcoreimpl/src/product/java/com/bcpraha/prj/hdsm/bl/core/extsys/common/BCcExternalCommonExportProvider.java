package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;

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

	@AutowiredLogger
	private final Logger log = null;

	protected final BCiDaoManager getDaoManager() {
		return daoManager;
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
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE));
		return newDoc;
	}
}

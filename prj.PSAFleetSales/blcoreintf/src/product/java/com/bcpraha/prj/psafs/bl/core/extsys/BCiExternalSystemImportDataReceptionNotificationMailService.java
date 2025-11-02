package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemImportDataReceptionNotificationEmailDataOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemImportDataReceptionNotificationMailService}
 * </p>
 * <p>
 * Description: external system import data reception notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/15/2021 8:04 AM
 */
public interface BCiExternalSystemImportDataReceptionNotificationMailService extends
		BCiCommonMailService<BCiExternalSystemImportDataReceptionNotificationEmailDataOTO> {
}

package com.bcpraha.prj.psafs.bl.common.to.extsys;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiExternalSystemImportDataReceptionNotificationEmailDataOTO}
 * </p>
 * <p>
 * Description: external system import data reception notification email data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/10/2021 10:30 AM
 */
public interface BCiExternalSystemImportDataReceptionNotificationEmailDataOTO extends BCiOutputDataObject {

 /**
  * @return external system
  */
 String getExternalSystem();

 /**
  * @return warning notifications
  */
 String getWarningNotifications();
}

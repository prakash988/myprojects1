package com.bcpraha.prj.hdsm.common.to.anfrage.email;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;

/**
 * <p>
 * Title: {@link BCiAnfrageEmailNotificationTO}
 * </p>
 * <p>
 * Description: Holds information about the possible Anfrage email notification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 10:27
 */
public interface BCiAnfrageEmailNotificationTO extends BCiInputDataObject, BCiOutputDataObject {

	/**
	 * @return Kulanz email notification types. If the list is empty then no email will be sent
	 */
	List<BCnAnfrageEmailNotificationType> getNotificationTypeList();
}

package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;

/**
 * <p>
 * Title: {@link BCiAnfrageStatusInfoOTO}
 * </p>
 * <p>
 * Description: AnfrageStatusInfoOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 10-07-2023 12:41
 */
@PlTO()
public interface BCiAnfrageStatusInfoOTO extends BCiOutputDataObject {

	/**
	 * @return {@link BCcKulanzEO#getStatus()}
	 */
	BCnAnfrageStatus getStatus();

	/**
	 * @return {@link BCcKulanzEO#getBenutzerGrpAlsZustandig()} }
	 */
	BCiCommonLongAndStringOTO getZustaendig();

	/**
	 * @return permission for changing of the "Zustaendig"-value
	 */
	BCnPermissionLevel getZustaendigChangePermission();

	/**
	 * @return if true, the application should ask the user on confirmation of the status dialog whether he
	 * also wants to switch his Freigabe (only if status is being changed from In Bearbeitung to Fertig zur
	 * Freigabe)
	 */
	Boolean getDisplayFreigabeQuestionOnConfirmation();

	/**
	 * getBearbeiterPermission
	 * @return
	 */
    BCnPermissionLevel getBearbeiterVisibilityPermission();

	/**
	 * getStatusChangePermission
	 * @return
	 */
	BCnPermissionLevel getStatusChangePermission();
}
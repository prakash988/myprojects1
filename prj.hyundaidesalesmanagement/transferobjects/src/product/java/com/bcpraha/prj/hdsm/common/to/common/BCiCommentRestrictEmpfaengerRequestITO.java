package com.bcpraha.prj.hdsm.common.to.common;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;

/**
 * <p>
 * Title: {@link BCiCommentRestrictEmpfaengerRequestITO}
 * </p>
 * <p>
 * Description:  Request for Empfaenger-Liste restriction according to the new value of the
 *  SichtbarFuer.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 08-09-2023 12:12
 */
@PlTO
public interface BCiCommentRestrictEmpfaengerRequestITO extends BCiInputDataObject {

	/**
	 * @return new value of Sichtbar fuer
	 */
	BCnAdminInternAllClassification getClassification();

	/**
	 * @return current content of the Empfaenger-Liste
	 */
	List<BCiCommonEmpfaengerItemITO> getEmpfaengerList();

	/**
	 * IdKulanzAnlass
	 * @return
	 */
	Long getIdAnfrageAnlass();
}

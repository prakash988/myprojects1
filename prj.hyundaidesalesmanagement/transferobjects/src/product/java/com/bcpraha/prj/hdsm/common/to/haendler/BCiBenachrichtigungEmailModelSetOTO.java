package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailModelSetOTO}
 * </p>
 * <p>
 * Description: BCiSMPEmailInfoMessageOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 8:21
 */
@BlTO
public interface BCiBenachrichtigungEmailModelSetOTO extends BCiOutputDataObject {

	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return modell set name
	 */
	String getModellSetName();

	/**
	 * @return haupt modell set ID
	 */
	Long getIdModellSetAlsHaupt();

	/**
	 * @return modell info messages
	 */
	List<BCiBenachrichtigungEmailInfoMessage> getInfoMessageList();

}

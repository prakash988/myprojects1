package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailHaendlerOTO}
 * </p>
 * <p>
 * Description: BCiSMPEmailHaendlerOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 8:31
 */
@BlTO
public interface BCiBenachrichtigungEmailHaendlerOTO extends BCiOutputDataObject {
	/**
	 * @return the idHaendler
	 */
	Long getIdHaendler();

	/**
	 * @return the haendlerNummer
	 */
	String getHaendlerNummer();

	/**
	 * @return the haendlerName
	 */
	String getHaendlerName();

	/**
	 * @return the haendler emails
	 */
	List<String> getHaendlerEmails();

	/**
	 * @return the lw model info message
	 */
	List<BCiBenachrichtigungEmailModelSetOTO> getLwModelSetList();

	/**
	 * @return the vfw model info message
	 */
	List<BCiBenachrichtigungEmailModelSetOTO> getVfwWModelSetList();

	/**
	 * @return the fbcvfw model info message
	 */
	List<BCiBenachrichtigungEmailModelSetOTO> getFbcVfwModelSetList();

	/**
	 * @return the vfw filialen model info message
	 */
	List<BCiBenachrichtigungEmailModelSetOTO> getVfwFilialenModelSetList();

	List<BCiBenachrichtigungEmailHaendlerOTO> getFilialenHaendlerList();
}

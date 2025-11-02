package com.bcpraha.prj.hdsm.common.to.common;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.hdsm.bl.common.common.BCnCommentRecipientType;

/**
 * <p>
 * Title: {@link BCiCommonCommentInfoTO}
 * </p>
 * <p>
 * Description: Common values for comments that support Empfaenger-Liste.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:15
 */
public interface BCiCommonCommentInfoTO <T extends BCiCommonEmpfaengerItemTO> extends BCiSmartDataObject {

	/**
	 * @return the flag whether the comment was already read by the current user group,
	 * 		<code>null</code> if the comment should not be read by this user group at all
	 */
	Boolean getIstGelesen();

	/**
	 * @return list of recipients for the comment
	 */
	List<T> getEmpfaengerList();

	/**
	 * @return type of Empfaenger-Liste
	 */
	BCnCommentRecipientType getRecipientType();

}
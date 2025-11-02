package com.bcpraha.prj.hdsm.common.to.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;

/**
 * <p>
 * Title: {@link BCiCommonSimpleCommentItemOTO}
 * </p>
 * <p>
 * Description: Holds data row of the comment grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:08
 */
@BlTO
@PlTO
public interface BCiCommonSimpleCommentItemOTO extends BCiCommonSimpleCommentInfoTO<BCiCommonLongAndStringOTO>, BCiOutputDataObject, BCiVersionable{
	/**
	 * @return the date when the comment was created
	 */
	Date getDatum();

	/**
	 * @return the create user full name
	 */
	String getCreateUserFullName();

	/**
	 * @return the user group name the user created the comment in
	 */
	String getBenutzerGrpName();

	/**
	 * @return right for modification of the given comment for the current user (Bemerkung,
	 *         Sichtbar...)
	 */
	BCiRechtItemOTO getModificationRight();

	/**
	 * @return right for download dccument of the given comment for the current user
	 */
	BCiRechtItemOTO getDownloadDocumentRight();
}

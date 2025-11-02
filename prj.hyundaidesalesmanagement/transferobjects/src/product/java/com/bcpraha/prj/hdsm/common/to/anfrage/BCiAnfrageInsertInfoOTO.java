package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageInsertInfoOTO}
 * </p>
 * <p>
 * Description:Info about the Kulanz insertion result sent to PL after Kulanz insert process.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 10:03
 */
@PlTO
public interface BCiAnfrageInsertInfoOTO extends BCiOutputDataObject {
	/**
	 * @return id of the newly created Anfrage
	 */
	Long getIdKulanz();

	/**
	 * @return in case of some troubles in email sending there is a message set in this property and
	 *         should be displayed as a warning message on the presentation layer. We can't use the
	 *         exception because we need to commit the Anfrage changes.
	 */
	String getMessage();
}

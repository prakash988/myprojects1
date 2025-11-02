package com.bcpraha.prj.hdsm.common.to.anfrage;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageUniquenessInfoOTO}
 * </p>
 * <p>
 * Description: Data returned after checking of Kulanz uniqueness that is done with each saving of Anfrage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 03-08-2023 16:44
 */
@PlTO
public interface BCiAnfrageUniquenessInfoOTO  extends BCiOutputDataObject {

	/**
	 * @return true if the Kulanz (incl. its Bezuege) is unique - so saving can be done without additional interaction with the user;
	 * 		false otherwise - the user must confirm that saving should be done (application displays duplicities from the list
	 * 		{@link BCiAnfrageUniquenessInfoOTO#getAnfrageDuplicityList()}
	 */
	Boolean getIsAnfrageUnique();

	/**
	 * @return list of duplicated Kulanzen (identifier including info about Bezug) to be displayed to user to decide whether the current
	 * 		Kulanz should be saved
	 */
	List<String> getAnfrageDuplicityList();

}

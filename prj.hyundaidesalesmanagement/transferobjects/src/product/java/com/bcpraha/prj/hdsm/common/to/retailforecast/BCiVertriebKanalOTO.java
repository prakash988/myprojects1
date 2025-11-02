package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiVertriebKanalOTO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 1:11 PM
 */
@PlTO
public interface BCiVertriebKanalOTO extends BCiOutputDataObject {

	Integer getJahr();

	BCnMonat getMonat();

	List<BCiVertriebKanalItemOTO> getVertriebKanalList();

	/**
	 * Resolves permission level for modify forecast - VetriebKanalBearbeiten
	 *
	 * @return permission level for VetriebKanalBearbeiten
	 */
	BCnPermissionLevel getVetriebKanalBearbeiten();

	/**
	 * Resolves permission level for modify forecast - VetriebKanalBearbeiten
	 *
	 * @return permission level for VetriebKanalCopieren
	 */
	BCnPermissionLevel getVetriebKanalCopieren();
}
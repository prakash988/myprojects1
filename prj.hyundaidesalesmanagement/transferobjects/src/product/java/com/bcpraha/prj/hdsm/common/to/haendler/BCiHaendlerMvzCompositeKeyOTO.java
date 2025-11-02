package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerMvzCompositeKeyOTO}
 * </p>
 * <p>
 * Description: Class which is responsible for transferring of composite key from V_EXT_IMP_BESTELLUNG
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/10/2019 11:09 AM
 */
@BlTO
public interface BCiHaendlerMvzCompositeKeyOTO extends BCiInputDataObject {

	/**
	 * @return haendler nummer
	 */
	String getHaendlerNummer();

	/**
	 * @return jahr
	 */
	Integer getJahr();

	/**
	 * @return monat
	 */
	Integer getMonat();
}

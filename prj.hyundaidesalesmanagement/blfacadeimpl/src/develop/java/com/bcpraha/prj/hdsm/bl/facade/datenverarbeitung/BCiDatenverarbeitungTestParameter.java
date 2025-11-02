package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiDatenverarbeitungTestParameter}
 * </p>
 * <p>
 * Description: Datenverarbeitung test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/11/2019 1:28 PM
 */
public interface BCiDatenverarbeitungTestParameter extends BCiCommonTestParameter {

	/**
	 * @return bestellung nummer to insert
	 */
	List<String> getBestellungNummerList();

	/**
	 * @return zulassung datum
	 */
	Date getZulassungDatumToUpdate();

	/**
	 * Retrieves haendler nummers for testing
	 * @return List containing the above
	 */
	List<Integer> getHaendlerNummerList();

	/**
	 * @return jahr
	 */
	int getJahr();

	/**
	 * @return haendler sap nummer to test
	 */
	String getHaendlerSapNummer();
}

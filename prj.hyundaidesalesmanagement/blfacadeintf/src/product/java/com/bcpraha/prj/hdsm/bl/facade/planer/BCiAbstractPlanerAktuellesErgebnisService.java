package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCiAbstractPlanerAktuellesErgebnisService}
 * </p>
 * <p>
 * Description: Aktuelle ergebnis parent core interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/1/2019 10:38 AM
 */
/* NPTASK ladislav.nagy 25.06.2020 23:27  Check this interface */
public interface BCiAbstractPlanerAktuellesErgebnisService extends BCiDatenverarbeitungFacade {

	/**
	 * Calculate and insert aktuelle ergebnis
	 *
	 * @param aCalculationDate calculation date
	 * @param aIdHaendler haendler EO
	 * @param aProgressInfo process info
	 */
	void calculateAndInsertAktuelleErgebnis(Date aCalculationDate, Long aIdHaendler, BCigdDatenverarbeitungProgressInfoOTO aProgressInfo);

	/**
	 * Get active haendler for datum
	 *
	 * @param aCalculationDate calculation date
	 * @param aJvzType for which jvz type to evaluate
	 * @param aIdHaendler optional
	 * @return List of active haendler
	 */
	List<Long> getNeuwagenAktivAndJvzDefinedIdHaendlerList(Date aCalculationDate, BCnJvzType aJvzType, Long aIdHaendler);

}

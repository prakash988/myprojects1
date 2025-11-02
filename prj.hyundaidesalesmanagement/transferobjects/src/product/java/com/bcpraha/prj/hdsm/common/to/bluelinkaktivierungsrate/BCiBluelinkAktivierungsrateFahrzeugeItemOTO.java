package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFahrzeugeItemOTO}
 * </p>
 * <p>
 * Description: OTO for BluelinkAktivierungsrate fahrzeuge export data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@PlTO
public interface BCiBluelinkAktivierungsrateFahrzeugeItemOTO extends BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO {
	String getColumnType();

	String getColumnName();

}

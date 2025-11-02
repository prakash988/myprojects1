package com.bcpraha.prj.hdsm.common.to.penetrationsRate;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateFahrzeugeItemOTO}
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
public interface BCiPenetrationsRateFahrzeugeItemOTO extends BCiPenetrationsRateFahrzeugeBrowseViewItemOTO {
	String getColumnType();

	String getColumnName();

}

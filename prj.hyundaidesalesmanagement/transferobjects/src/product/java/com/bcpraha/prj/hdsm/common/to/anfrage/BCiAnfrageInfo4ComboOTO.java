package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;

/**
 * <p>
 * Title: {@link BCiAnfrageInfo4ComboOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27-10-2023 09:18
 */
@BlTO
public interface BCiAnfrageInfo4ComboOTO extends BCiOutputDataObject {
	/**
	 * @return {@link BCcKulanzEO#getIdKulanz()}
	 */
	Long getIdAnfrage();

	/**
	 * @return {@link BCcKulanzEO#getNummer()}
	 */
	String getNummer();

	/**
	 * @return {@link BCcKulanzAnlassEO#getBezeichnung()}
	 */
	String getAnlassBezeichnung();
}

package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiAnfrageBasicInfoRequestITO}
 * </p>
 * <p>
 * Description: Anfrage Basic Info Request
 * /* </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-06-2023 18:06
 */
@PlTO(idProperty = "idAnfrage")
public interface BCiAnfrageBasicInfoRequestITO extends BCiInputDataObject {

	/**
	 * @return Anfrge identifier
	 */
	Long getIdAnfrage();

	/**
	 * @return haendler identifier
	 */
	/**
	 * @return {@link BCcKulanzAnlassEO#getBezeichnung()}
	 */
	@Nullable(value = true)
	Long getIdHaendler();

	/**
	 * @return {@link BCcKulanzEO#getKulanzAnlass()} ()}
	 */
	@Nullable(value = true)
	BCiCommonLongAndStringITO getAnlass();

	/**
	 * @return {@link BCcKulanzEO#getIstAnfrage()}
	 */
	@DisableValidation
	Boolean getIstAnfrage();

}

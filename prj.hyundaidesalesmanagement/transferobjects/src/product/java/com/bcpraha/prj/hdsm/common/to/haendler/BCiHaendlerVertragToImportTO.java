package com.bcpraha.prj.hdsm.common.to.haendler;

import java.util.Objects;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerVertragToImportTO}
 * </p>
 * <p>
 * Description: POJO for CRUD operations when importing HaendlerVertrag to the database
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-18 14:04
 */
@BlTO
public interface BCiHaendlerVertragToImportTO extends BCiOutputDataObject {

	/**
	 * @return the Haendler sap nummer
	 */
	String getSapNummer();

	/**
	 * @return the vertragArtId
	 */
	Long getVertragArtId();

}

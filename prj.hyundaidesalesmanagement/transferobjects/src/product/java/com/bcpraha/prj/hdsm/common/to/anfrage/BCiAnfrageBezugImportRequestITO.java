package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugImportRequestITO}
 * </p>
 * <p>
 * Description: Request for parsing of input CSV file to get data for Bezug list in detail of an Anfrage.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 21-09-2023 12:35
 */
@PlTO
public interface BCiAnfrageBezugImportRequestITO extends BCiInputDataObject, BCiAnfrageBasicInfoRequestITO {

	/**
	 * @return id of the document with Bezuege to be imported
	 */
	@NotNull
	Long getIdDocument();
}
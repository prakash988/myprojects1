package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.NotNull;

import org.hibernate.validator.constraints.NotEmpty;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiHaendlerWithNameShortInfoOTO}
 * </p>
 * <p>
 * Description:  Output transfer object transfers short info about dealer.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 23-06-2023 12:50
 */
@BlTO
@PlTO(idProperty = "idHaendler")
public interface BCiHaendlerWithNameShortInfoOTO extends BCiOutputDataObject {
	/**
	 * @return Id of the dealer
	 */
	@NotNull
	Long getIdHaendler();

	/**
	 * @return the dealer number
	 */
	@NotNull
	@NotEmpty
	String getHnummer();

	/**
	 * @return the dealer number and name separated by comma or just name (depends on usage)
	 */
	@NotNull
	@NotEmpty
	String getHaendlerName();
}


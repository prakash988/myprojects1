package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarPoolDescriptionOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool description OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 14:17
 */
@PlTO
public interface BCiProtocolSolicitationCarPoolDescriptionOTO extends BCiOutputDataObject {

	/**
	 * Gets ident.
	 *
	 * @return the ident
	 */
	String getBrandIdent();

	/**
	 * Gets label.
	 *
	 * @return the label
	 */
	String getLabel();

}

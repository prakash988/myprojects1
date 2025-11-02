package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolDescriptionOTO}
 * </p>
 * <p>
 * Description: Customer car pool description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.12.2020 11:55
 */
@PlTO
public interface BCiCustomerCarPoolDescriptionOTO extends BCiOutputDataObject {

	/**
	 * Gets ident.
	 *
	 * @return the ident
	 */
	String getIdent();

	/**
	 * Gets label.
	 *
	 * @return the label
	 */
	String getLabel();

}

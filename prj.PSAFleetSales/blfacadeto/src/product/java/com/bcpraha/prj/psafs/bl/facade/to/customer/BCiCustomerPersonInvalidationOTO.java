package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerPersonInvalidationOTO}
 * </p>
 * <p>
 * Description: Customer person invalidation OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 4. 3. 2014 12:12:45
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerPersonInvalidationOTO extends BCiOutputDataObject {

	/**
	 * @return <code>true</code> if the customer person has been deleted
	 */
	boolean isDeleted();
	
	/**
	 * @return message OTO
	 */
	@Valid
	BCiMessageOTO getMessageOTO();
}

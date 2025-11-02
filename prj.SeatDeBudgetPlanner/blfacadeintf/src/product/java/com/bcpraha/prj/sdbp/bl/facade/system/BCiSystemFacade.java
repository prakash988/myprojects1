package com.bcpraha.prj.sdbp.bl.facade.system;

import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

/**
 * <p>
 * Title: {@link BCiSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 16:19:18
 * @version $Rev: 715 $
 */
@Validated
public interface BCiSystemFacade {

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(@NotNull Integer aTemporaryDataMaxAge);

}

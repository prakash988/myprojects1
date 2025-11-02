package com.bcpraha.prj.psafs.dal.eo.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiMandantDependentEO}
 * </p>
 * <p>
 * Description: Mandant dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 22.3.2013 12:28:56
 */
public interface BCiMandantDependentEO {

	/**
	 * Gets mandant EO
	 *
	 * @return mandant EO
	 */
	BCcMandantEO getMandant();

	/**
	 * Gets identifier of the mandant
	 *
	 * @return identifier of the mandant
	 */
	default BCcDataId getMandantId() {

		BCcMandantEO mandantEO = getMandant();

		if (mandantEO == null) {
			return null;
		}
		else {
			return mandantEO.getMandantId();
		}
	}

}

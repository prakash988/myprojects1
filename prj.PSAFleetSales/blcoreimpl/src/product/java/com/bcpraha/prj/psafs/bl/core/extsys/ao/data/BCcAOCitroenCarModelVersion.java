package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;

/**
 * <p>
 * Title: {@link BCcAOCitroenCarModelVersion}
 * </p>
 * <p>
 * Description: Citroen car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2018 9:13
 */
public class BCcAOCitroenCarModelVersion extends BCcAOCarModelVersion {

	@Override
	@CSVColumnMapping(names = "L_VERSION_AO", ord = 15, wordLengths = 50)
	public String getCarModelVersionName() {
		return super.getCarModelVersionName();
	}

}

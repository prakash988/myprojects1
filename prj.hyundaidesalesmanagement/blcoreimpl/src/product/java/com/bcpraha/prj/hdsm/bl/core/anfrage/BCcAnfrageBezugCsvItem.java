package com.bcpraha.prj.hdsm.bl.core.anfrage;

import org.springframework.util.StringUtils;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcAnfrageBezugCsvItem}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 21-09-2023 14:19
 */
public class BCcAnfrageBezugCsvItem  implements BCiAnfrageBezugCsvItem{

	private String fgn;

	@Override
	public String getFgn() {
		return fgn;
	}

	/**
	 * @param aFgn {@link BCcAnfrageBezugCsvItem#getFgn()}
	 */
	public void setFgn(String aFgn) {
		fgn = aFgn;
	}

	@Override
	public String toString() {
		return (  " VIN: " + this.getFgn() + "");
	}
}

package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title: {@link BCiFpcBmvssIdentification}
 * </p>
 * <p>
 * Description: Bmvss Identification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:09
 */
public interface BCiFpcBmvssIdentification {

	/**
	 * @return mandant code
	 */
	String getMandantCode();

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	String getModelCode();

	/**
	 * Gets version code.
	 *
	 * @return the version code
	 */
	String getVersionCode();

	/**
	 * Gets serie code.
	 *
	 * @return the serie code
	 */
	String getSerieCode();

	/**
	 * Gets special serie code.
	 *
	 * @return the special serie code
	 */
	String getSpecialSerieCode();

	/**
	 * @return bmvss code
	 */
	default String getBmvssCode() {
		boolean emptyBmvssCodePart = Stream.of(
						getMandantCode(),
						getModelCode(),
						getVersionCode(),
						getSerieCode(),
						getSpecialSerieCode())
				.anyMatch(StringUtils::isEmpty);
		if (emptyBmvssCodePart) {
			return null;
		}

		String bmvssCode = String.join("", getMandantCode(), getModelCode(), getVersionCode(), getSerieCode(), getSpecialSerieCode());
		return bmvssCode;
	}

}

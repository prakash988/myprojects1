package com.bcpraha.prj.psafs.bl.core.protocol.solicitation.analaysis;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisValue}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2023 13:35
 */
public interface BCiProtocolSolicitationAnalysisValue {

	/**
	 * @return average requested discount
	 */
	BigDecimal getAverageRequestedDiscount();

	/**
	 * @return average approved discount
	 */
	BigDecimal getAverageApprovedDiscount();

	/**
	 * @return protocol solicitation count
	 */
	Integer getProtocolSolicitationCount();

	/**
	 * @return manual protocol solicitation count
	 */
	Integer getManualProtocolSolicitationCount();

}

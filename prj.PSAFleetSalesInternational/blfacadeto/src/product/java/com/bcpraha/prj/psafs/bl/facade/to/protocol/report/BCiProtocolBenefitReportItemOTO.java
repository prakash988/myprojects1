package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolBenefitReportItemOTO}
 * </p>
 * <p>
 * Description: The protocol benefit report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.05.2021 11:36
 */
public interface BCiProtocolBenefitReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the benefit name
	 */
	String getBenefitName();

	/**
	 * @return the description
	 */
	String getDescription();

}

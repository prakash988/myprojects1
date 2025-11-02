package com.bcpraha.prj.psafs.bl.facade.to.protocol.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolLeaserReportItemOTO}
 * </p>
 * <p>
 * Description: The protocol leaser report item OTO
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
public interface BCiProtocolLeaserReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the leaser name
	 */
	String getLeaserName();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

}

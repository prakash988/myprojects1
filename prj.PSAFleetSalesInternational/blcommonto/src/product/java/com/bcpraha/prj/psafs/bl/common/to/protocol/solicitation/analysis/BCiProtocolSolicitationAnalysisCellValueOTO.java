package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCellValueOTO}
 * </p>
 * <p>
 * Description: The protocol solicitation analysis cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 12.10.2021 12:36
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisCellValueOTO extends BCiBigDecimalCellValueOTO {

	/**
	 * @return the field type
	 */
	BCnProtocolSolicitationAnalysisFieldType getFieldType();

}

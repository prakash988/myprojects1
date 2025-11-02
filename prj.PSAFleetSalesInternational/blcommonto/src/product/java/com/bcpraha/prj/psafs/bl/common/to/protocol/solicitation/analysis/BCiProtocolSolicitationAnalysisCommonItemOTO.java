package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisCommonItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis common item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2023 16:51
 */
public interface BCiProtocolSolicitationAnalysisCommonItemOTO extends BCiOutputDataObject {

	/**
	 * @return the map with dynamic restriction values - current discount
	 */
	Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisCurrentDiscountValueMap();

	/**
	 * @return the map with dynamic restriction values - manual solicitation
	 */
	Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> getAnalysisManualSolicitationValueMap();

	/**
	 * @return the map with dynamic restriction values - average requested discount
	 */
	Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisAverageRequestedDiscountValueMap();

	/**
	 * @return the map with dynamic restriction values - average approved discount
	 */
	Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> getAnalysisAverageApprovedDiscountValueMap();

}

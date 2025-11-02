package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisTreeDataOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis tree data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2023 16:49
 */
@PlTO
public interface BCiProtocolSolicitationAnalysisTreeDataOTO extends BCiOutputDataObject {

	/**
	 * @return grid configuration
	 */
	@NotNull
	BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO getGridConfiguration();

	/**
	 * @return data
	 */
	@NotNull
	List<BCiProtocolSolicitationAnalysisTreeItemOTO> getData();

}

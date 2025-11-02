package com.bcpraha.prj.psafs.bl.common.to.protocol.scoring;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;

/**
 * <p>
 * Title: {@link BCiScoringKpiValueItemOTO}
 * </p>
 * <p>
 * Description: Scoring kpi value item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 15:01
 */
@BlTO
@PlTO(idProperty = "scoringKpiValueId")
public interface BCiScoringKpiValueItemOTO extends BCiOutputDataObject {

	/**
	 * @return scoring kpi value id
	 */
	BCcDataId getScoringKpiValueId();

	/**
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * @return scoring kpi
	 */
	BCcDataId getScoringKpiId();

	/**
	 * @return scoring kpi type
	 */
	BCnScoringKpiType getScoringKpiType();

	/**
	 * @return from
	 */
	Integer getVolumeFrom();

	/**
	 * @return from
	 */
	Integer getVolumeTo();

	/**
	 * @return points
	 */
	BigDecimal getPoints();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupProtocolTypeHistoryDescriptionOTO}
 * </p>
 * <p>
 * Description: Scoring group protocol type history description OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2023 15:40
 */
@PlTO
public interface BCiScoringGroupProtocolTypeHistoryDescriptionOTO extends BCiOutputDataObject {

	/**
	 * @return scoring level
	 */
	Integer getScoringLevel();

	/**
	 * @return protocol type name field code
	 */
	String getProtocolTypeNameFieldCode();

	/**
	 * @return points from field code
	 */
	String getPointsFromFieldCode();

}

package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupHistoryDataOTO}
 * </p>
 * <p>
 * Description: Scoring group history data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2023 15:37
 */
@PlTO
public interface BCiScoringGroupHistoryDataOTO extends BCiOutputDataObject {

	/**
	 * @return data list
	 */
	List<BCiScoringGroupHistoryItemOTO> getScoringGroupHistoryList();

	/**
	 * @return protocol type history description list
	 */
	List<BCiScoringGroupProtocolTypeHistoryDescriptionOTO> getProtocolTypeHistoryDescriptionList();

}

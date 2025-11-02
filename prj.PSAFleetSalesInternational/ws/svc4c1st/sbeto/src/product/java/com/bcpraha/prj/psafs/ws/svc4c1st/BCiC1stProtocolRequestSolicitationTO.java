package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stProtocolRequestSolicitationTO}
 * </p>
 * <p>
 * Description: C1ST Protocol Request Solicitation TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stProtocolRequestSolicitationTO extends BCiOutputDataObject {

	/**
	 * Gets profitability study info
	 *
	 * @return profitability study info
	 */
	BCiC1stProtocolRequestSolicitationInfoTO getprofitabilityStudyInfo();

	/**
	 * Gets protocol request car model list
	 *
	 * @return protocol request car model list
	 */
	List<BCiC1stProtocolRequestCarModelTO> getProtocolRequestCarModelList();

}

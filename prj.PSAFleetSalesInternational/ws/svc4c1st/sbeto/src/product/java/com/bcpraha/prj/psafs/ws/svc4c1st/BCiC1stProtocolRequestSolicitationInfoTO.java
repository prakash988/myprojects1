package com.bcpraha.prj.psafs.ws.svc4c1st;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCiC1stProtocolRequestSolicitationInfoTO}
 * </p>
 * <p>
 * Description: C1ST Protocol Request Solicitation Info TO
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
public interface BCiC1stProtocolRequestSolicitationInfoTO extends BCiOutputDataObject {

	/**
	 * Gets promo code
	 *
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * Gets profitability study comment
	 *
	 * @return profitability study comment
	 */
	String getProfitabilityStudyComment();

	/**
	 * Gets protocol code
	 *
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets protocol request state
	 *
	 * @return protocol request state
	 */
	BCnProtocolRequestState getProtocolRequestState();

}

package com.bcpraha.prj.psafs.cml.contrib;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDetailDataTO;

/**
 * <p>
 * Title: {@link BCiContribTOResolver}
 * </p>
 * <p>
 * Description: Contrib TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.07.2022 11:20
 */
public interface BCiContribTOResolver {

	/**
	 * Resolves get protocol car model version details result
	 *
	 * @param aProfitabilityStudyId profitability study id
	 * @param aLcdv16CodeList lcdv 16 code list
	 * @return get protocol car model version details result
	 */
	BCiProtocolCarModelVersionDetailsResult resolveProtocolCarModelVersionDetails(BCcDataId aProfitabilityStudyId, List<String> aLcdv16CodeList);

	interface BCiProtocolCarModelVersionDetailsResult {

		/**
		 * Gets success list
		 *
		 * @return success list
		 */
		List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> getSuccessList();

		/**
		 * Gets error list
		 *
		 * @return error list
		 */
		List<String> getErrorList();
	}

}

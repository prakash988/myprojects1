package com.bcpraha.prj.psafs.cml.contrib;

import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiContribResponsibilityStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateResponseTO;

/**
 * <p>
 * Title: {@link BCiContribCommunicationProvider}
 * </p>
 * <p>
 * Description: Contrib communication provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.07.2021 12:10
 */
public interface BCiContribCommunicationProvider {

	/**
	 * @param aContribResponsibilityStudyStatusUpdateRequestTO request TO
	 */
	void updateProfitabilityStudyStatus(BCiContribResponsibilityStudyStatusUpdateRequestTO aContribResponsibilityStudyStatusUpdateRequestTO);

	/**
	 * Initiate profitability study
	 *
	 * @param aContextTO the request context
	 * @param aPpasStudyInitiationRequestTO request TO
	 * @return response TO
	 */
	BCiPpasStudyInitiationResponseTO initiateStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyInitiationRequestTO aPpasStudyInitiationRequestTO);

	/**
	 * Deletes profitability study
	 *
	 *
	 * @param aContextTO the request context
	 * @param aPpasStudyDeleteRequestTO request TO
	 * @return response TO
	 */
	BCiPpasStudyDeleteResponseTO deleteStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyDeleteRequestTO aPpasStudyDeleteRequestTO);

	/**
	 * Updates profitability study
	 *
	 *
	 * @param aContextTO the request context
	 * @param aPpasStudyStatusUpdateRequestTO request TO
	 * @return response TO
	 */
	BCiPpasStudyStatusUpdateResponseTO updateStudyStatus(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyStatusUpdateRequestTO aPpasStudyStatusUpdateRequestTO);

	/**
	 * Gets profitability study deal sheet data
	 *
	 * @param aContextTO context to
	 * @param aPpasGetProfitabilityStudyDealSheetDataRequestTO ppas get profitability study deal sheet data request to
	 * @return profitability study deal sheet data
	 */
	BCiPpasGetProfitabilityStudyDealSheetDataResponseTO getProfitabilityStudyDealSheetData(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasGetProfitabilityStudyDealSheetDataRequestTO aPpasGetProfitabilityStudyDealSheetDataRequestTO);


}

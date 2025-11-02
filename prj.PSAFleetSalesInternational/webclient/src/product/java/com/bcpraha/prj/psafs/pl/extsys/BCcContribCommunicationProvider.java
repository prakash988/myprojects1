package com.bcpraha.prj.psafs.pl.extsys;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.lib.customer.psa.ws.BCnPpasKind;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiContribResponsibilityStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiContribServiceClientBusinessFacade;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasServiceClientBusinessFacade;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateResponseTO;
import com.bcpraha.prj.psafs.cml.contrib.BCiContribCommunicationProvider;

/**
 * <p>
 * Title: {@link BCcContribCommunicationProvider}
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
 * @date 30.07.2021 12:18
 */
public class BCcContribCommunicationProvider implements BCiContribCommunicationProvider {

	private final Logger log = LoggerFactory.getLogger(BCcContribCommunicationProvider.class);

	@Autowired
	private BCiContribServiceClientBusinessFacade contribServiceClientBusinessFacade;

	@Autowired
	private BCiPpasServiceClientBusinessFacade ppasServiceClientBusinessFacade;

	@Override
	public void updateProfitabilityStudyStatus(BCiContribResponsibilityStudyStatusUpdateRequestTO aContribResponsibilityStudyStatusUpdateRequestTO) {
		try {
			contribServiceClientBusinessFacade.updateStatus(
					aContribResponsibilityStudyStatusUpdateRequestTO);
		}
		catch (Throwable aE) {
			log.error("Contrib communication exception:" + aE.getMessage(), aE);
		}
	}

	@Override
	public BCiPpasStudyInitiationResponseTO initiateStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyInitiationRequestTO aPpasStudyInitiationRequestTO) {
		BCiPpasStudyInitiationResponseTO ppasStudyInitiationResponseTO;
		try {
			ppasStudyInitiationResponseTO = ppasServiceClientBusinessFacade.initiateStudy(
					BCnPpasKind.CONTRIB,
					aContextTO,
					aPpasStudyInitiationRequestTO);
		}
		catch (Throwable ex) {
			throw new IllegalStateException("Contrib communication exception: " + ex.getMessage(), ex);
		}
		return ppasStudyInitiationResponseTO;
	}

	@Override
	public BCiPpasStudyDeleteResponseTO deleteStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyDeleteRequestTO aPpasStudyDeleteRequestTO) {

		BCiPpasStudyDeleteResponseTO ppasStudyDeleteResponseTO;
		try {
			ppasStudyDeleteResponseTO = ppasServiceClientBusinessFacade.deleteStudy(
					BCnPpasKind.CONTRIB,
					aContextTO,
					aPpasStudyDeleteRequestTO);
		}
		catch (Throwable ex) {
			throw new IllegalStateException("Contrib communication exception: " + ex.getMessage(), ex);
		}

		return ppasStudyDeleteResponseTO;
	}

	@Override
	public BCiPpasStudyStatusUpdateResponseTO updateStudyStatus(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyStatusUpdateRequestTO aPpasStudyStatusUpdateRequestTO) {

		BCiPpasStudyStatusUpdateResponseTO ppasStudyStatusUpdateResponseTO;
		try {
			ppasStudyStatusUpdateResponseTO = ppasServiceClientBusinessFacade.updateStudyStatus(
					BCnPpasKind.CONTRIB,
					aContextTO,
					aPpasStudyStatusUpdateRequestTO);
		}
		catch (Throwable ex) {
			throw new IllegalStateException("Contrib communication exception: " + ex.getMessage(), ex);
		}

		return ppasStudyStatusUpdateResponseTO;
	}

	@Override
	public BCiPpasGetProfitabilityStudyDealSheetDataResponseTO getProfitabilityStudyDealSheetData(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasGetProfitabilityStudyDealSheetDataRequestTO aPpasGetProfitabilityStudyDealSheetDataRequestTO) {

		BCiPpasGetProfitabilityStudyDealSheetDataResponseTO ppasGetProfitabilityStudyDealSheetDataResponseTO;
		try {
			ppasGetProfitabilityStudyDealSheetDataResponseTO = ppasServiceClientBusinessFacade.getProfitabilityStudyDealSheetData(
					BCnPpasKind.CONTRIB,
					aContextTO,
					aPpasGetProfitabilityStudyDealSheetDataRequestTO);
		}
		catch (Throwable ex) {
			throw new IllegalStateException("Contrib communication exception" + ex.getMessage(), ex);
		}

		return ppasGetProfitabilityStudyDealSheetDataResponseTO;
	}
}
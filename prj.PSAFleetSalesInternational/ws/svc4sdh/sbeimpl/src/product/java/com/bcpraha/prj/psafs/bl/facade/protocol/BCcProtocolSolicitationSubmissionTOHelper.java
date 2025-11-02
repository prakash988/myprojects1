package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationSubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCigdSolicitationSubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionResponseType;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationSubmissionTOHelper}
 * </p>
 * <p>
 * Description: Protocol solicitation submission TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2020 17:46
 */
@Service
public class BCcProtocolSolicitationSubmissionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCigdPsaErrorTO}
	 *
	 * @param aSolicitationSubmissionErrorTO TO to fill
	 * @param aSolicitationSubmissionErrorCode error code
	 * @param aMessageCollection message collection
	 * @return Filled TO
	 */
	public BCigdPsaErrorTO<BCnSolicitationSubmissionErrorCode> fillSolicitationSubmissionErrorTO(
			BCigdPsaErrorTO<BCnSolicitationSubmissionErrorCode> aSolicitationSubmissionErrorTO,
			BCnSolicitationSubmissionErrorCode aSolicitationSubmissionErrorCode,
			Collection<String> aMessageCollection) {

		String msg = null;
		if (aMessageCollection != null && !aMessageCollection.isEmpty()) {

			if (aMessageCollection.size() == 1) {
				msg = String.join("", aMessageCollection);
			}
			else {
				AtomicInteger counter = new AtomicInteger(1);
				msg = "See following problems :" +
						aMessageCollection.stream().sorted().map(e -> counter.getAndIncrement() + ". " + e).collect(Collectors.joining(";"));
			}
		}

		aSolicitationSubmissionErrorTO.setErrorCode(aSolicitationSubmissionErrorCode);
		aSolicitationSubmissionErrorTO.setDetailMessage(msg);

		return aSolicitationSubmissionErrorTO;
	}

	/**
	 * Fills {@link BCiSolicitationSubmissionResponseTO}
	 *
	 * @param aSolicitationSubmissionResponseTO TO to fill
	 * @param aSolicitationSubmissionResponseType response type
	 * @return Filled TO
	 */
	public BCigdSolicitationSubmissionResponseTO fillSolicitationSubmissionResponseTO(
			BCigdSolicitationSubmissionResponseTO aSolicitationSubmissionResponseTO,
			BCnSolicitationSubmissionResponseType aSolicitationSubmissionResponseType) {

		aSolicitationSubmissionResponseTO.setResponseType(aSolicitationSubmissionResponseType);
		return aSolicitationSubmissionResponseTO;
	}

}

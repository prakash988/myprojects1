package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.lib.customer.psa.ws.common.BCiLcdv16ErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdLcdv16ErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasGetCarModelVersionDetailsResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasGetCarModelVersionDetailsResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionResponseTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityAnalysisTOHelper}
 * </p>
 * <p>
 * Description: Protocol Profitability Analysis TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.01.2022 13:48
 */
@Component
public class BCcProtocolProfitabilityAnalysisTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPpasStudySubmissionResponseTO}
	 *
	 * @param aStudySubmissionResponseTO TO to fill
	 * @param aProtocolStudySubmissionSuccessList protocol study submission success list
	 * @param aProtocolStudySubmissionErrorList protocol study submission error list
	 * @return filled TO
	 */
	public BCigdPpasStudySubmissionResponseTO fillPpasStudySubmissionResponseTO(
			BCigdPpasStudySubmissionResponseTO aStudySubmissionResponseTO,
			List<BCiPpasStudyIdentificationTO> aProtocolStudySubmissionSuccessList,
			List<BCiPpasStudySubmissionErrorTO> aProtocolStudySubmissionErrorList) {

		aStudySubmissionResponseTO.setProtocolStudySubmissionSuccessList(aProtocolStudySubmissionSuccessList);
		aStudySubmissionResponseTO.setProtocolStudySubmissionErrors(aProtocolStudySubmissionErrorList);

		return aStudySubmissionResponseTO;
	}

	/**
	 * Fills {@link BCiPpasGetCarModelVersionDetailsResponseTO}
	 *
	 * @param aGetCarModelVersionDetailsResponseTO TO to fill
	 * @param aStudyIdentificationTO study identification to
	 * @param aSuccessList success list
	 * @param aErrorList error list
	 * @return filled TO
	 */
	public BCigdPpasGetCarModelVersionDetailsResponseTO fillPpasGetCarModelVersionDetailsResponseTO(
			BCigdPpasGetCarModelVersionDetailsResponseTO aGetCarModelVersionDetailsResponseTO,
			BCiPpasStudyIdentificationTO aStudyIdentificationTO,
			List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> aSuccessList,
			List<BCiLcdv16ErrorTO> aErrorList) {

		aGetCarModelVersionDetailsResponseTO.setStudyIdentification(aStudyIdentificationTO);
		aGetCarModelVersionDetailsResponseTO.setCarModelVersionsResolutionSuccessList(aSuccessList);
		aGetCarModelVersionDetailsResponseTO.setVersionResolutionErrors(aErrorList);

		return aGetCarModelVersionDetailsResponseTO;
	}

	/**
	 * Fills {@link BCiPpasStudyIdentificationTO}
	 *
	 * @param aStudyIdentificationTO TO to fill
	 * @param aProtocolCode protocol code
	 * @param aStudyCode study code
	 * @return filled TO
	 */
	public BCigdPpasStudyIdentificationTO fillPpasStudyIdentificationTO(
			BCigdPpasStudyIdentificationTO aStudyIdentificationTO,
			String aProtocolCode,
			String aStudyCode) {

		aStudyIdentificationTO.setProtocolId(aProtocolCode);
		aStudyIdentificationTO.setStudyId(aStudyCode);

		return aStudyIdentificationTO;
	}

	/**
	 * Fills {@link BCiPpasStudySubmissionErrorTO}
	 *
	 * @param aStudySubmissionErrorTO TO to fill
	 * @param aStudyIdentificationTO study identification TO
	 * @param aErrorCode error code
	 * @param aErrorMessage error message
	 * @return filled TO
	 */
	public BCigdPpasStudySubmissionErrorTO fillPpasStudySubmissionErrorTO(
			BCigdPpasStudySubmissionErrorTO aStudySubmissionErrorTO,
			BCiPpasStudyIdentificationTO aStudyIdentificationTO,
			String aErrorCode,
			String aErrorMessage) {

		aStudySubmissionErrorTO.setStudyIdentification(aStudyIdentificationTO);
		aStudySubmissionErrorTO.setCode(aErrorCode);
		aStudySubmissionErrorTO.setDescription(aErrorMessage);

		return aStudySubmissionErrorTO;
	}

	/**
	 * Fills {@link BCiLcdv16ErrorTO}
	 *
	 * @param aLcdv16ErrorTO TO to fill
	 * @param aLcdv16Code lcdv 16 code
	 * @param aErrorCode error code
	 * @param aErrorMessage error message
	 * @return filled TO
	 */
	public BCigdLcdv16ErrorTO fillLcdv16ErrorTO(
			BCigdLcdv16ErrorTO aLcdv16ErrorTO,
			String aLcdv16Code,
			String aErrorCode,
			String aErrorMessage) {

		aLcdv16ErrorTO.setLcdv16Code(aLcdv16Code);
		aLcdv16ErrorTO.setCode(aErrorCode);
		aLcdv16ErrorTO.setDescription(aErrorMessage);

		return aLcdv16ErrorTO;
	}

}

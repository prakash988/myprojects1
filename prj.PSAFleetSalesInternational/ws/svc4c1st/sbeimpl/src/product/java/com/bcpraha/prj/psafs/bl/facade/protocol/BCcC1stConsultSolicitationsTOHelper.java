package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stErrorTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stProtocolRequestCarModelTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stProtocolRequestSolicitationInfoTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stProtocolRequestSolicitationTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stErrorTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stProtocolRequestCarModelTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stProtocolRequestSolicitationInfoTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stProtocolRequestSolicitationTO;

/**
 * <p>
 * Title: {@link BCcC1stConsultSolicitationsTOHelper}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitations TO Helper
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
@Component
public class BCcC1stConsultSolicitationsTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiC1stConsultSolicitationsResponseTO}
	 *
	 * @param aConsultSolicitationsResponseTO TO to fill
	 * @param aBrand brand
	 * @param aCountryIso2Code country iso 2 code
	 * @param aExternalDealerCode external dealer code
	 * @param aExternalC1stCustomerIdent external c 1 st customer ident
	 * @param aCustomerNationalIdent customer national ident
	 * @param aPartialResponse partial response
	 * @param aProfitabilityStudyList profitability study list
	 * @param aErrorList error list
	 * @return filled TO
	 */
	public BCigdC1stConsultSolicitationsResponseTO fillConsultSolicitationsResponseTO(
			BCigdC1stConsultSolicitationsResponseTO aConsultSolicitationsResponseTO,
			BCnStellantisBrand aBrand,
			String aCountryIso2Code,
			String aExternalDealerCode,
			String aExternalC1stCustomerIdent,
			String aCustomerNationalIdent,
			boolean aPartialResponse,
			List<BCiC1stProtocolRequestSolicitationTO> aProfitabilityStudyList,
			List<BCiC1stErrorTO> aErrorList) {

		aConsultSolicitationsResponseTO.setBrand(aBrand);
		aConsultSolicitationsResponseTO.setCountryIso2Code(aCountryIso2Code);
		aConsultSolicitationsResponseTO.setExternalDealerCode(aExternalDealerCode);
		aConsultSolicitationsResponseTO.setExternalC1stCustomerIdent(aExternalC1stCustomerIdent);
		aConsultSolicitationsResponseTO.setCustomerNationalIdent(aCustomerNationalIdent);
		aConsultSolicitationsResponseTO.setPartialResponse(aPartialResponse);

		aConsultSolicitationsResponseTO.setProfitabilityStudyList(aProfitabilityStudyList);
		aConsultSolicitationsResponseTO.setErrorList(aErrorList);

		return aConsultSolicitationsResponseTO;
	}

	/**
	 * Fills {@link BCiC1stProtocolRequestSolicitationTO}
	 *
	 * @param aProfitabilityStudyTO TO to fill
	 * @param aProfitabilityStudyInfoTO profitability study info to
	 * @param aProtocolRequestCarModelList protocol request car model list
	 * @return filled TO
	 */
	public BCigdC1stProtocolRequestSolicitationTO fillProtocolRequestSolicitationTO(
			BCigdC1stProtocolRequestSolicitationTO aProfitabilityStudyTO,
			BCiC1stProtocolRequestSolicitationInfoTO aProfitabilityStudyInfoTO,
			List<BCiC1stProtocolRequestCarModelTO> aProtocolRequestCarModelList) {

		aProfitabilityStudyTO.setProfitabilityStudyInfo(aProfitabilityStudyInfoTO);
		aProfitabilityStudyTO.setProtocolRequestCarModelList(aProtocolRequestCarModelList);

		return aProfitabilityStudyTO;
	}

	/**
	 * Fills {@link BCiC1stProtocolRequestSolicitationInfoTO}
	 *
	 * @param aProfitabilityStudyInfoTO TO to fill
	 * @param aProtocolRequestSolicitationEO protocol request solicitation eo
	 * @return filled TO
	 */
	public BCigdC1stProtocolRequestSolicitationInfoTO fillProtocolRequestSolicitationInfoTO(
			BCigdC1stProtocolRequestSolicitationInfoTO aProfitabilityStudyInfoTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {

		BCcProtocolEO protocolEO = aProtocolRequestSolicitationEO.getProtocol();

		aProfitabilityStudyInfoTO.setProtocolCode(protocolEO.getProtocolCode());
		aProfitabilityStudyInfoTO.setPromoCode(aProtocolRequestSolicitationEO.getPromoCode());
		aProfitabilityStudyInfoTO.setProtocolRequestState(aProtocolRequestSolicitationEO.getProtocolRequestState());
		aProfitabilityStudyInfoTO.setProfitabilityStudyComment(aProtocolRequestSolicitationEO.getComment());

		return aProfitabilityStudyInfoTO;
	}

	/**
	 * Fills {@link BCiC1stProtocolRequestCarModelTO}
	 *
	 * @param aProtocolRequestCarModelTO TO to fill
	 * @param aProtocolRequestCarModelEO protocol request car model eo
	 * @return filled TO
	 */
	public BCigdC1stProtocolRequestCarModelTO fillProtocolRequestCarModelTO(
			BCigdC1stProtocolRequestCarModelTO aProtocolRequestCarModelTO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcCarModelEO carModelEO = resolveCarModel(aProtocolRequestCarModelEO);
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		BigDecimal approvedDiscount = null;
		if (BCnProtocolRequestState.APPROVED.equals(protocolRequestEO.getProtocolRequestState())
				&& BCnProtocolRequestCarModelState.ACCEPTED.equals(aProtocolRequestCarModelEO.getState())) {
			approvedDiscount = aProtocolRequestCarModelEO.getRequestedDiscount();
		}

		BCnProtocolRequestCarModelState protocolRequestCarModelState;
		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState)
				|| BCnProtocolRequestState.INITIALIZATION.equals(protocolRequestState)
				|| BCnProtocolRequestState.WAITING.equals(protocolRequestState)
				|| BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
			protocolRequestCarModelState = BCnProtocolRequestCarModelState.PENDING;
		}
		else if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState)) {
			protocolRequestCarModelState = aProtocolRequestCarModelEO.getState();
		}
		else if (BCnProtocolRequestState.REJECTED.equals(protocolRequestState)) {
			protocolRequestCarModelState = BCnProtocolRequestCarModelState.REJECTED;
		}
		else {
			throw new IllegalStateException("Unknown protocol request state [" + protocolRequestState + "]!");
		}

		aProtocolRequestCarModelTO.setCarModelName(carModelEO == null ? null : carModelEO.getCarModelName());
		aProtocolRequestCarModelTO.setDiscountComment(aProtocolRequestCarModelEO.getComment());
		aProtocolRequestCarModelTO.setCarCount(BCsCommonUtils.coalesce(
				aProtocolRequestCarModelEO.getRequestedCarCount(),
				aProtocolRequestCarModelEO.getOriginalRequestedCarCount(),
				0));
		aProtocolRequestCarModelTO.setRequestDiscount(aProtocolRequestCarModelEO.getOriginalRequestedDiscount());
		aProtocolRequestCarModelTO.setApprovedDiscount(approvedDiscount);
		aProtocolRequestCarModelTO.setProtocolRequestCarModelState(protocolRequestCarModelState);
		aProtocolRequestCarModelTO.setProtocolRequestCarModelValidSince(aProtocolRequestCarModelEO.getValidSince());

		return aProtocolRequestCarModelTO;
	}

	/**
	 * Fills {@link BCiC1stErrorTO}
	 *
	 * @param aErrorTO TO to fill
	 * @param aErrorCode error code
	 * @param aErrorDescription error description
	 * @return filled TO
	 */
	public BCigdC1stErrorTO fillErrorTO(BCigdC1stErrorTO aErrorTO, String aErrorCode, String aErrorDescription) {
		aErrorTO.setErrorCode(aErrorCode);
		aErrorTO.setErrorDescription(aErrorDescription);
		return aErrorTO;
	}

	private BCcCarModelEO resolveCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcCarModelEO carModelEO;
		if (aProtocolRequestCarModelEO.getCarModel() != null) {
			carModelEO = aProtocolRequestCarModelEO.getCarModel();
		}
		else if (aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel() != null) {
			carModelEO = aProtocolRequestCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
		}
		else if (aProtocolRequestCarModelEO.getProtocolCarModel() != null) {
			carModelEO = aProtocolRequestCarModelEO.getProtocolCarModel().getProtocolBaseConditionCarModel().getCarModel();
		}
		else {
			carModelEO = null;
		}

		return carModelEO;
	}
}

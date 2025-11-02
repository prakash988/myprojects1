package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcBrandCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcConsultSolicitationsRequestCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcConsultSolicitationsResponseCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcDiscountRequestCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcDiscountRequestStateCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcErrorCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcSolicitationCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcSolicitationInfoCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcSolicitationStateCO;

/**
 * <p>
 * Title: {@link BCcC1stConsultSolicitationsCOTOHelper}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitation CO TO Helper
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
public class BCcC1stConsultSolicitationsCOTOHelper {

	/**
	 * @param aCo co
	 * @return BCiC1stConsultSolicitationsRequestTO
	 */
	public BCiC1stConsultSolicitationsRequestTO toTO(BCcConsultSolicitationsRequestCO aCo) {
		BCigdC1stConsultSolicitationsRequestTO to = new BCcgdC1stConsultSolicitationsRequestTO();
		return fillC1stConsultSolicitationsRequestTO(to, aCo);
	}

	private BCigdC1stConsultSolicitationsRequestTO fillC1stConsultSolicitationsRequestTO(
			BCigdC1stConsultSolicitationsRequestTO aTo,
			BCcConsultSolicitationsRequestCO aCo) {

		aTo.setBrand(toTO(aCo.getBrand()));
		aTo.setExternalDealerCode(aCo.getDealerNumber());
		aTo.setCountryIso2Code(aCo.getCountry());
		aTo.setCreatedAtStartDate(aCo.getMinimalCreationDate());
		aTo.setProtocolRequestState(toTO(aCo.getSolicitationState()));
		aTo.setExternalC1stCustomerIdent(aCo.getC1stCustomerId());
		aTo.setCustomerNationalIdent(aCo.getCustomerNationalId());
		return aTo;
	}

	/**
	 * @param aTo to
	 * @return BCcConsultSolicitationsResponseCO
	 */
	public BCcConsultSolicitationsResponseCO toCO(BCiC1stConsultSolicitationsResponseTO aTo) {
		BCcConsultSolicitationsResponseCO co = new BCcConsultSolicitationsResponseCO();
		return fillProtocolConditionsForVersionsResponseCO(co, aTo);
	}

	private BCcConsultSolicitationsResponseCO fillProtocolConditionsForVersionsResponseCO(
			BCcConsultSolicitationsResponseCO aCo,
			BCiC1stConsultSolicitationsResponseTO aTo) {

		aCo.setDealerNumber(aTo.getExternalDealerCode());
		aCo.setCountry(aTo.getCountryIso2Code());
		aCo.setBrand(toCO(aTo.getBrand()));
		aCo.setCustomerNationalId(aTo.getCustomerNationalIdent());
		aCo.setC1stCustomerId(aTo.getExternalC1stCustomerIdent());
		aCo.setPartialResponse(aTo.isPartialResponse());
		aCo.setSolicitationList(aTo.getProfitabilityStudyList() == null
				? null
				: aTo.getProfitabilityStudyList().stream().map(this::toCO).collect(Collectors.toList()));
		aCo.setErrorList(aTo.getErrorList() == null
				? null
				: aTo.getErrorList().stream().map(this::toCO).collect(Collectors.toList()));
		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcSolicitationCO
	 */
	public BCcSolicitationCO toCO(BCiC1stProtocolRequestSolicitationTO aTo) {
		BCcSolicitationCO co = new BCcSolicitationCO();
		return fillSolicitationCO(co, aTo);
	}

	private BCcSolicitationCO fillSolicitationCO(
			BCcSolicitationCO aCo,
			BCiC1stProtocolRequestSolicitationTO aTo) {

		aCo.setSolicitationInfo(toCO(aTo.getprofitabilityStudyInfo()));
		aCo.setDiscountRequestList(aTo.getProtocolRequestCarModelList() == null
				? null
				: aTo.getProtocolRequestCarModelList().stream().map(this::toCO).collect(Collectors.toList()));

		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcSolicitationInfoCO
	 */
	public BCcSolicitationInfoCO toCO(BCiC1stProtocolRequestSolicitationInfoTO aTo) {
		BCcSolicitationInfoCO co = new BCcSolicitationInfoCO();
		return fillSolicitationInfoCO(co, aTo);
	}

	private BCcSolicitationInfoCO fillSolicitationInfoCO(
			BCcSolicitationInfoCO aCo,
			BCiC1stProtocolRequestSolicitationInfoTO aTo) {

		aCo.setPromoCode(aTo.getPromoCode());
		aCo.setSolicitationComment(aTo.getProfitabilityStudyComment());
		aCo.setProtocolId(aTo.getProtocolCode());
		aCo.setSolicitationState(toCO(aTo.getProtocolRequestState()));

		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcDiscountRequestCO
	 */
	public BCcDiscountRequestCO toCO(BCiC1stProtocolRequestCarModelTO aTo) {
		BCcDiscountRequestCO co = new BCcDiscountRequestCO();
		return fillDiscountRequestCO(co, aTo);
	}

	private BCcDiscountRequestCO fillDiscountRequestCO(
			BCcDiscountRequestCO aCo,
			BCiC1stProtocolRequestCarModelTO aTo) {

		aCo.setCarModelName(aTo.getCarModelName());
		aCo.setVolume(aTo.getCarCount());
		aCo.setRequestDiscount(aTo.getRequestDiscount());
		aCo.setDiscountComment(aTo.getDiscountComment());
		aCo.setDiscountRequestState(toCO(aTo.getProtocolRequestCarModelState()));
		aCo.setDiscountValidSince(aTo.getProtocolRequestCarModelValidSince());
		aCo.setApprovedDiscount(aTo.getApprovedDiscount());

		return aCo;
	}

	/**
	 * @param aTo to
	 * @return BCcErrorCO
	 */
	public BCcErrorCO toCO(BCiC1stErrorTO aTo) {
		BCcErrorCO co = new BCcErrorCO();
		return fillErrorCO(co, aTo);
	}

	private BCcErrorCO fillErrorCO(
			BCcErrorCO aCo,
			BCiC1stErrorTO aTo) {

		aCo.setErrorCode(aTo.getErrorCode());
		aCo.setErrorDescription(aTo.getErrorDescription());
		return aCo;
	}

	/**
	 * @param aStellantisBrand stellantis brand
	 * @return BCcBrandCO
	 */
	public BCcBrandCO toCO(BCnStellantisBrand aStellantisBrand) {
		switch (aStellantisBrand) {
		case PEUGEOT:
			return BCcBrandCO.AP;
		case CITROEN:
			return BCcBrandCO.AC;
		case OPEL_VAUXHALL:
		case OPEL:
		case VAUXHALL:
			return BCcBrandCO.OV;
		case DS:
			return BCcBrandCO.DS;
		case FIAT:
			return BCcBrandCO.FT;
		case ABARTH:
			return BCcBrandCO.AH;
		case JEEP:
			return BCcBrandCO.JE;
		case ALFA_ROMEO:
			return BCcBrandCO.AR;
		case LANCIA:
			return BCcBrandCO.LA;
		case FIAT_PROFESSIONAL:
			return BCcBrandCO.FO;

		default:
			throw new IllegalStateException("Unexpected value: " + aStellantisBrand);
		}
	}

	/**
	 * @param aBrand brand
	 * @return BCnStellantisBrand
	 */
	public BCnStellantisBrand toTO(BCcBrandCO aBrand) {
		switch (aBrand) {
		case AP:
			return BCnStellantisBrand.PEUGEOT;
		case AC:
			return BCnStellantisBrand.CITROEN;
		case DS:
			return BCnStellantisBrand.DS;
		case OV:
			return BCnStellantisBrand.OPEL_VAUXHALL;
		case FT:
			return BCnStellantisBrand.FIAT;
		case AH:
			return BCnStellantisBrand.ABARTH;
		case JE:
			return BCnStellantisBrand.JEEP;
		case AR:
			return BCnStellantisBrand.ALFA_ROMEO;
		case LA:
			return BCnStellantisBrand.LANCIA;
		case FO:
			return BCnStellantisBrand.FIAT_PROFESSIONAL;
		default:
			throw new IllegalStateException("Unexpected value: " + aBrand);
		}
	}

	/**
	 * @param aProtocolRequestState protocol request state
	 * @return BCcSolicitationStateCO
	 */
	public BCcSolicitationStateCO toCO(BCnProtocolRequestState aProtocolRequestState) {
		if (aProtocolRequestState == null) {
			return null;
		}
		switch (aProtocolRequestState) {
		case CREATED:
		case INITIALIZATION:
			return BCcSolicitationStateCO.WAITING_FOR_ASSIGNMENT;
		case WAITING:
		case WAITING_FOR_FINANCE:
		case APPROVED_BY_FINANCE:
		case DENIED_BY_FINANCE:
			return BCcSolicitationStateCO.IN_PROGRESS;
		case APPROVED:
			return BCcSolicitationStateCO.ACCEPTED;
		case REJECTED:
			return BCcSolicitationStateCO.REJECTED;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolRequestState);
		}
	}

	/**
	 * @param aProfitabilityStudyState profitability study state
	 * @return BCnProtocolRequestState
	 */
	public BCnProtocolRequestState toTO(BCcSolicitationStateCO aProfitabilityStudyState) {
		if (aProfitabilityStudyState == null) {
			return null;
		}
		switch (aProfitabilityStudyState) {
		case WAITING_FOR_ASSIGNMENT:
			return BCnProtocolRequestState.CREATED;
		case IN_PROGRESS:
			return BCnProtocolRequestState.WAITING;
		case REJECTED:
			return BCnProtocolRequestState.REJECTED;
		case ACCEPTED:
			return BCnProtocolRequestState.APPROVED;
		default:
			throw new IllegalStateException("Unexpected value: " + aProfitabilityStudyState);
		}
	}

	/**
	 * @param aProtocolRequestCarModelState protocol request car model state
	 * @return BCcDiscountRequestStateCO
	 */
	public BCcDiscountRequestStateCO toCO(BCnProtocolRequestCarModelState aProtocolRequestCarModelState) {
		if (aProtocolRequestCarModelState == null) {
			return null;
		}
		switch (aProtocolRequestCarModelState) {
		case NONE:
			return BCcDiscountRequestStateCO.NONE;
		case PENDING:
			return BCcDiscountRequestStateCO.PENDING;
		case ACCEPTED:
			return BCcDiscountRequestStateCO.ACCEPTED;
		case REJECTED:
			return BCcDiscountRequestStateCO.REJECTED;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolRequestCarModelState);
		}
	}

}

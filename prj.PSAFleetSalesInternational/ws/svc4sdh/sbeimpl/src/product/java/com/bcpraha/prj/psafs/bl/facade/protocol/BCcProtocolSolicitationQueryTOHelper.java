package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdProtocolCarModelDiscountDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerAddressTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerBranchTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiProtocolCarModelDiscountDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationStateTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdProtocolCarModelDiscountDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerAddressTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerBranchTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationStateTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCigdSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnProtocolCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationCustomerType;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationDiscountState;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationState;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCigdSolicitationDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCigdSolicitationQueryResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationQueryResponseType;
import com.bcpraha.lib.ws.soap.BCsWsSoapUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationQueryTOHelper}
 * </p>
 * <p>
 * Description: Protocol Solicitation Query TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.12.2020 14:54
 */
@Component
public class BCcProtocolSolicitationQueryTOHelper {

	/**
	 * Fill {@link BCigdPsaErrorTO}
	 *
	 * @param aSolicitationQueryErrorTO the solicitation query error to
	 * @param aErrorCode the error code
	 * @return Filled TO
	 */
	public BCigdPsaErrorTO<BCnSolicitationQueryErrorCode> fillSolicitationQueryErrorTO(
			BCigdPsaErrorTO<BCnSolicitationQueryErrorCode> aSolicitationQueryErrorTO,
			BCnSolicitationQueryErrorCode aErrorCode) {
		aSolicitationQueryErrorTO.setErrorCode(aErrorCode);
		aSolicitationQueryErrorTO.setDetailMessage(aErrorCode.getDefaultMessage());
		return aSolicitationQueryErrorTO;
	}

	/**
	 * Fill {@link com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationQueryResponseTO}
	 *
	 * @param aSolicitationQueryResponseTO the solicitation query response to
	 * @param aResponseType the response type
	 * @param aResponseSolicitationList the response solicitation list
	 * @return Filled TO
	 */
	public BCigdSolicitationQueryResponseTO fillSolicitationQueryResponseTO(
			BCigdSolicitationQueryResponseTO aSolicitationQueryResponseTO,
			BCnSolicitationQueryResponseType aResponseType,
			List<BCiSolicitationDetailTO> aResponseSolicitationList) {

		aSolicitationQueryResponseTO.setResponseType(aResponseType);
		aSolicitationQueryResponseTO.setResponseSolicitations(aResponseSolicitationList);

		return aSolicitationQueryResponseTO;
	}

	/**
	 * Fill {@link BCiSolicitationDetailTO}
	 *
	 * @param aSolicitationDetailTO the solicitation detail to
	 * @param aProtocolRequestSolicitationEO the protocol request solicitation eo
	 * @param aSolicitationStateTO the solicitation state to
	 * @return Filled TO
	 */
	public BCigdSolicitationDetailTO fillSolicitationDetailTO(
			BCigdSolicitationDetailTO aSolicitationDetailTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCiSolicitationStateTO aSolicitationStateTO) {

		BCiSolicitationCustomerTO solicitationCustomerTO = fillSolicitationCustomerTO(
				new BCcgdSolicitationCustomerTO(),
				aProtocolRequestSolicitationEO.getProtocol().getCustomer());
		BCiSolicitationCustomerCarPoolTO solicitationCustomerCarPoolTO = fillSolicitationCustomerCarPoolTO(
				new BCcgdSolicitationCustomerCarPoolTO(),
				aProtocolRequestSolicitationEO.getProtocolRequestCarPoolProfile());

		BCcProtocolRequestDealerPersonEO protocolRequestDealerPersonEO = aProtocolRequestSolicitationEO.getProtocolRequestDealerPersonCollection().stream()
				.findFirst()
				.orElse(null);

		BCiSolicitationDealerPersonTO solicitationDealerPersonTO =
				protocolRequestDealerPersonEO != null ? fillSolicitationDealerPersonTO(
						new BCcgdSolicitationDealerPersonTO(),
						protocolRequestDealerPersonEO) : null;

		BCiSolicitationFinancingTO solicitationFinancingTO = fillSolicitationFinancingTO(
				new BCcgdSolicitationFinancingTO(),
				aProtocolRequestSolicitationEO);

		BCiSolicitationTechnicalInfoTO solicitationTechnicalInfoTO = fillSolicitationTechnicalInfoTO(
				new BCcgdSolicitationTechnicalInfoTO(),
				aProtocolRequestSolicitationEO);

		List<BCiSolicitationCustomerContactPersonTO> solicitationCustomerContactPersonList = aProtocolRequestSolicitationEO.getProtocolRequestContactPersonCollection().stream()
				.map(e -> fillSolicitationCustomerContactPersonTO(new BCcgdSolicitationCustomerContactPersonTO(), e))
				.collect(Collectors.toList());

		List<BCiProtocolCarModelDiscountDetailTO> protocolCarModelDiscountDetailList = aProtocolRequestSolicitationEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> {
					if (!BCnProtocolRequestCarModelState.NONE.equals(e.getState())) {
						return true;
					}
					return e.getOriginalRequestedDiscount() != null || e.getOriginalRequestedCarCount() != null
							|| e.getOriginalRequestedDiscountType() != null;
				})
				.map(e -> fillSolicitationCarModelDiscountTO(new BCcgdProtocolCarModelDiscountDetailTO(), e))
				.collect(Collectors.toList());

		aSolicitationDetailTO.setDealerPerson(solicitationDealerPersonTO);
		aSolicitationDetailTO.setCustomer(solicitationCustomerTO);
		aSolicitationDetailTO.setContactPersonList(solicitationCustomerContactPersonList);
		aSolicitationDetailTO.setCustomerCarPool(solicitationCustomerCarPoolTO);
		aSolicitationDetailTO.setFinancing(solicitationFinancingTO);
		aSolicitationDetailTO.setTechnicalInformation(solicitationTechnicalInfoTO);
		aSolicitationDetailTO.setPromoCode(aProtocolRequestSolicitationEO.getPromoCode());
		aSolicitationDetailTO.setDiscountDemands(protocolCarModelDiscountDetailList);
		aSolicitationDetailTO.setState(aSolicitationStateTO);

		return aSolicitationDetailTO;
	}

	/**
	 * Fill {@link BCiSolicitationStateTO}
	 *
	 * @param aSolicitationStateTO the solicitation state to
	 * @param aProtocolRequestSolicitationEO the protocol request solicitation eo
	 * @param aSolicitationState the solicitation state
	 * @return Filled TO
	 */
	public BCigdSolicitationStateTO fillSolicitationStateTO(
			BCigdSolicitationStateTO aSolicitationStateTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCnSolicitationState aSolicitationState) {

		BCcProtocolEO protocolEO = aProtocolRequestSolicitationEO.getProtocol();

		String refuseReason = aProtocolRequestSolicitationEO.getProtocolRequestCarModelCollection().stream()
				.filter(e -> BCnProtocolRequestCarModelState.REJECTED.equals(e.getState()))
				.filter(e -> StringUtils.isNotEmpty(e.getComment()))
				.map(e -> {
					BCcCarModelEO carModelEO = resolveCarModel(e);
					return carModelEO == null ? StringUtils.EMPTY : carModelEO.getCarModelName() + " " + e.getComment();
				})
				.collect(Collectors.joining(", "));

		aSolicitationStateTO.setProtocolCode(protocolEO.getProtocolCode());
		aSolicitationStateTO.setRefuseReason(StringUtils.isEmpty(refuseReason) ? null : refuseReason);
		aSolicitationStateTO.setSolicitationPartnerConsultationComment(aProtocolRequestSolicitationEO.getComment());
		aSolicitationStateTO.setSolicitationState(aSolicitationState);

		return aSolicitationStateTO;
	}

	/**
	 * Fill {@link BCiSolicitationCustomerContactPersonTO}
	 *
	 * @param aSolicitationCustomerContactPerson the solicitation customer contact person
	 * @param aProtocolRequestContactPersonEO the protocol request contact person eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerContactPersonTO fillSolicitationCustomerContactPersonTO(
			BCigdSolicitationCustomerContactPersonTO aSolicitationCustomerContactPerson,
			BCcProtocolRequestContactPersonEO aProtocolRequestContactPersonEO) {

		aSolicitationCustomerContactPerson.setCustomerContactOrder(aProtocolRequestContactPersonEO.getSortOrder());
		aSolicitationCustomerContactPerson.setEmail(aProtocolRequestContactPersonEO.getEmail());
		aSolicitationCustomerContactPerson.setFirstName(aProtocolRequestContactPersonEO.getFirstName());
		aSolicitationCustomerContactPerson.setJobName(aProtocolRequestContactPersonEO.getJobName());
		aSolicitationCustomerContactPerson.setMobileNumber(aProtocolRequestContactPersonEO.getMobile());
		aSolicitationCustomerContactPerson.setPhoneNumber(aProtocolRequestContactPersonEO.getPhone());
		aSolicitationCustomerContactPerson.setSalutation(aProtocolRequestContactPersonEO.getSalutation());
		aSolicitationCustomerContactPerson.setSurname(aProtocolRequestContactPersonEO.getLastName());

		return aSolicitationCustomerContactPerson;
	}

	/**
	 * Fill {@link BCiSolicitationCustomerTO}
	 *
	 * @param aSolicitationCustomerTO the solicitation customer to
	 * @param aCustomerEO the customer eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerTO fillSolicitationCustomerTO(
			BCigdSolicitationCustomerTO aSolicitationCustomerTO,
			BCcCustomerEO aCustomerEO) {

		BCnSolicitationCustomerType solicitationCustomerType = aCustomerEO.getCustomerType().isCustomer()
				? BCnSolicitationCustomerType.CUSTOMER
				: BCnSolicitationCustomerType.PROSPECT;

		BCigdSolicitationCustomerAddressTO solicitationCustomerAddressTO = fillSolicitationCustomerAddressTO(
				new BCcgdSolicitationCustomerAddressTO(),
				aCustomerEO);
		BCigdSolicitationCustomerBranchTO solicitationCustomerBranchTO = fillSolicitationCustomerBranchTO(
				new BCcgdSolicitationCustomerBranchTO(),
				aCustomerEO);

		aSolicitationCustomerTO.setBranche(solicitationCustomerBranchTO);
		aSolicitationCustomerTO.setCommercialName(aCustomerEO.getCustomerCommercialName());
		aSolicitationCustomerTO.setCustomerAddress(solicitationCustomerAddressTO);
		aSolicitationCustomerTO.setCustomerType(solicitationCustomerType);
		aSolicitationCustomerTO.setEmployeeCount(aCustomerEO.getEmployeeCount());
		aSolicitationCustomerTO.setFaxNumber(aCustomerEO.getFax());
		aSolicitationCustomerTO.setLegalName(aCustomerEO.getCustomerLegalName());
		aSolicitationCustomerTO.setNationalIdentificationCode(aCustomerEO.getCustomerNationalIdent());
		aSolicitationCustomerTO.setPhoneNumber(aCustomerEO.getPhone());

		return aSolicitationCustomerTO;
	}

	/**
	 * Fill {@link BCiSolicitationCustomerTO}
	 *
	 * @param aSolicitationCustomerAddressTO the solicitation customer address to
	 * @param aCustomerEO the customer eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerAddressTO fillSolicitationCustomerAddressTO(
			BCigdSolicitationCustomerAddressTO aSolicitationCustomerAddressTO,
			BCcCustomerEO aCustomerEO) {

		BCcCountryEO countryEO = aCustomerEO.getCountry();

		aSolicitationCustomerAddressTO.setCity(aCustomerEO.getCity());
		aSolicitationCustomerAddressTO.setCountryIso2Code(countryEO != null ? countryEO.getIso2Code() : null);
		aSolicitationCustomerAddressTO.setProvince(aCustomerEO.getProvince());
		aSolicitationCustomerAddressTO.setStreet1(aCustomerEO.getCustomerAddress1());
		aSolicitationCustomerAddressTO.setStreet2(aCustomerEO.getCustomerAddress2());
		aSolicitationCustomerAddressTO.setZipCode(aCustomerEO.getZip());

		return aSolicitationCustomerAddressTO;
	}

	/**
	 * Fill {@link com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerBranchTO}
	 *
	 * @param aSolicitationCustomerBranchTO the solicitation customer branch to
	 * @param aCustomerEO the customer eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerBranchTO fillSolicitationCustomerBranchTO(
			BCigdSolicitationCustomerBranchTO aSolicitationCustomerBranchTO,
			BCcCustomerEO aCustomerEO) {

		BCcCustomerBranchEO customerBranchEO = aCustomerEO.getCustomerBranch();

		aSolicitationCustomerBranchTO.setBrancheCode(customerBranchEO != null ? customerBranchEO.getExternalItemCodeOrDefault() : null);
		aSolicitationCustomerBranchTO.setBrancheName(customerBranchEO != null ? customerBranchEO.getCustomerBranchName() : null);

		return aSolicitationCustomerBranchTO;
	}

	/**
	 * Fill {@link BCiSolicitationCustomerCarPoolTO}
	 *
	 * @param aSolicitationCustomerCarPoolTO the solicitation customer car pool to
	 * @param aProtocolRequestCarPoolProfileEO the protocol request car pool profile eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerCarPoolTO fillSolicitationCustomerCarPoolTO(
			BCigdSolicitationCustomerCarPoolTO aSolicitationCustomerCarPoolTO,
			BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfileEO) {

		List<BCiSolicitationCustomerCarPoolBrandSegmentTO> brandSegmentList;
		if (aProtocolRequestCarPoolProfileEO == null) {
			brandSegmentList = Collections.emptyList();
		}
		else {
			brandSegmentList = aProtocolRequestCarPoolProfileEO.getProtocolRequestCarPoolCollection().stream()
					.map(e -> fillSolicitationCustomerCarPoolBrandSegmentTO(
							new BCcgdSolicitationCustomerCarPoolBrandSegmentTO(),
							e))
					.collect(Collectors.toList());
		}

		aSolicitationCustomerCarPoolTO.setBrandSegments(brandSegmentList);
		aSolicitationCustomerCarPoolTO.setCommentForZeroTotalCarCountReason(
				aProtocolRequestCarPoolProfileEO != null ? aProtocolRequestCarPoolProfileEO.getZeroTotalCountReason() : null);
		aSolicitationCustomerCarPoolTO.setTotalCarCount(
				aProtocolRequestCarPoolProfileEO != null ? aProtocolRequestCarPoolProfileEO.getTotalCarCount() : null);

		return aSolicitationCustomerCarPoolTO;
	}

	/**
	 * Fill {@link BCiSolicitationCustomerCarPoolBrandSegmentTO}
	 *
	 * @param aSolicitationCustomerCarPoolBrandSegmentTO the solicitation customer car pool brand segment to
	 * @param aProtocolRequestCarPoolEO the protocol request car pool eo
	 * @return Filled TO
	 */
	public BCigdSolicitationCustomerCarPoolBrandSegmentTO fillSolicitationCustomerCarPoolBrandSegmentTO(
			BCigdSolicitationCustomerCarPoolBrandSegmentTO aSolicitationCustomerCarPoolBrandSegmentTO,
			BCcProtocolRequestCarPoolEO aProtocolRequestCarPoolEO) {

		BCcCarBrandEO carBrandEO = aProtocolRequestCarPoolEO.getCarBrand();

		aSolicitationCustomerCarPoolBrandSegmentTO.setBrand(
				carBrandEO != null ? carBrandEO.getExternalItemCodeOrDefault() : aProtocolRequestCarPoolEO.getCarBrandName());
		aSolicitationCustomerCarPoolBrandSegmentTO.setLightCommercialCarCount(aProtocolRequestCarPoolEO.getCommercialCarCount());
		aSolicitationCustomerCarPoolBrandSegmentTO.setPassengerCarCount(aProtocolRequestCarPoolEO.getPassengerCarCount());
		aSolicitationCustomerCarPoolBrandSegmentTO.setTotalCarCount(aProtocolRequestCarPoolEO.getTotalCarCount());

		return aSolicitationCustomerCarPoolBrandSegmentTO;
	}

	/**
	 * Fill {@link BCiSolicitationDealerPersonTO}
	 *
	 * @param aSolicitationDealerPersonTO the solicitation dealer person to
	 * @param aProtocolRequestDealerPersonEO the protocol request dealer person eo
	 * @return Filled TO
	 */
	public BCigdSolicitationDealerPersonTO fillSolicitationDealerPersonTO(
			BCigdSolicitationDealerPersonTO aSolicitationDealerPersonTO,
			BCcProtocolRequestDealerPersonEO aProtocolRequestDealerPersonEO) {

		aSolicitationDealerPersonTO.setPersonalRpiCode(aProtocolRequestDealerPersonEO.getDealerPersonIdent());
		aSolicitationDealerPersonTO.setFirstName(aProtocolRequestDealerPersonEO.getFirstName());
		aSolicitationDealerPersonTO.setSurname(aProtocolRequestDealerPersonEO.getLastName());
		aSolicitationDealerPersonTO.setPhoneNumber(aProtocolRequestDealerPersonEO.getPhone());
		aSolicitationDealerPersonTO.setEmail(aProtocolRequestDealerPersonEO.getEmail());

		return aSolicitationDealerPersonTO;
	}

	/**
	 * Fill {@link BCiSolicitationFinancingTO}
	 *
	 * @param aSolicitationFinancingTO the solicitation financing to
	 * @param aProtocolRequestSolicitationEO the protocol request solicitation eo
	 * @return Filled TO
	 */
	public BCigdSolicitationFinancingTO fillSolicitationFinancingTO(
			BCigdSolicitationFinancingTO aSolicitationFinancingTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {

		aSolicitationFinancingTO.setFinancingMode(aProtocolRequestSolicitationEO.getFinancingModeName());
		aSolicitationFinancingTO.setUsedPsaFinancing(aProtocolRequestSolicitationEO.isStellantisFinancing());

		return aSolicitationFinancingTO;
	}

	/**
	 * Fill {@link BCiSolicitationTechnicalInfoTO}
	 *
	 * @param aSolicitationTechnicalInfoTO the solicitation technical info to
	 * @param aProtocolRequestSolicitationEO the protocol request solicitation eo
	 * @return Filled TO
	 */
	public BCigdSolicitationTechnicalInfoTO fillSolicitationTechnicalInfoTO(
			BCigdSolicitationTechnicalInfoTO aSolicitationTechnicalInfoTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {

		String psaBrandCode = aProtocolRequestSolicitationEO.getPsaBrandCode();
		BCnPsaBrand solicitationPsaBrand = null;
		if (aProtocolRequestSolicitationEO.getPsaBrandCode() != null) {
			solicitationPsaBrand = Stream.of(BCnPsaBrand.values())
					.filter(e -> StringUtils.equalsIgnoreCase(psaBrandCode, e.getCode()))
					.findAny()
					.orElse(null);
		}

		/* HPTASK simon.kohout 15.12.2020 13:25 we might need new EO field... */
		aSolicitationTechnicalInfoTO.setSdhSolicitationCreationTimestamp(
				BCsWsSoapUtils.createSoapCompatibleDateTime(aProtocolRequestSolicitationEO.getCreatedAt()));
		aSolicitationTechnicalInfoTO.setSolicitationCountryIso2Code(aProtocolRequestSolicitationEO.getCountryIso2Code());
		aSolicitationTechnicalInfoTO.setSolicitationCurrency(aProtocolRequestSolicitationEO.getCurrencyName());
		aSolicitationTechnicalInfoTO.setSolicitationForPsaBrand(solicitationPsaBrand);

		return aSolicitationTechnicalInfoTO;
	}

	/**
	 * Fill {@link BCiProtocolCarModelDiscountDetailTO}
	 *
	 * @param aProtocolCarModelDiscountDetailTO the protocol car model discount detail to
	 * @param aProtocolRequestCarModelEO the protocol request car model eo
	 * @return Filled TO
	 */
	public BCigdProtocolCarModelDiscountDetailTO fillSolicitationCarModelDiscountTO(
			BCigdProtocolCarModelDiscountDetailTO aProtocolCarModelDiscountDetailTO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcCarModelEO carModelEO = resolveCarModel(aProtocolRequestCarModelEO);

		BCnProtocolRequestCarModelState protocolRequestCarModelState = aProtocolRequestCarModelEO.getState();
		BCnSolicitationDiscountState discountState;
		BigDecimal confirmedDiscount;

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();

		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState)
				|| BCnProtocolRequestState.INITIALIZATION.equals(protocolRequestState)) {
			discountState = BCnSolicitationDiscountState.WAITING_FOR_ASSIGNMENT;
			confirmedDiscount = null;
		}
		else if (BCnProtocolRequestState.WAITING.equals(protocolRequestState)
				|| BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
			discountState = BCnSolicitationDiscountState.IN_PROGRESS;
			confirmedDiscount = null;
		}
		else if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState)) {
			discountState = resolveSolicitationDiscountState(protocolRequestCarModelState);

			if (BCnProtocolRequestCarModelState.ACCEPTED.equals(protocolRequestCarModelState)) {
				confirmedDiscount = aProtocolRequestCarModelEO.getRequestedDiscount();
			}
			else {
				confirmedDiscount = null;
			}
		}
		else if (BCnProtocolRequestState.REJECTED.equals(protocolRequestState)) {
			discountState = BCnSolicitationDiscountState.REJECTED;
			confirmedDiscount = null;
		}
		else {
			throw new IllegalStateException("Unknown protocol request state [" + protocolRequestState + "]!");
		}

		Date validSince = aProtocolRequestCarModelEO.getValidSince();
		Date validUntil = aProtocolRequestCarModelEO.getValidUntil();

		aProtocolCarModelDiscountDetailTO.setCarModel(carModelEO != null ? carModelEO.getCarModelCode() : null);
		aProtocolCarModelDiscountDetailTO.setCarCount(BCsCommonUtils.coalesce(
				aProtocolRequestCarModelEO.getRequestedCarCount(),
				aProtocolRequestCarModelEO.getOriginalRequestedCarCount(),
				0));
		aProtocolCarModelDiscountDetailTO.setDemandedDiscountPercentage(aProtocolRequestCarModelEO.getOriginalRequestedDiscount());
		/* HPTASK simon.kohout 02.02.2022 17:47 we need support for the "without options"! */
		aProtocolCarModelDiscountDetailTO.setDiscountType(BCnProtocolCarModelDiscountType.WITH_OPTIONS);
		aProtocolCarModelDiscountDetailTO.setDiscountAdditionalInformation(aProtocolRequestCarModelEO.getComment());
		aProtocolCarModelDiscountDetailTO.setDiscountState(discountState);
		aProtocolCarModelDiscountDetailTO.setDiscountValidSince(
				validSince == null ? null : BCsWsSoapUtils.createSoapCompatibleDateTime(validSince));
		aProtocolCarModelDiscountDetailTO.setDiscountValidUntil(
				validUntil == null ? null : BCsWsSoapUtils.createSoapCompatibleDateTime(validUntil));
		aProtocolCarModelDiscountDetailTO.setConfirmedDiscountPercentage(confirmedDiscount);

		return aProtocolCarModelDiscountDetailTO;
	}

	private BCnSolicitationDiscountState resolveSolicitationDiscountState(BCnProtocolRequestCarModelState aProtocolRequestCarModelState) {
		if (BCnProtocolRequestCarModelState.NONE.equals(aProtocolRequestCarModelState)) {
			return BCnSolicitationDiscountState.VALIDATED;
		}
		else if (BCnProtocolRequestCarModelState.ACCEPTED.equals(aProtocolRequestCarModelState)) {
			return BCnSolicitationDiscountState.VALIDATED;
		}
		else if (BCnProtocolRequestCarModelState.REJECTED.equals(aProtocolRequestCarModelState)) {
			return BCnSolicitationDiscountState.REJECTED;
		}
		else {
			return BCnSolicitationDiscountState.UNDEFINED;
		}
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

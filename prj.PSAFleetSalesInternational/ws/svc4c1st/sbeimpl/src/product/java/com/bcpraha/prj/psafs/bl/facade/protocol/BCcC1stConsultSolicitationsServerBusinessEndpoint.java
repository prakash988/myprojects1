package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcBcDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stErrorTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stProtocolRequestCarModelTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stProtocolRequestSolicitationInfoTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCcgdC1stProtocolRequestSolicitationTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsRequestTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stConsultSolicitationsServerBusinessEndpoint;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stErrorTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stProtocolRequestCarModelTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCiC1stProtocolRequestSolicitationTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stConsultSolicitationsResponseTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stProtocolRequestSolicitationInfoTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCigdC1stProtocolRequestSolicitationTO;
import com.bcpraha.prj.psafs.ws.svc4c1st.BCnC1stErrorType;

/**
 * <p>
 * Title: {@link BCcC1stConsultSolicitationsServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: C1st Consult Solicitations Server Business Endpoint
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.12.2022 13:12
 */
@Service
@Validated
public class BCcC1stConsultSolicitationsServerBusinessEndpoint extends BCcBcDefServerBusinessEndpoint implements
		BCiC1stConsultSolicitationsServerBusinessEndpoint {

	private static final int MAX_SOLICITATION_COUNT = 30;

	@Autowired
	private BCcC1stConsultSolicitationsTOHelper c1stConsultSolicitationsTOHelper;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Override
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROTOCOL_REQUEST_SOLICITATION_LIST)
	public BCiC1stConsultSolicitationsResponseTO getConsultation4Solicitation(BCiC1stConsultSolicitationsRequestTO aRequest) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCiC1stErrorTO> errorList = new ArrayList<>();

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(aRequest.getCountryIso2Code(), aRequest.getBrand());
		BCcDataId dealerId = dealerCoreService.findDealer(marketMandantEO.getMarketMandantId(), aRequest.getExternalDealerCode(), null, null);

		if (dealerId == null) {
			appendError(errorList, BCnC1stErrorType.UNKNOWN_DEALER_CODE, "A dealer was not found for code: " + aRequest.getExternalDealerCode());
			BCigdC1stConsultSolicitationsResponseTO response = c1stConsultSolicitationsTOHelper.fillConsultSolicitationsResponseTO(
					new BCcgdC1stConsultSolicitationsResponseTO(),
					aRequest.getBrand(),
					aRequest.getCountryIso2Code(),
					aRequest.getExternalDealerCode(),
					aRequest.getExternalC1stCustomerIdent(),
					aRequest.getCustomerNationalIdent(),
					false,
					List.of(),
					errorList);
			return response;
		}

		BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
		Date createdAtStartDate = aRequest.getCreatedAtStartDate();
		if (createdAtStartDate == null) {
			createdAtStartDate = Date.from(Instant.now().minus(Duration.ofDays(4)));
		}

		List<BCcProtocolRequestSolicitationEO> protocolRequestSolicitationList = resolveProtocolRequestSolicitationList(
				dealerEO,
				aRequest.getProtocolRequestState(),
				aRequest.getCustomerNationalIdent(),
				createdAtStartDate);

		List<BCiC1stProtocolRequestSolicitationTO> protocolRequestSolicitationTOList = new ArrayList<>(protocolRequestSolicitationList.size());

		for (BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO : protocolRequestSolicitationList) {

			BCigdC1stProtocolRequestSolicitationInfoTO protocolRequestSolicitationInfoTO = c1stConsultSolicitationsTOHelper.fillProtocolRequestSolicitationInfoTO(
					new BCcgdC1stProtocolRequestSolicitationInfoTO(),
					protocolRequestSolicitationEO);

			List<BCiC1stProtocolRequestCarModelTO> protocolRequestCarModelList = protocolRequestSolicitationEO.getProtocolRequestCarModelCollection().stream()
					.filter(e -> {
						if (!BCnProtocolRequestCarModelState.NONE.equals(e.getState())) {
							return true;
						}
						if (e.getOriginalRequestedDiscount() != null || e.getOriginalRequestedCarCount() != null
								|| e.getOriginalRequestedDiscountType() != null) {
							return true;
						}

						return false;
					})
					.map(e -> c1stConsultSolicitationsTOHelper.fillProtocolRequestCarModelTO(new BCcgdC1stProtocolRequestCarModelTO(), e))
					.collect(Collectors.toList());

			BCigdC1stProtocolRequestSolicitationTO protocolRequestSolicitationTO = c1stConsultSolicitationsTOHelper.fillProtocolRequestSolicitationTO(
					new BCcgdC1stProtocolRequestSolicitationTO(),
					protocolRequestSolicitationInfoTO,
					protocolRequestCarModelList);

			protocolRequestSolicitationTOList.add(protocolRequestSolicitationTO);
		}

		BCigdC1stConsultSolicitationsResponseTO response = c1stConsultSolicitationsTOHelper.fillConsultSolicitationsResponseTO(
				new BCcgdC1stConsultSolicitationsResponseTO(),
				aRequest.getBrand(),
				aRequest.getCountryIso2Code(),
				aRequest.getExternalDealerCode(),
				aRequest.getExternalC1stCustomerIdent(),
				aRequest.getCustomerNationalIdent(),
				protocolRequestSolicitationList.size() == MAX_SOLICITATION_COUNT,
				protocolRequestSolicitationTOList,
				errorList);

		return response;
	}

	private List<BCcProtocolRequestSolicitationEO> resolveProtocolRequestSolicitationList(
			BCcDealerEO aDealerEO,
			BCnProtocolRequestState aProtocolRequestState,
			String aCustomerNationalIdent,
			Date aCreatedAtStartDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aCustomerNationalIdent);

		List<BCcProtocolRequestSolicitationEO> protocolRequestSolicitationList = protocolDAO.getProtocolRequestSolicitationList(
				null,
				aDealerEO.getDealerId(),
				null,
				customerNationalIdent,
				aProtocolRequestState,
				null,
				aCreatedAtStartDate,
				null,
				true,
				MAX_SOLICITATION_COUNT);
		return protocolRequestSolicitationList;
	}

	private void appendError(List<BCiC1stErrorTO> aErrorList, BCnC1stErrorType aErrorType, String aDescription) {
		aErrorList.add(c1stConsultSolicitationsTOHelper.fillErrorTO(
				new BCcgdC1stErrorTO(),
				aErrorType.value(),
				aDescription));
	}

}

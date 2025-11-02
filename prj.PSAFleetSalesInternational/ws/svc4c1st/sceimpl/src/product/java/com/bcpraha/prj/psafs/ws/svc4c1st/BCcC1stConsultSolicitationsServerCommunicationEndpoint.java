package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import com.bcpraha.prj.psafs.ws.svc4c1st.api.ServicesApi;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcCommonResponseCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcConsultSolicitationsRequestCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcConsultSolicitationsResponseCO;
import com.bcpraha.prj.psafs.ws.svc4c1st.model.BCcErrorCO;

/**
 * <p>
 * Title: {@link BCcC1stConsultSolicitationsServerCommunicationEndpoint}
 * </p>
 * <p>
 * Description: C1ST Consult Solicitation Server Business Endpoint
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
@RestController
public class BCcC1stConsultSolicitationsServerCommunicationEndpoint implements ServicesApi {

	private final Logger log = LoggerFactory.getLogger(BCcC1stConsultSolicitationsServerCommunicationEndpoint.class);

	@Autowired
	private BCiC1stConsultSolicitationsServerBusinessEndpoint businessEndpoint;

	@Autowired
	private BCcC1stConsultSolicitationsCOTOHelper cotoHelper;

	@Override
	public ResponseEntity<BCcConsultSolicitationsResponseCO> getConsultation4Solicitation(
			BCcConsultSolicitationsRequestCO aConsultSolicitationsRequestCO) {

		BCiC1stConsultSolicitationsRequestTO consultSolicitationsRequestTO = cotoHelper.toTO(
				aConsultSolicitationsRequestCO);

		BCcConsultSolicitationsResponseCO consultSolicitationsResponseCO;
		try {
			BCiC1stConsultSolicitationsResponseTO protocolConditionsForVersionsResponseTO = businessEndpoint.getConsultation4Solicitation(
					consultSolicitationsRequestTO);

			consultSolicitationsResponseCO = cotoHelper.toCO(
					protocolConditionsForVersionsResponseTO);

		}
		catch (Throwable e) {
			log.error("Error occured during execution", e);
			consultSolicitationsResponseCO = new BCcConsultSolicitationsResponseCO()
					.brand(aConsultSolicitationsRequestCO.getBrand())
					.country(aConsultSolicitationsRequestCO.getCountry())
					.customerNationalId(aConsultSolicitationsRequestCO.getCustomerNationalId())
					.c1stCustomerId(aConsultSolicitationsRequestCO.getC1stCustomerId())
					.dealerNumber(aConsultSolicitationsRequestCO.getDealerNumber())
					.solicitationList(List.of())
					.partialResponse(false);
			consultSolicitationsResponseCO.addErrorListItem(new BCcErrorCO()
							.errorCode(BCnC1stErrorType.TECHNICAL_ERROR.value())
							.errorDescription("A technical error occurred during execution"));
		}

		return ResponseEntity.ok(consultSolicitationsResponseCO);
	}

	/**
	 * @param aException exception
	 * @return response entity
	 */
	@ExceptionHandler({ Exception.class })
	public ResponseEntity<BCcCommonResponseCO> handleException(Exception aException) {
		log.error("An unexpected exception occurred during execution of the webservice", aException);

		List<BCcErrorCO> errorList;
		if (aException instanceof MethodArgumentNotValidException) {
			MethodArgumentNotValidException exception = (MethodArgumentNotValidException) aException;
			errorList = resolveErrorList(exception);
		}
		else {
			errorList = List.of(new BCcErrorCO()
					.errorCode(BCnC1stErrorType.TECHNICAL_ERROR.value())
					.errorDescription("An unexpected exception occurred during execution of the webservice"));
		}
		return ResponseEntity.ok(new BCcCommonResponseCO().errorList(errorList));
	}

	private List<BCcErrorCO> resolveErrorList(MethodArgumentNotValidException aException) {
		BindingResult bindingResult = aException.getBindingResult();
		List<ObjectError> allErrors = bindingResult.getAllErrors();
		return allErrors.stream()
				.map(this::resolveErrorDescription)
				.map(e -> new BCcErrorCO().errorCode(BCnC1stErrorType.INSUFFICIENT_DATA.value()).errorDescription(e))
				.collect(Collectors.toList());
	}

	private String resolveFieldErrorDescription(FieldError aFieldError) {
		String fieldName = aFieldError.getField();
		String message = aFieldError.getDefaultMessage();
		return "A problem occurred with field " + fieldName + ": " + message;
	}

	private String resolveErrorDescription(ObjectError aObjectError) {
		if (aObjectError instanceof FieldError) {
			return resolveFieldErrorDescription((FieldError) aObjectError);
		}
		return aObjectError.getDefaultMessage();
	}

}

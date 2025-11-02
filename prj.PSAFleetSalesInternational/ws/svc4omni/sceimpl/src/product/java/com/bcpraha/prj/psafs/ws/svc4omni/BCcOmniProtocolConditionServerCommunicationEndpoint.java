package com.bcpraha.prj.psafs.ws.svc4omni;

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

import com.bcpraha.prj.psafs.ws.svc4omni.api.ServicesApi;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcClientResponseDataCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcCommonErrorContainingResponseCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcErrorCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolConditionsForVersionsRequestCO;
import com.bcpraha.prj.psafs.ws.svc4omni.model.BCcProtocolConditionsForVersionsResponseCO;

/**
 * <p>
 * Title: {@link BCcOmniProtocolConditionServerCommunicationEndpoint}
 * </p>
 * <p>
 * Description: OMNI Protocol Condition Server Communication Endpoint
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.12.2022 11:51
 */
@RestController
public class BCcOmniProtocolConditionServerCommunicationEndpoint implements ServicesApi {

	private final Logger log = LoggerFactory.getLogger(BCcOmniProtocolConditionServerCommunicationEndpoint.class);

	@Autowired
	private BCiOmniProtocolConditionServerBusinessEndpoint businessEndpoint;

	@Autowired
	private BCcOmniProtocolConditionCOTOHelper cotoHelper;

	@Override
	public ResponseEntity<BCcProtocolConditionsForVersionsResponseCO> getProtocolConditionsForVersions(
			BCcProtocolConditionsForVersionsRequestCO aProtocolConditionsForVersionsRequestCO) {

		BCiOmniProtocolConditionsForVersionsRequestTO protocolConditionsForVersionsRequestTO = cotoHelper.toTO(
				aProtocolConditionsForVersionsRequestCO);

		BCcProtocolConditionsForVersionsResponseCO protocolConditionsForVersionsResponseCO;
		try {
			BCiOmniProtocolConditionsForVersionsResponseTO protocolConditionsForVersionsResponseTO = businessEndpoint.getProtocolConditionsForVersions(
					protocolConditionsForVersionsRequestTO);

			protocolConditionsForVersionsResponseCO = cotoHelper.toCO(
					protocolConditionsForVersionsResponseTO);

		}
		catch (Throwable e) {
			log.error("Error occured during execution", e);

			BCcClientResponseDataCO clientResponseDataCO = new BCcClientResponseDataCO();
			clientResponseDataCO.setAccountId(aProtocolConditionsForVersionsRequestCO.getClientData().getAccountId());
			clientResponseDataCO.setNationalIdentifier(aProtocolConditionsForVersionsRequestCO.getClientData().getNationalIdentifier());
			clientResponseDataCO.setBrand(aProtocolConditionsForVersionsRequestCO.getClientData().getBrand());
			clientResponseDataCO.setCountry(aProtocolConditionsForVersionsRequestCO.getClientData().getCountry());

			protocolConditionsForVersionsResponseCO = new BCcProtocolConditionsForVersionsResponseCO()
					.processData(aProtocolConditionsForVersionsRequestCO.getProcessData())
					.clientData(clientResponseDataCO)
					.dealerData(aProtocolConditionsForVersionsRequestCO.getDealerData());
			protocolConditionsForVersionsResponseCO.addErrorsItem(new BCcErrorCO()
							.errorCode(BCnOmniErrorType.TECHNICAL_ERROR.value())
							.errorDescription("A technical error occurred during execution"));
		}

		return ResponseEntity.ok(protocolConditionsForVersionsResponseCO);
	}

	/**
	 * @param aException exception
	 * @return response entity
	 */
	@ExceptionHandler({ Exception.class })
	public ResponseEntity<BCcCommonErrorContainingResponseCO> handleException(Exception aException) {
		log.error("An unexpected exception occurred during execution of the webservice", aException);

		List<BCcErrorCO> errorList;
		if (aException instanceof MethodArgumentNotValidException) {
			MethodArgumentNotValidException exception = (MethodArgumentNotValidException) aException;
			errorList = resolveErrorList(exception);
		}
		else {
			errorList = List.of(new BCcErrorCO()
					.errorCode(BCnOmniErrorType.TECHNICAL_ERROR.value())
					.errorDescription("An unexpected exception occurred during execution of the webservice"));
		}
		return ResponseEntity.ok(new BCcCommonErrorContainingResponseCO().errors(errorList));
	}

	private List<BCcErrorCO> resolveErrorList(MethodArgumentNotValidException aException) {
		BindingResult bindingResult = aException.getBindingResult();
		List<ObjectError> allErrors = bindingResult.getAllErrors();
		return allErrors.stream()
				.map(this::resolveErrorDescription)
				.map(e -> new BCcErrorCO().errorCode(BCnOmniErrorType.INSUFFICIENT_DATA.value()).errorDescription(e))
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

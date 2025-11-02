package com.bcpraha.prj.psafs.bl.common.car;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.exception.BCxLocalizableException;

/**
 * <p>
 * Title: {@link BCxCarModelOverlappingException}
 * </p>
 * <p>
 * Description: Car model overlapping exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2021 12:45
 */
public class BCxCarModelOverlappingException extends BCxLocalizableException {

	private static final long serialVersionUID = -9030139966494908038L;
	private final List<BCcOverlappingPeriod> overlappingPeriodList;
	private final String customMessage;
	private final String suggestion;

	/**
	 * Instantiates a new car model overlapping exception.
	 *
	 * @param aDefaultMessage the localized message
	 * @param aReasonException the reason exception
	 * @param aCustomMessage message
	 * @param aSuggestion suggestion
	 * @param aOverlappingPeriodList the overlapping period list
	 */
	public BCxCarModelOverlappingException(
			String aDefaultMessage,
			Exception aReasonException,
			String aCustomMessage,
			String aSuggestion,
			List<BCcOverlappingPeriod> aOverlappingPeriodList) {
		super(aDefaultMessage, aReasonException);
		customMessage = aCustomMessage;
		suggestion = aSuggestion;
		overlappingPeriodList = aOverlappingPeriodList;
		setMessageType(BCnMessageType.WARNING);
	}

	/**
	 * Gets overlapping period list.
	 *
	 * @return the overlapping period list
	 */
	public List<BCcOverlappingPeriod> getOverlappingPeriodList() {
		return overlappingPeriodList;
	}

	/**
	 * @return custom message
	 */
	public String getCustomMessage() {
		return customMessage;
	}

	/**
	 * Gets suggestion.
	 *
	 * @return the suggestion
	 */
	public String getSuggestion() {
		return suggestion;
	}

	/**
	 * The type B cc overlapping period.
	 */
	public static class BCcOverlappingPeriod {

		private final Date startDate;
		private final Date endDate;
		private final List<BCcCarModel> carModelList;

		/**
		 * Instantiates overlapping period.
		 *
		 * @param aStartDate the start date
		 * @param aEndDate the end date
		 * @param aCarModelList the car model list
		 */
		public BCcOverlappingPeriod(
				Date aStartDate,
				Date aEndDate,
				List<BCcCarModel> aCarModelList) {
			startDate = aStartDate;
			endDate = aEndDate;
			carModelList = aCarModelList;
		}

		/**
		 * Gets start date.
		 *
		 * @return the start date
		 */
		public Date getStartDate() {
			return startDate;
		}

		/**
		 * Gets end date.
		 *
		 * @return the end date
		 */
		public Date getEndDate() {
			return endDate;
		}

		/**
		 * Gets car model list.
		 *
		 * @return the car model list
		 */
		public List<BCcCarModel> getCarModelList() {
			return carModelList;
		}
	}

	public static class BCcCarModel {

		private final BCcDataId carModelId;
		private final String carModelName;
		private final String carModelCode;
		private final Date startDate;
		private final Date endDate;

		/**
		 * Instantiates car model.
		 *
		 * @param aCarModelId car model id
		 * @param aCarModelName the car model name
		 * @param aCarModelCode the car model code
		 * @param aStartDate the start date
		 * @param aEndDate the end date
		 */
		public BCcCarModel(
				BCcDataId aCarModelId,
				String aCarModelName,
				String aCarModelCode,
				Date aStartDate,
				Date aEndDate) {
			carModelId = aCarModelId;
			carModelName = aCarModelName;
			carModelCode = aCarModelCode;
			startDate = aStartDate;
			endDate = aEndDate;
		}

		/**
		 * @return car model id
		 */
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		/**
		 * Gets car model name.
		 *
		 * @return the car model name
		 */
		public String getCarModelName() {
			return carModelName;
		}

		/**
		 * Gets car model code.
		 *
		 * @return the car model code
		 */
		public String getCarModelCode() {
			return carModelCode;
		}

		/**
		 * Gets start date.
		 *
		 * @return the start date
		 */
		public Date getStartDate() {
			return startDate;
		}

		/**
		 * Gets end date.
		 *
		 * @return the end date
		 */
		public Date getEndDate() {
			return endDate;
		}
	}

}
